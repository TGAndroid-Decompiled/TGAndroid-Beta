package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;
public final class jbb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public jbb(sgb sgbVar, boolean[] zArr, jhe jheVar) {
        this.a = (byte) 14;
        this.b = zArr;
        this.c = jheVar;
    }

    @Override
    public final void run() {
        String str;
        boolean z;
        String a0;
        TLRPC.Chat O0;
        vh7 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z2;
        TLRPC.TL_messageReactions tL_messageReactions2;
        boolean z3;
        Uri build;
        byte b = this.a;
        int i = 4;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        r11 = null;
        String str2 = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        boolean z4 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                geb gebVar = (geb) obj2;
                Long l = (Long) obj;
                if (l.longValue() < 0 && (O0 = kq7.w1(gebVar.a).O0(Long.valueOf(-l.longValue()))) != null) {
                    str = O0.title;
                } else {
                    str = "";
                }
                x51 j = gebVar.j();
                if (TextUtils.isEmpty(str)) {
                    a0 = qo6.M0(2131749305, null);
                    z = true;
                } else {
                    z = true;
                    a0 = qo6.a0(null, null, 2131749306, str);
                }
                q51 Q = j.Q(2131623990, 36, an.X2(a0));
                Q.u = z;
                Q.j();
                return;
            case 1:
                b56 b56Var = (b56) obj;
                Runnable runnable = ((Runnable[]) obj2)[0];
                if (runnable != null) {
                    runnable.run();
                }
                b56Var.a(0L);
                return;
            case 2:
                geb gebVar2 = (geb) obj2;
                if (!((sgb) obj).e) {
                    q51 Q2 = gebVar2.j().Q(2131624012, 36, qo6.a0(null, null, 2131743327, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    return;
                }
                gebVar2.e2.setLoading(false);
                gebVar2.k1();
                return;
            case 3:
                TextView textView = (TextView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    w71[] w71VarArr = (w71[]) spanned.getSpans(0, spanned.length(), w71.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (w71VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(w71VarArr[0]) - 1);
                            CharSequence subSequence = charSequence.subSequence(0, max);
                            CharSequence subSequence2 = charSequence.subSequence(max, charSequence.length());
                            charSequence = TextUtils.concat(TextUtils.ellipsize(subSequence, textView.getPaint(), Math.max(0.0f, (f - Layout.getDesiredWidth(subSequence2, textView.getPaint())) - an.M(1.0f)), TextUtils.TruncateAt.END), subSequence2);
                        }
                    }
                    if (!TextUtils.equals(charSequence, textView.getText())) {
                        textView.setText(charSequence);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                Boolean bool = Boolean.FALSE;
                ((kt2) obj2).a(bool);
                ((mn7) obj).a(bool);
                return;
            case 5:
                ((geb) obj2).j().g0((TLRPC.TL_error) obj, false);
                return;
            case 6:
                kq7.w1(((geb) obj2).a).f4((TLRPC.Updates) ((TLObject) obj), false);
                return;
            case 7:
                geb gebVar3 = (geb) obj2;
                x51.b0((rx1) obj).L(2131624048, qo6.M0(2131744549, null), an.X2(qo6.a0(null, null, 2131744547, dm3.s(gebVar3.R1))), qo6.M0(2131744548, null), new ybb(gebVar3, (byte) 3)).k(true);
                return;
            case 8:
                geb gebVar4 = (geb) obj2;
                ((boolean[]) obj)[0] = true;
                gebVar4.e2.setLoading(false);
                gebVar4.k1();
                return;
            case 9:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                w50.w(qo6.a0(null, null, 2131749307, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((geb) obj2).j(), 2131624068, 36);
                return;
            case 10:
                ((geb) obj2).v2((CharSequence) obj);
                return;
            case 11:
                ((geb) obj2).J1((TL_stars.TL_payments_uniqueStarGift) obj);
                return;
            case 12:
                ueb uebVar = (ueb) obj2;
                rx1 rx1Var = (rx1) obj;
                ai0 ai0Var = uebVar.b;
                if (ai0Var != null) {
                    try {
                        ai0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    uebVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    ai0 ai0Var2 = uebVar.b;
                    if (ai0Var2 instanceof wf2) {
                        messageObject = ((wf2) ai0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        } else {
                            return;
                        }
                    } else if ((ai0Var2 instanceof zn1) && (messageObject = ((zn1) ai0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    } else {
                        return;
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList2 = arrayList;
                    qgb qgbVar = sgb.v(messageObject.K1, false).B;
                    if (qgbVar != null) {
                        qgbVar.b();
                    }
                    TLRPC.ChatFull chatFull = rx1Var.y8;
                    Context context = uebVar.getContext();
                    int currentAccount = rx1Var.getCurrentAccount();
                    long a = rx1Var.a();
                    if (chatFull != null && !chatFull.paid_reactions_available) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    vh7 vh7Var = messageObject;
                    njb njbVar = new njb(context, currentAccount, a, rx1Var, vh7Var, arrayList2, z2, false, 0L, rx1Var.getResourceProvider());
                    vh7Var.i1();
                    ai0 ai0Var3 = uebVar.b;
                    njbVar.O1 = rx1Var;
                    njbVar.P1 = ai0Var3;
                    njbVar.show();
                    return;
                }
                return;
            case 13:
                TLObject tLObject = (TLObject) obj2;
                rx9 rx9Var = (rx9) obj;
                if (tLObject instanceof yoc) {
                    rx9Var.a((yoc) tLObject);
                    return;
                } else {
                    rx9Var.a(null);
                    return;
                }
            case 14:
                boolean[] zArr = (boolean[]) obj2;
                jhe jheVar = (jhe) obj;
                if (!zArr[0]) {
                    jheVar.a("cancelled", 0L);
                    zArr[0] = true;
                    return;
                }
                return;
            case 15:
                jgb jgbVar = (jgb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList3 = jgbVar.l;
                int i2 = jgbVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    kq7.w1(i2).q4(tL_payments_savedStarGifts.users, false);
                    kq7.w1(i2).j4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i3 = 0;
                        while (i3 < arrayList3.size() && ((TL_stars.SavedStarGift) arrayList3.get(i3)).pinned_to_top) {
                            i3++;
                        }
                        arrayList3.add(i3, savedStarGift);
                        e38.f(i2).k(237, Long.valueOf(jgbVar.b), jgbVar);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                new x51(((d01[]) obj2)[0].H, (krd) obj).Q(2131623994, 36, qo6.M0(2131744400, null)).k(false);
                return;
            case 17:
                njb njbVar2 = (njb) obj2;
                njbVar2.M1 = true;
                njbVar2.A0(new ogb((qgb) obj, (byte) 2));
                an.i3(new xib(njbVar2, (byte) 1), 240L);
                return;
            case 18:
                rlb rlbVar = (rlb) obj;
                zo4 zo4Var = (zo4) ((s26) ((qs8) obj2).b).f;
                zo4Var.getClass();
                ws5 ws5Var = (ws5) zo4Var.b;
                i4h.q(ws5Var.k);
                t06 t06Var = rlbVar.e;
                HashSet hashSet = ws5Var.h;
                vv4 listIterator = t06Var.listIterator(0);
                while (listIterator.hasNext()) {
                    plb plbVar = (plb) listIterator.next();
                    String str3 = plbVar.a;
                    qlb qlbVar = plbVar.c;
                    String str4 = plbVar.b;
                    if (hashSet.contains(str3) && !hashSet.contains(str4)) {
                        ?? m06Var = new m06(i);
                        ?? m06Var2 = new m06(i);
                        ?? r10 = ws5Var.d;
                        x06 x06Var = qlbVar.c;
                        int size = r10.size();
                        int i4 = z4;
                        while (i4 < size) {
                            Object obj3 = r10.get(i4);
                            int i5 = i4 + 1;
                            boolean z5 = z4;
                            st5 st5Var = (st5) obj3;
                            Uri uri = (Uri) st5Var.b.get(str3);
                            String str5 = st5Var.a.b;
                            uri.getClass();
                            if (x06Var.containsKey(str5)) {
                                build = (Uri) x06Var.get(str5);
                                build.getClass();
                            } else {
                                build = ws5.b(uri, qlbVar).build();
                            }
                            if (build != null) {
                                m06Var.c(build);
                                m06Var2.c(uri);
                            }
                            z4 = z5;
                            i4 = i5;
                        }
                        boolean z6 = z4;
                        ws5.d(plbVar, ws5Var.e, m06Var, m06Var2);
                        ws5.d(plbVar, ws5Var.f, m06Var, m06Var2);
                        ws5.d(plbVar, ws5Var.g, m06Var, m06Var2);
                        hashSet.add(str4);
                        mgf mgfVar = ws5Var.b;
                        ?? g = m06Var.g();
                        ?? g2 = m06Var2.g();
                        HashMap hashMap = ((zg3) mgfVar.b).d;
                        if (g.d == g2.d) {
                            z3 = true;
                        } else {
                            z3 = z6;
                        }
                        i4h.q(z3);
                        for (int i6 = z6; i6 < g.d; i6++) {
                            yg3 yg3Var = (yg3) hashMap.get(g2.get(i6));
                            yg3Var.getClass();
                            Uri uri2 = (Uri) g.get(i6);
                            yg3Var.a.b.put(str4, uri2);
                            HashMap hashMap2 = yg3Var.b;
                            xg3 xg3Var = (xg3) hashMap2.get(uri2);
                            if (xg3Var == null) {
                                hashMap2.put(uri2, new xg3(yg3Var.d, uri2, str4));
                            } else {
                                xg3Var.b.add(str4);
                            }
                            hashMap.put(uri2, yg3Var);
                        }
                        z4 = z6;
                        i = 4;
                    }
                }
                ws5Var.m = rlbVar.d;
                ws5Var.e(-9223372036854775807L);
                return;
            case 19:
                umb umbVar = (umb) obj2;
                umbVar.K = false;
                rmb[] rmbVarArr = (rmb[]) ((ArrayList) obj).toArray(new rmb[0]);
                umbVar.L = rmbVarArr;
                if (rmbVarArr.length > 0) {
                    umbVar.f0.setScaleX(0.3f);
                    umbVar.f0.setScaleY(0.3f);
                    umbVar.f0.setAlpha(0.0f);
                    umbVar.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(d93.f).start();
                    return;
                }
                return;
            case 20:
                zmb zmbVar = (zmb) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (zmbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zmbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        zmbVar.d(zmbVar.r, zmbVar.f, zmbVar.s);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((StickersActivity) obj2).z0((zmb) obj);
                return;
            case 22:
                e38 f2 = e38.f(mfe.w0);
                Boolean bool2 = Boolean.FALSE;
                f2.m(222, bool2, (TLObject) obj2, (TLRPC.Document) obj, null, bool2);
                return;
            case 23:
                ry1 ry1Var = (ry1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (ry1Var != null) {
                    if (tL_error == null) {
                        z4 = true;
                    }
                    ry1Var.a(Boolean.valueOf(z4));
                    return;
                }
                return;
            case 24:
                apb apbVar = (apb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                cpb cpbVar = apbVar.q;
                int i7 = apbVar.c;
                ArrayList arrayList4 = apbVar.i;
                apbVar.I = 0;
                if (tLObject3 instanceof zpc) {
                    zpc zpcVar = (zpc) tLObject3;
                    kq7.w1(i7).q4(zpcVar.users, false);
                    kq7.w1(i7).j4(zpcVar.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList5 = zpcVar.stories;
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList5.get(i8);
                        i8++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = dm3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList4.size();
                        vh7 vh7Var2 = new vh7(i7, tL_foundStory2.storyItem);
                        vh7Var2.s0(false);
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(Integer.valueOf(arrayList4.size()));
                        apbVar.F.add(arrayList6);
                        arrayList4.add(vh7Var2);
                    }
                    apbVar.J = Math.max(arrayList4.size(), zpcVar.count);
                    if (zpcVar.stories.isEmpty()) {
                        apbVar.J = arrayList4.size();
                    }
                    if (arrayList4.size() < zpcVar.count && !zpcVar.stories.isEmpty()) {
                        str2 = zpcVar.next_offset;
                    }
                    apbVar.H = str2;
                    apbVar.G = false;
                    an.r(cpbVar);
                    an.h3(cpbVar);
                    return;
                }
                return;
            case 25:
                bpb bpbVar = (bpb) obj2;
                ArrayList arrayList7 = bpbVar.h;
                arrayList7.clear();
                arrayList7.addAll((List) obj);
                bpbVar.d = true;
                bpbVar.e = false;
                bpbVar.d();
                e38.f(bpbVar.a).k(212, Long.valueOf(bpbVar.b), bpbVar);
                return;
            case 26:
                bpb bpbVar2 = (bpb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = bpbVar2.g;
                ArrayList arrayList9 = bpbVar2.h;
                if (tLObject4 instanceof wpc) {
                    wpc wpcVar = (wpc) tLObject4;
                    ArrayList arrayList10 = new ArrayList(wpcVar.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList11 = wpcVar.albums;
                    int size3 = arrayList11.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList11.get(i9);
                        i9++;
                        arrayList10.add(gpb.a(tL_storyAlbum));
                    }
                    arrayList9.clear();
                    arrayList9.addAll(arrayList10);
                    arrayList8.clear();
                    arrayList8.addAll(arrayList10);
                    bpbVar2.f = true;
                    bpbVar2.e = false;
                    bpbVar2.g(true);
                    return;
                } else if (tLObject4 instanceof xpc) {
                    arrayList9.clear();
                    arrayList9.addAll(arrayList8);
                    bpbVar2.f = true;
                    bpbVar2.e = false;
                    e38.f(bpbVar2.a).k(212, Long.valueOf(bpbVar2.b), bpbVar2);
                    return;
                } else {
                    return;
                }
            case 27:
                ((qhe) obj).a((fpb) obj2);
                return;
            case 28:
                kq7.w1(((mpb) obj2).Q.a).S1().b0((jfc) obj);
                return;
            default:
                mpb mpbVar = (mpb) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                urb urbVar = mpbVar.c;
                urbVar.w = true;
                npb npbVar = mpbVar.Q;
                if (npbVar.m(tL_error2)) {
                    urbVar.x = null;
                } else {
                    urbVar.x = tL_error2;
                }
                mpbVar.d = true;
                mpbVar.M = true;
                mpbVar.L = true;
                npbVar.w.d(urbVar);
                return;
        }
    }

    public jbb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
