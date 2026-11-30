package defpackage;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Parcelable;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.widget.FrameLayout;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class ft implements gfc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ft(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void b(Object obj) {
        TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
        ia7 ia7Var = (ia7) this.d;
        TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
        if (((boolean[]) this.b)[0]) {
            return;
        }
        if (userFull != null) {
            botInfoArr[0] = userFull.bot_info;
        }
        gl.d3(ia7Var);
    }

    @Override
    public final void a(Object obj) {
        Uri uri;
        String str;
        String str2;
        boolean z;
        Intent intent;
        int i;
        boolean z2;
        String country;
        BufferedReader bufferedReader;
        boolean z3;
        boolean z4;
        int M;
        int M2;
        int i2;
        int i3;
        ArrayList<TLRPC.Document> arrayList;
        boolean z5;
        TLObject b2;
        boolean z6;
        TLRPC.ChatFull N0;
        TLRPC.User X1;
        TLRPC.Document document;
        Intent intent2;
        boolean z7;
        String country2;
        BufferedReader bufferedReader2;
        switch (this.a) {
            case 0:
                o oVar = (o) this.b;
                m mVar = (m) this.c;
                Activity activity = (Activity) this.d;
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3) && mVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3.trim());
                    gl.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i4 = 0;
                    for (int i5 = 0; i5 < uRLSpanArr.length; i5++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i5]), length);
                        i4 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i5]), i4);
                    }
                    oVar.i0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str3);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length > 0 && length == 0 && i4 > 0) || (uri != null && uri.getScheme() != null)) {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str3 = n01.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str3);
                        return;
                    }
                    eb.b(activity, str3);
                    nv0 webView = mVar.getWebView();
                    String str4 = ly9.a().b;
                    if (str4 == null) {
                        str = null;
                    } else {
                        str = str4 + URLEncoder.encode(str3);
                    }
                    webView.loadUrl(str);
                    return;
                }
                return;
            case 1:
                o oVar2 = (o) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                Boolean bool = (Boolean) obj;
                ce7.s1(oVar2.Y).m(str5, true);
                if (!TextUtils.isEmpty(str6) && !TextUtils.equals(str6, str5)) {
                    ce7.s1(oVar2.Y).m(str6, true);
                }
                if (!bool.booleanValue()) {
                    oVar2.a0();
                    return;
                } else {
                    LaunchActivity.J1 = new xs(oVar2, (byte) 5);
                    return;
                }
            case 2:
                ty tyVar = (ty) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(tyVar.getContext(), (kqb) this.d, tyVar.g2, (List) obj).show();
                return;
            case 3:
                ez ezVar = (ez) this.b;
                kqb kqbVar = (kqb) this.d;
                List list = (List) obj;
                ((boolean[]) this.c)[0] = false;
                if (ezVar.h2 != null) {
                    new p5(ezVar.getContext(), kqbVar, ezVar.h2, list).show();
                    ezVar.dismiss();
                    return;
                }
                return;
            case 4:
                i20 i20Var = (i20) this.b;
                hd hdVar = (hd) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    hdVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = ce7.s1(i20Var.a).j1(pdc.h(i20Var.a).e());
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = inputFile;
                tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                ConnectionsManager.getInstance(i20Var.a).sendRequest(tL_messages_uploadMedia, new pl(i20Var, hdVar, (byte) 1));
                return;
            case 5:
                rv0 rv0Var = (rv0) this.b;
                String str7 = (String) this.c;
                pv0 pv0Var = (pv0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (bool2.booleanValue()) {
                        if (TextUtils.isEmpty(str7)) {
                            str2 = "removed";
                        } else {
                            str2 = "updated";
                        }
                    } else {
                        str2 = "failed";
                    }
                    jSONObject.put("status", str2);
                    rv0Var.u(pv0Var, "biometry_token_updated", jSONObject);
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 6:
                yg1 yg1Var = (yg1) this.b;
                gfc gfcVar = (gfc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                if (((TL_stories.TL_premium_boostsStatus) this.c).next_level_boosts <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                yg1Var.m = z;
                yg1Var.a(tL_premium_myBoosts);
                gfcVar.a(yg1Var);
                return;
            case 7:
                cv1 cv1Var = (cv1) this.b;
                t57 t57Var = (t57) this.c;
                y57 y57Var = (y57) this.d;
                Long l = (Long) obj;
                if (t57Var != null) {
                    ArrayList arrayList2 = t57Var.d;
                    boolean z8 = true;
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        if (!cv1Var.getSendMessagesHelper().j0(l.longValue(), (y57) arrayList2.get(i6), false)) {
                            z8 = false;
                        }
                    }
                    if (z8 && cv1Var.g4 == 0) {
                        cv1Var.da(false);
                        return;
                    }
                    return;
                } else if (cv1Var.getSendMessagesHelper().j0(l.longValue(), y57Var, false)) {
                    cv1Var.Fd(false);
                    if (cv1Var.g4 == 0) {
                        cv1Var.da(false);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 8:
                cv1 cv1Var2 = (cv1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str8 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (cv1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent3 = intent;
                    if (user != null) {
                        intent3.putExtra("name", uv2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str8.startsWith("+")) {
                        TLRPC.User f = cv1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            i = 1;
                            yc4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                ?? obj2 = new Object();
                                obj2.a = split[2];
                                String str9 = split[0];
                                obj2.c = str9;
                                obj2.d = split[1];
                                List list2 = (List) hashMap.get(str9);
                                if (list2 == null) {
                                    String str10 = split[0];
                                    list2 = new ArrayList();
                                    hashMap.put(str10, list2);
                                }
                                list2.add(obj2);
                            } else {
                                bufferedReader.close();
                                i = 1;
                                String str11 = f.phone;
                                int i7 = 4;
                                while (true) {
                                    if (i7 >= i) {
                                        List list3 = (List) hashMap.get(str11.substring(0, i7));
                                        if (list3 != null && list3.size() > 0) {
                                            String str12 = ((py2) list3.get(0)).c;
                                            if (str12.endsWith("0") && str8.startsWith("0")) {
                                                str8 = str8.substring(1);
                                            }
                                            str8 = me4.y("+", str12, str8);
                                            z2 = true;
                                        } else {
                                            i7--;
                                            i = 1;
                                        }
                                    } else {
                                        z2 = false;
                                    }
                                }
                                if (!z2) {
                                    Context context = a.b;
                                    if (context != null) {
                                        country = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US);
                                    } else {
                                        country = Locale.getDefault().getCountry();
                                    }
                                    if (country.endsWith("0") && str8.startsWith("0")) {
                                        str8 = str8.substring(1);
                                    }
                                    str8 = me4.y("+", country, str8);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str8);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent3.putExtra("finishActivityOnSaveCompleted", true);
                    intent3.putParcelableArrayListExtra("data", arrayList3);
                    cv1Var2.getParentActivity().startActivity(intent3);
                    return;
                }
                return;
            case 9:
                Boolean bool4 = (Boolean) obj;
                ((cv1) this.b).j9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                return;
            case 10:
                mu1 mu1Var = (mu1) this.b;
                ec2 ec2Var = (ec2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                ((hd) this.c).b(200L);
                if (mu1Var.a.getMessagesController().l4.l.f && !TextUtils.isEmpty(mu1Var.a.getMessagesController().l4.X2.f)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((contentsettings == null || !contentsettings.sensitive_can_change) && z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(mu1Var.a.getParentActivity());
                if (z3) {
                    zArr[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    bh2 bh2Var = new bh2(1, mu1Var.a.getResourceProvider(), mu1Var.a.getParentActivity());
                    bh2Var.setBackground(pqb.L0(false));
                    bh2Var.e(sc6.M0(2131748228, null), "", zArr[0], false, false);
                    if (sc6.a0) {
                        M = gl.M(16.0f);
                    } else {
                        M = gl.M(8.0f);
                    }
                    if (sc6.a0) {
                        M2 = gl.M(8.0f);
                    } else {
                        M2 = gl.M(16.0f);
                    }
                    bh2Var.setPadding(M, 0, M2, 0);
                    frameLayout.addView(bh2Var, que.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    bh2Var.setOnClickListener(new ce(zArr, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mu1Var.a.getResourceProvider(), mu1Var.a.getParentActivity());
                alertDialog$Builder.a.S = sc6.M0(2131748219, null);
                if (z4) {
                    i2 = 2131748221;
                } else {
                    i2 = 2131748222;
                }
                alertDialog$Builder.a.U = sc6.M0(i2, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                if (z4) {
                    i3 = 2131748220;
                } else {
                    i3 = 2131752562;
                }
                alertDialog$Builder.g(sc6.M0(i3, null), null);
                if (!z4) {
                    alertDialog$Builder.j(sc6.M0(2131748227, null), new rf(mu1Var, ec2Var, zArr, z3, contentsettings));
                }
                mu1Var.a.showDialog(alertDialog$Builder.a);
                return;
            case 11:
                mu1 mu1Var2 = (mu1) this.b;
                y57 y57Var2 = (y57) this.c;
                wt1 wt1Var = (wt1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    cv1 cv1Var3 = mu1Var2.a;
                    int D0 = y57Var2.D0();
                    TLRPC.MessageMedia n1 = y57.n1(y57Var2.k);
                    if (n1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) n1).game_outcome;
                    }
                    y0 y0Var = new y0(mu1Var2, y57Var2, (byte) 25);
                    int i8 = eta.Y1;
                    TLRPC.EmojiGameInfo emojiGameInfo = ce7.s1(cv1Var3.getCurrentAccount()).m5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        d21 d21Var = new d21(cv1Var3.getContext(), cv1Var3.getResourceProvider());
                        d21Var.a.setScaleX(1.25f);
                        d21Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            d21Var.a.setImageResource(2131231061);
                        } else if (D0 == 2) {
                            d21Var.a.setImageResource(2131231062);
                        } else {
                            m49 m49Var = d21Var.a;
                            if (D0 == 3) {
                                m49Var.setImageResource(2131231063);
                            } else if (D0 == 4) {
                                m49Var.setImageResource(2131231064);
                            } else if (D0 == 5) {
                                m49Var.setImageResource(2131231065);
                            } else if (D0 == 6) {
                                m49Var.setImageResource(2131231066);
                            } else {
                                m49Var.setScaleX(0.8f);
                                d21Var.a.setScaleY(0.8f);
                                d21Var.a.setImageDrawable(yv3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.M0(2131744885, null));
                        spannableStringBuilder2.append((CharSequence) b2b.J0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) a51.b(sc6.M0(2131744883, null), new x9a(cv1Var3, y0Var, (byte) 14), cv1Var3.getResourceProvider(), null));
                        gl.C2(d21Var.b);
                        z41 z41Var = new z41(cv1Var3.getContext());
                        d21Var.b = z41Var;
                        z41Var.setSingleLine();
                        d21Var.b.setTypeface(Typeface.SANS_SERIF);
                        d21Var.b.setTextSize(1, 15.0f);
                        d21Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        d21Var.b.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
                        d21Var.addView(d21Var.b, que.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        d21Var.b.setText(b2b.R0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        nrb.G(d21Var.b, pqb.xj, cv1Var3.getResourceProvider());
                        d21Var.setTextColor(pqb.v0(pqb.yj, cv1Var3.getResourceProvider()));
                        d21Var.b.setSingleLine(false);
                        d21Var.b.setMaxLines(2);
                        u21 u21Var = new u21(cv1Var3.getResourceProvider(), cv1Var3.getContext(), true);
                        u21Var.e(sc6.M0(2131744884, null));
                        u21Var.b = new bta(y0Var, j, (byte) 0);
                        d21Var.setButton(u21Var);
                        e31.b0(cv1Var3).b(d21Var, 2750).j();
                        return;
                    }
                    return;
                }
                wt1Var.run();
                return;
            case 12:
                g72 g72Var = (g72) this.b;
                cv1 cv1Var4 = (cv1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (cv1Var4.W7()) {
                    ij.I(cv1Var4.getParentActivity(), cv1Var4.a(), new he(g72Var, tL_messageMediaToDo, l2, (byte) 24));
                    return;
                }
                g72Var.k0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                g72Var.b.a(true);
                return;
            case 13:
                Boolean bool5 = (Boolean) obj;
                ((dk3) this.b).b4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                return;
            case 14:
                dk3 dk3Var = (dk3) this.b;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                ((hd) this.c).q(150L);
                Boolean bool6 = dk3Var.H.bot_participant;
                if (bool6 != null && bool6.booleanValue()) {
                    dk3Var.getMessagesController().k(l3.longValue(), dk3Var.getMessagesController().X1(Long.valueOf(dk3Var.I)), null, dk3Var, false, runnable, new sd(runnable, (byte) 11));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 15:
                w14 w14Var = (w14) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList5 = (ArrayList) obj;
                int size = arrayList5.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj3 = arrayList5.get(i9);
                    i9++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj3;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet m0 = ot6.d0(w14Var.a.G.d1).m0(ot6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        if (m0 != null) {
                            arrayList = m0.documents;
                        } else {
                            arrayList = null;
                        }
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList4.add(new q14(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 16:
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                ((z84) this.b).b.put(((y84) this.c).b, tL_factCheck);
                ((y57) this.d).k.factcheck = tL_factCheck;
                return;
            case 17:
                Utilities.d.c(new co1((td4) this.b, (String) this.c, (String) this.d, (e8b) obj, (byte) 19));
                return;
            case 18:
                c cVar = (c) this.b;
                zec zecVar = (zec) this.c;
                String str13 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    zecVar.a(null, null);
                    return;
                }
                TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                walletuseraddress.user_id = 0L;
                walletuseraddress.address = str13;
                walletuseraddress.public_key = bArr;
                cVar.P.put(str13, walletuseraddress);
                zecVar.a(walletuseraddress, null);
                return;
            case 19:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, (gfc) this.c);
                cVar2.r.put(wallettransaction, (Runnable) this.d);
                return;
            case 20:
                x55 x55Var = (x55) this.b;
                x55Var.getClass();
                gl.d3(new co1(x55Var, (TL_wallet.tonConnectSession) this.c, (String) obj, (s62) this.d, (byte) 27));
                return;
            case 21:
                x55 x55Var2 = (x55) this.b;
                t55 t55Var = (t55) this.c;
                p72 p72Var = (p72) this.d;
                String str14 = (String) obj;
                x55Var2.getClass();
                if (!t55Var.n && !x55Var2.i(t55Var) && x55Var2.A(t55Var) && str14 == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                t55Var.p = z5;
                p72Var.a(null, str14);
                return;
            case 22:
                x55 x55Var3 = (x55) this.b;
                t55 t55Var2 = (t55) this.c;
                gfc gfcVar2 = (gfc) this.d;
                String str15 = (String) obj;
                t55Var2.m = false;
                if (t55Var2.r == null && x55Var3.g == t55Var2) {
                    x55Var3.g = null;
                }
                gfcVar2.a(str15);
                return;
            case 23:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                m01 m01Var = (m01) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str16 = LaunchActivity.C1;
                if (m01Var != null) {
                    m01Var.b();
                }
                if (l4 == null) {
                    b2 = null;
                } else {
                    b2 = ce7.s1(launchActivity.P).b2(l4.longValue());
                }
                if (b2 == null) {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof cv1)) {
                        ((cv1) Q).Pb();
                        return;
                    }
                    return;
                }
                new vy4(launchActivity, iArr[0], l4.longValue(), null, null).show();
                return;
            case 24:
                o56 o56Var = (o56) this.b;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                ((ob6) this.c).setLoading(false);
                if (tL_premium_boostsStatus != null) {
                    o56Var.W1.boosts++;
                    if (o56Var.c2 == 32 && (N0 = ce7.s1(o56Var.a).N0(-o56Var.V1)) != null) {
                        N0.boosts_applied++;
                    }
                    o56Var.l1();
                    o56Var.r1(tL_premium_boostsStatus, o56Var.Z1);
                    yg1 yg1Var2 = o56Var.X1;
                    if (o56Var.W1.next_level_boosts <= 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    yg1Var2.m = z6;
                    yg1Var2.l = true;
                    yg1Var2.a(tL_premium_myBoosts2);
                    o56Var.n1();
                    return;
                }
                return;
            case 25:
                h76 h76Var = (h76) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                d75 d75Var = (d75) this.d;
                Long l5 = (Long) obj;
                if (l5 == null) {
                    X1 = null;
                } else {
                    X1 = ce7.s1(h76Var.b).X1(l5);
                }
                userArr[0] = X1;
                if (X1 == null) {
                    h76Var.c();
                    mqb.x(null, 2131747857, h76.d(), null);
                    return;
                }
                d75Var.run();
                return;
            case 26:
                boolean[] zArr2 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                is6 is6Var = (is6) this.d;
                ArrayList arrayList6 = (ArrayList) obj;
                if (!zArr2[0]) {
                    arrayListArr[0] = arrayList6;
                    is6Var.run();
                    zArr2[0] = true;
                    return;
                }
                return;
            case 27:
                String str17 = (String) this.b;
                de0 de0Var = (de0) this.c;
                String str18 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = yv3.j(str17, null);
                    for (int i10 = 0; i10 < j2.size(); i10++) {
                        ((wv3) j2.get(i10)).c = yv3.c(((wv3) j2.get(i10)).c.toString());
                    }
                    int i11 = 0;
                    while (true) {
                        if (i11 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i11);
                            int size2 = j2.size();
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj4 = j2.get(i12);
                                i12++;
                                wv3 wv3Var = (wv3) obj4;
                                for (int i13 = 0; i13 < tL_messages_stickerSet.packs.size(); i13++) {
                                    if (!tL_messages_stickerSet.packs.get(i13).documents.contains(Long.valueOf(document.id)) || !TextUtils.equals(yv3.c(tL_messages_stickerSet.packs.get(i13).emoticon), wv3Var.c)) {
                                    }
                                }
                            }
                        } else {
                            document = null;
                        }
                        i11++;
                    }
                    if (document != null) {
                        de0Var.q(io5.b(document), str18, vp3.f(document, pqb.m6, 0.2f, null), document);
                        de0Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 28:
                b(obj);
                return;
            default:
                go7 go7Var = (go7) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str19 = (String) this.d;
                Boolean bool7 = (Boolean) obj;
                if (go7Var.a.getParentActivity() != null) {
                    if (bool7.booleanValue()) {
                        intent2 = new Intent("android.intent.action.INSERT");
                        intent2.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent2 = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent2.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent4 = intent2;
                    if (user2 != null) {
                        intent4.putExtra("name", uv2.m(0, user2.first_name, user2.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str19.startsWith("+")) {
                        TLRPC.User f2 = pdc.h(go7Var.a.getCurrentAccount()).f();
                        HashMap hashMap2 = new HashMap();
                        try {
                            bufferedReader2 = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e3) {
                            yc4.g(e3, true);
                        }
                        while (true) {
                            String readLine2 = bufferedReader2.readLine();
                            if (readLine2 != null) {
                                String[] split2 = readLine2.split(";");
                                ?? obj5 = new Object();
                                obj5.a = split2[2];
                                String str20 = split2[0];
                                obj5.c = str20;
                                obj5.d = split2[1];
                                List list4 = (List) hashMap2.get(str20);
                                if (list4 == null) {
                                    String str21 = split2[0];
                                    list4 = new ArrayList();
                                    hashMap2.put(str21, list4);
                                }
                                list4.add(obj5);
                            } else {
                                bufferedReader2.close();
                                String str22 = (f2 == null || (str22 = f2.phone) == null) ? "" : "";
                                int min = Math.min(4, str22.length());
                                while (true) {
                                    if (min >= 1) {
                                        List list5 = (List) hashMap2.get(str22.substring(0, min));
                                        if (list5 != null && list5.size() > 0) {
                                            String str23 = ((py2) list5.get(0)).c;
                                            if (str23.endsWith("0") && str19.startsWith("0")) {
                                                str19 = str19.substring(1);
                                            }
                                            str19 = me4.y("+", str23, str19);
                                            z7 = true;
                                        } else {
                                            min--;
                                        }
                                    } else {
                                        z7 = false;
                                    }
                                }
                                if (!z7) {
                                    Context context2 = a.b;
                                    if (context2 != null) {
                                        country2 = ((TelephonyManager) context2.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US);
                                    } else {
                                        country2 = Locale.getDefault().getCountry();
                                    }
                                    if (country2.endsWith("0") && str19.startsWith("0")) {
                                        str19 = str19.substring(1);
                                    }
                                    str19 = me4.y("+", country2, str19);
                                }
                            }
                        }
                    }
                    contentValues2.put("data1", str19);
                    contentValues2.put("data2", (Integer) 2);
                    arrayList7.add(contentValues2);
                    intent4.putExtra("finishActivityOnSaveCompleted", true);
                    intent4.putParcelableArrayListExtra("data", arrayList7);
                    go7Var.a.getParentActivity().startActivity(intent4);
                    return;
                }
                return;
        }
    }
}
