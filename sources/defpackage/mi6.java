package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.URLSpan;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public abstract class mi6 {
    public static void a(TLRPC.TL_textWithEntities tL_textWithEntities) {
        String url;
        TLRPC.MessageEntity tL_messageEntityUrl;
        if (!TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableString spannableString = new SpannableString(tL_textWithEntities.text);
            try {
                dc7.e(false, spannableString, true, false, false);
                URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
                if (uRLSpanArr != null) {
                    for (URLSpan uRLSpan : uRLSpanArr) {
                        int spanStart = spannableString.getSpanStart(uRLSpan);
                        int spanEnd = spannableString.getSpanEnd(uRLSpan);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            ArrayList<TLRPC.MessageEntity> arrayList = tL_textWithEntities.entities;
                            int size = arrayList.size();
                            int i = 0;
                            while (true) {
                                if (i < size) {
                                    TLRPC.MessageEntity messageEntity = arrayList.get(i);
                                    i++;
                                    TLRPC.MessageEntity messageEntity2 = messageEntity;
                                    if ((messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity2 instanceof TLRPC.TL_messageEntityCode) || (messageEntity2 instanceof TLRPC.TL_messageEntityPre) || (messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji) || h(messageEntity2)) {
                                        int i2 = messageEntity2.offset;
                                        if (i2 < spanEnd && spanStart < i2 + messageEntity2.length) {
                                            break;
                                        }
                                    }
                                } else {
                                    if (uRLSpan.getURL() == null) {
                                        url = "";
                                    } else {
                                        url = uRLSpan.getURL();
                                    }
                                    char charAt = tL_textWithEntities.text.charAt(spanStart);
                                    if (charAt == '#') {
                                        tL_messageEntityUrl = new TLRPC.TL_messageEntityHashtag();
                                    } else if (charAt == '@') {
                                        tL_messageEntityUrl = new TLRPC.TL_messageEntityMention();
                                    } else if (charAt == '/') {
                                        tL_messageEntityUrl = new TLRPC.TL_messageEntityBotCommand();
                                    } else if (charAt == '$') {
                                        tL_messageEntityUrl = new TLRPC.TL_messageEntityCashtag();
                                    } else if (url.startsWith("mailto:")) {
                                        tL_messageEntityUrl = new TLRPC.TL_messageEntityEmail();
                                    } else if (url.startsWith("tel:")) {
                                        tL_messageEntityUrl = new TLRPC.TL_messageEntityPhone();
                                    } else {
                                        tL_messageEntityUrl = new TLRPC.TL_messageEntityUrl();
                                    }
                                    tL_messageEntityUrl.offset = spanStart;
                                    tL_messageEntityUrl.length = spanEnd - spanStart;
                                    tL_textWithEntities.entities.add(tL_messageEntityUrl);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void b(StringBuilder sb, ArrayList arrayList, TLRPC.TL_textWithEntities tL_textWithEntities, int i, int i2) {
        int max;
        int min;
        int i3;
        if (i2 > i) {
            int length = sb.length();
            sb.append((CharSequence) tL_textWithEntities.text, i, i2);
            ArrayList<TLRPC.MessageEntity> arrayList2 = tL_textWithEntities.entities;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    TLRPC.MessageEntity messageEntity = arrayList2.get(i4);
                    i4++;
                    TLRPC.MessageEntity messageEntity2 = messageEntity;
                    if (messageEntity2 != null && (min = Math.min(messageEntity2.offset + messageEntity2.length, i2)) > (max = Math.max(messageEntity2.offset, i)) && (!(messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji) || (max == (i3 = messageEntity2.offset) && min == i3 + messageEntity2.length))) {
                        TLRPC.MessageEntity f = f(messageEntity2);
                        if (f != null) {
                            f.offset = (max - i) + length;
                            f.length = min - max;
                            arrayList.add(f);
                        }
                    }
                }
            }
        }
    }

    public static String c(String str, String str2) {
        int indexOf = str.indexOf(str2.concat("=\""));
        if (indexOf < 0) {
            return null;
        }
        int length = str2.length() + indexOf + 2;
        int indexOf2 = str.indexOf(34, length);
        if (indexOf2 < 0) {
            return str.substring(length);
        }
        return str.substring(length, indexOf2);
    }

    public static String d(TLRPC.MessageEntity messageEntity) {
        if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
            return "</b>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
            return "</i>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
            return "</u>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
            return "</s>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
            return "</spoiler>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
            return "</blockquote>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
            return "</a>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
            return "</code>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntityPre) {
            if (TextUtils.isEmpty(messageEntity.language)) {
                return "</pre>";
            }
            return "</code></pre>";
        } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
            return "</emoji>";
        } else {
            return "";
        }
    }

    public static defpackage.ii6 e(org.telegram.tgnet.TLRPC.TL_textWithEntities r18, org.telegram.tgnet.TLRPC.TL_textWithEntities r19, java.lang.String r20, java.lang.String r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mi6.e(org.telegram.tgnet.TLRPC$TL_textWithEntities, org.telegram.tgnet.TLRPC$TL_textWithEntities, java.lang.String, java.lang.String):ii6");
    }

    public static TLRPC.MessageEntity f(TLRPC.MessageEntity messageEntity) {
        try {
            SerializedData serializedData = new SerializedData(messageEntity.getObjectSize());
            messageEntity.serializeToStream(serializedData);
            SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
            serializedData.cleanup();
            TLRPC.MessageEntity TLdeserialize = TLRPC.MessageEntity.TLdeserialize(serializedData2, serializedData2.readInt32(false), false);
            serializedData2.cleanup();
            if ((TLdeserialize instanceof TLRPC.TL_messageEntityCustomEmoji) && (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                ((TLRPC.TL_messageEntityCustomEmoji) TLdeserialize).document = ((TLRPC.TL_messageEntityCustomEmoji) messageEntity).document;
            }
            return TLdeserialize;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static org.telegram.tgnet.TLRPC.TL_textWithEntities g(java.lang.String r22, boolean r23, java.util.ArrayList r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mi6.g(java.lang.String, boolean, java.util.ArrayList):org.telegram.tgnet.TLRPC$TL_textWithEntities");
    }

    public static boolean h(TLRPC.MessageEntity messageEntity) {
        if (!(messageEntity instanceof TLRPC.TL_messageEntityUrl) && !(messageEntity instanceof TLRPC.TL_messageEntityMention) && !(messageEntity instanceof TLRPC.TL_messageEntityEmail) && !(messageEntity instanceof TLRPC.TL_messageEntityBotCommand)) {
            return false;
        }
        return true;
    }

    public static boolean i(String str) {
        if (str.isEmpty()) {
            return false;
        }
        int indexOf = str.indexOf(32);
        if (indexOf > 0) {
            str = str.substring(0, indexOf);
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1999048254:
                if (str.equals("spoiler")) {
                    c = 0;
                    break;
                }
                break;
            case -891985998:
                if (str.equals("strike")) {
                    c = 1;
                    break;
                }
                break;
            case -891980137:
                if (str.equals("strong")) {
                    c = 2;
                    break;
                }
                break;
            case 97:
                if (str.equals("a")) {
                    c = 3;
                    break;
                }
                break;
            case 98:
                if (str.equals("b")) {
                    c = 4;
                    break;
                }
                break;
            case 105:
                if (str.equals("i")) {
                    c = 5;
                    break;
                }
                break;
            case 115:
                if (str.equals("s")) {
                    c = 6;
                    break;
                }
                break;
            case 117:
                if (str.equals("u")) {
                    c = 7;
                    break;
                }
                break;
            case 3240:
                if (str.equals("em")) {
                    c = '\b';
                    break;
                }
                break;
            case 3518:
                if (str.equals("nl")) {
                    c = '\t';
                    break;
                }
                break;
            case 97782:
                if (str.equals("bqe")) {
                    c = '\n';
                    break;
                }
                break;
            case 99339:
                if (str.equals("del")) {
                    c = 11;
                    break;
                }
                break;
            case 111267:
                if (str.equals("pre")) {
                    c = '\f';
                    break;
                }
                break;
            case 3059181:
                if (str.equals("code")) {
                    c = '\r';
                    break;
                }
                break;
            case 96632902:
                if (str.equals("emoji")) {
                    c = 14;
                    break;
                }
                break;
            case 608026728:
                if (str.equals("tg-spoiler")) {
                    c = 15;
                    break;
                }
                break;
            case 1303202319:
                if (str.equals("blockquote")) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
            case 11:
            case '\f':
            case '\r':
            case 14:
            case 15:
            case 16:
                return true;
            default:
                if (str.length() < 2 || str.length() > 4 || !Character.isLetter(str.charAt(0)) || !TextUtils.isDigitsOnly(str.substring(1))) {
                    return false;
                }
                return true;
        }
    }

    public static String j(TLRPC.MessageEntity messageEntity) {
        if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
            return "<b>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
            return "<i>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
            return "<u>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
            return "<s>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
            return "<spoiler>";
        }
        if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
            if (messageEntity.collapsed) {
                return "<blockquote expandable>";
            }
            return "<blockquote>";
        }
        String str = "";
        if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
            StringBuilder sb = new StringBuilder("<a href=\"");
            String str2 = messageEntity.url;
            if (str2 != null) {
                str = str2.replace("\"", "%22");
            }
            return h50.k(sb, str, "\">");
        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
            return "<code>";
        } else {
            if (messageEntity instanceof TLRPC.TL_messageEntityPre) {
                if (TextUtils.isEmpty(messageEntity.language)) {
                    return "<pre>";
                }
                return "<pre><code class=\"language-" + messageEntity.language.replace("\"", "") + "\">";
            } else if (!(messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                return "";
            } else {
                return zt6.r(new StringBuilder("<emoji doc-id=\""), ((TLRPC.TL_messageEntityCustomEmoji) messageEntity).document_id, "\">");
            }
        }
    }

    public static defpackage.li6 k(defpackage.ii6 r13, android.text.TextPaint r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mi6.k(ii6, android.text.TextPaint, int):li6");
    }

    public static ArrayList l(String str, ArrayList arrayList, int i, int i2) {
        int i3;
        ArrayList arrayList2 = new ArrayList();
        while (i < i2) {
            if (str.charAt(i) == '\n') {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) obj;
                        if (messageEntity == null || !m(messageEntity) || (i3 = messageEntity.offset) >= i || i >= i3 + messageEntity.length) {
                        }
                    }
                }
                int i5 = i;
                while (i5 < i2 && str.charAt(i5) == '\n') {
                    i5++;
                }
                arrayList2.add(new int[]{i, i5});
                i = i5;
            }
            i++;
        }
        return arrayList2;
    }

    public static boolean m(TLRPC.MessageEntity messageEntity) {
        if (!(messageEntity instanceof TLRPC.TL_messageEntityBold) && !(messageEntity instanceof TLRPC.TL_messageEntityItalic) && !(messageEntity instanceof TLRPC.TL_messageEntityUnderline) && !(messageEntity instanceof TLRPC.TL_messageEntityStrike) && !(messageEntity instanceof TLRPC.TL_messageEntitySpoiler) && !(messageEntity instanceof TLRPC.TL_messageEntityBlockquote) && !(messageEntity instanceof TLRPC.TL_messageEntityTextUrl) && !(messageEntity instanceof TLRPC.TL_messageEntityCode) && !(messageEntity instanceof TLRPC.TL_messageEntityPre) && !(messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
            return false;
        }
        return true;
    }

    public static String n(String str, ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ArrayList<TLRPC.MessageEntity> arrayList4;
        int i;
        int i2;
        if (str == null) {
            return "";
        }
        if (arrayList2 == null) {
            arrayList3 = new ArrayList();
        } else {
            TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
            tL_textWithEntities2.text = str;
            tL_textWithEntities2.entities = new ArrayList<>();
            if (arrayList != null) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) obj;
                    if (messageEntity != null) {
                        tL_textWithEntities2.entities.add(messageEntity);
                    }
                }
            }
            a(tL_textWithEntities2);
            ArrayList arrayList5 = new ArrayList();
            ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities2.entities;
            int size2 = arrayList6.size();
            int i4 = 0;
            while (i4 < size2) {
                TLRPC.MessageEntity messageEntity2 = arrayList6.get(i4);
                i4++;
                TLRPC.MessageEntity messageEntity3 = messageEntity2;
                int i5 = messageEntity3.offset;
                int i6 = messageEntity3.length + i5;
                if (h(messageEntity3) && i5 >= 0 && i6 > i5 && i6 <= str.length()) {
                    ArrayList<TLRPC.MessageEntity> arrayList7 = tL_textWithEntities2.entities;
                    int size3 = arrayList7.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size3) {
                            TLRPC.MessageEntity messageEntity4 = arrayList7.get(i7);
                            i7++;
                            TLRPC.MessageEntity messageEntity5 = messageEntity4;
                            if (messageEntity5 != messageEntity3 && (m(messageEntity5) || h(messageEntity5))) {
                                int i8 = messageEntity5.offset;
                                tL_textWithEntities = tL_textWithEntities2;
                                int i9 = messageEntity5.length + i8;
                                if (i9 > i5 && i8 < i6) {
                                    arrayList4 = arrayList6;
                                    if ((messageEntity5 instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity5 instanceof TLRPC.TL_messageEntityCode) || (messageEntity5 instanceof TLRPC.TL_messageEntityPre) || (messageEntity5 instanceof TLRPC.TL_messageEntityCustomEmoji) || ((h(messageEntity5) && (i8 < i5 || (i8 == i5 && i9 > i6))) || i8 > i5 || i9 < i6)) {
                                        break;
                                    }
                                    tL_textWithEntities2 = tL_textWithEntities;
                                    arrayList6 = arrayList4;
                                } else {
                                    tL_textWithEntities2 = tL_textWithEntities;
                                }
                            }
                        } else {
                            tL_textWithEntities = tL_textWithEntities2;
                            arrayList4 = arrayList6;
                            arrayList5.add(messageEntity3);
                            break;
                        }
                    }
                    tL_textWithEntities2 = tL_textWithEntities;
                    arrayList6 = arrayList4;
                }
            }
            Collections.sort(arrayList5, new wf6((byte) 5));
            for (int size4 = arrayList5.size() - 1; size4 > 0; size4--) {
                int i10 = size4 - 1;
                if (((TLRPC.MessageEntity) arrayList5.get(size4)).offset < ((TLRPC.MessageEntity) arrayList5.get(i10)).offset + ((TLRPC.MessageEntity) arrayList5.get(i10)).length) {
                    arrayList5.remove(size4);
                }
            }
            arrayList3 = arrayList5;
        }
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        if (arrayList != null) {
            int size5 = arrayList.size();
            int i11 = 0;
            while (i11 < size5) {
                Object obj2 = arrayList.get(i11);
                i11++;
                TLRPC.MessageEntity messageEntity6 = (TLRPC.MessageEntity) obj2;
                if (messageEntity6 != null && m(messageEntity6) && messageEntity6.length > 0 && (i2 = messageEntity6.offset) >= 0 && i2 < str.length()) {
                    arrayList9.add(messageEntity6);
                }
            }
            Collections.sort(arrayList9, new wf6((byte) 4));
        }
        StringBuilder sb = new StringBuilder(str.length() + (arrayList9.size() << 4));
        ArrayList arrayList10 = new ArrayList();
        int length = str.length();
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 <= length) {
            int size6 = arrayList10.size();
            int i15 = 0;
            while (true) {
                if (i15 < size6) {
                    Object obj3 = arrayList10.get(i15);
                    i15++;
                    TLRPC.MessageEntity messageEntity7 = (TLRPC.MessageEntity) obj3;
                    if (Math.min(length, messageEntity7.offset + messageEntity7.length) == i12) {
                        ArrayList arrayList11 = new ArrayList();
                        int size7 = arrayList10.size();
                        int i16 = 0;
                        while (true) {
                            if (i16 >= arrayList10.size()) {
                                break;
                            }
                            TLRPC.MessageEntity messageEntity8 = (TLRPC.MessageEntity) arrayList10.get(i16);
                            if (Math.min(length, messageEntity8.offset + messageEntity8.length) == i12) {
                                size7 = i16;
                                break;
                            }
                            i16++;
                        }
                        int size8 = arrayList10.size() - 1;
                        while (size8 >= size7) {
                            TLRPC.MessageEntity messageEntity9 = (TLRPC.MessageEntity) arrayList10.remove(size8);
                            sb.append(d(messageEntity9));
                            int i17 = i14;
                            if (Math.min(length, messageEntity9.offset + messageEntity9.length) != i12) {
                                arrayList11.add(0, messageEntity9);
                            }
                            size8--;
                            i14 = i17;
                        }
                        i = i14;
                        int size9 = arrayList11.size();
                        int i18 = 0;
                        while (i18 < size9) {
                            Object obj4 = arrayList11.get(i18);
                            i18++;
                            TLRPC.MessageEntity messageEntity10 = (TLRPC.MessageEntity) obj4;
                            sb.append(j(messageEntity10));
                            arrayList10.add(messageEntity10);
                        }
                    }
                } else {
                    i = i14;
                    break;
                }
            }
            if (i12 == length) {
                break;
            }
            int i19 = i;
            while (i19 < arrayList9.size() && ((TLRPC.MessageEntity) arrayList9.get(i19)).offset == i12) {
                int i20 = i19 + 1;
                TLRPC.MessageEntity messageEntity11 = (TLRPC.MessageEntity) arrayList9.get(i19);
                sb.append(j(messageEntity11));
                arrayList10.add(messageEntity11);
                i19 = i20;
            }
            if (i13 < arrayList3.size() && ((TLRPC.MessageEntity) arrayList3.get(i13)).offset == i12) {
                int i21 = i13 + 1;
                TLRPC.MessageEntity messageEntity12 = (TLRPC.MessageEntity) arrayList3.get(i13);
                int size10 = arrayList8.size();
                if (size10 >= 16 && sb.length() - ((Integer) arrayList8.get(size10 - 16)).intValue() < 520) {
                    i13 = i21;
                } else {
                    arrayList8.add(Integer.valueOf(sb.length()));
                    sb.append("<a href=\"");
                    sb.append(arrayList2.size());
                    sb.append("\" />");
                    arrayList2.add(new ji6(str.substring(i12, messageEntity12.length + i12), messageEntity12));
                    i12 += messageEntity12.length - 1;
                    i13 = i21;
                    i12++;
                    i14 = i19;
                }
            }
            char charAt = str.charAt(i12);
            if (charAt == '<') {
                sb.append("&lt;");
            } else if (charAt == '>') {
                sb.append("&gt;");
            } else if (charAt == '&') {
                sb.append("&amp;");
            } else {
                sb.append(charAt);
            }
            i12++;
            i14 = i19;
        }
        for (int size11 = arrayList10.size() - 1; size11 >= 0; size11--) {
            sb.append(d((TLRPC.MessageEntity) arrayList10.get(size11)));
        }
        return sb.toString();
    }

    public static float o(String str) {
        if ("zh".equals(str)) {
            return 0.33f;
        }
        if ("ko".equals(str)) {
            return 0.55f;
        }
        if (!"ar".equals(str) && !"fa".equals(str)) {
            return 1.0f;
        }
        return 0.9f;
    }
}
