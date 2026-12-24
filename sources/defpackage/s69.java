package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_setAuthorizationTTL;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
public final class s69 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public s69(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        Object[] objArr;
        String str;
        nia niaVar;
        boolean[] zArr;
        fxd fxdVar;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        ymb j;
        fxd fxdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        lab labVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                w51.e();
                m31.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.o7;
                long j2 = profileActivity.h1;
                long j3 = profileActivity.H1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity.K2;
                if (channelParticipant != null) {
                    tL_chatBannedRights = channelParticipant.banned_rights;
                } else {
                    tL_chatBannedRights = null;
                }
                di2 di2Var = new di2(j2, j3, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
                di2Var.b1 = new o79(profileActivity, chat, di2Var);
                profileActivity.presentFragment(di2Var);
                return;
            case 2:
                te9 te9Var = (te9) this.b;
                x44 x44Var = (x44) this.c;
                if (te9Var.N.getTag() == null) {
                    int max = (int) Math.max(1.0f, te9Var.getValue());
                    eq6 eq6Var = (eq6) x44Var.b;
                    TLRPC.User user = (TLRPC.User) x44Var.c;
                    if (eq6Var.getLocationController().h(eq6Var.p0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eq6Var.getParentActivity());
                        alertDialog$Builder.a.V = xo6.M0(2131745006, null);
                        alertDialog$Builder.a.X = xo6.M0(2131745007, null);
                        alertDialog$Builder.j(xo6.M0(2131745008, null), new xg(eq6Var, user, max, (byte) 8));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        eq6Var.showDialog(alertDialog$Builder.a);
                        objArr = null;
                    } else {
                        eq6Var.R.P = true;
                        eq6Var.c.setImageResource(2131232226);
                        eq6Var.z0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        eq6Var.getLocationController().o(max, eq6Var.p0, true);
                        objArr = 1;
                    }
                    if (objArr != null) {
                        te9Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                gf9 gf9Var = (gf9) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = gf9Var.a[0].getText().toString();
                String obj2 = gf9Var.a[3].getText().toString();
                String obj3 = gf9Var.a[2].getText().toString();
                String obj4 = gf9Var.a[1].getText().toString();
                String obj5 = gf9Var.a[4].getText().toString();
                try {
                    if (gf9Var.w == 3) {
                        sj6 a = bf9.a();
                        a.o(gf9Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        gf9Var.i0(context, a.c().e());
                        return;
                    }
                    if (!TextUtils.isEmpty(obj)) {
                        sb.append("server=");
                        sb.append(URLEncoder.encode(obj, "UTF-8"));
                    }
                    if (!TextUtils.isEmpty(obj4)) {
                        if (sb.length() != 0) {
                            sb.append("&");
                        }
                        sb.append("port=");
                        sb.append(URLEncoder.encode(obj4, "UTF-8"));
                    }
                    if (gf9Var.w == 2) {
                        str = "https://t.me/proxy?";
                        if (sb.length() != 0) {
                            sb.append("&");
                        }
                        sb.append("secret=");
                        sb.append(URLEncoder.encode(obj5, "UTF-8"));
                    } else {
                        str = "https://t.me/socks?";
                        if (!TextUtils.isEmpty(obj3)) {
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("user=");
                            sb.append(URLEncoder.encode(obj3, "UTF-8"));
                        }
                        if (!TextUtils.isEmpty(obj2)) {
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("pass=");
                            sb.append(URLEncoder.encode(obj2, "UTF-8"));
                        }
                    }
                    if (sb.length() != 0) {
                        gf9Var.i0(context, str.concat(sb.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                cg9 cg9Var = (cg9) this.b;
                Context context2 = (Context) this.c;
                Uri D0 = cn.D0(cg9Var.k1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (D0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", D0);
                    try {
                        cn.X(context2).startActivityForResult(Intent.createChooser(intent, cg9Var.n0.getText()), 500);
                        return;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            case 5:
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", (String) this.b);
                Intent createChooser = Intent.createChooser(intent2, xo6.M0(2131745011, null));
                createChooser.setFlags(268435456);
                ((Context) this.c).startActivity(createChooser);
                return;
            case 6:
                cn9 cn9Var = (cn9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList = cn9Var.R1;
                if (!arrayList.isEmpty()) {
                    dd5 dd5Var = cn9Var.U1;
                    if (!dd5Var.U) {
                        dd5Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj6 = arrayList.get(i2);
                            i2++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(km3.n(tL_myBoost.peer)));
                        }
                        nq0.a(chat2.id, arrayList2, new gx0(cn9Var, chat2, arrayList2, hashSet, (byte) 18), new sj7(cn9Var, (byte) 27));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                yu9 yu9Var = (yu9) this.b;
                xu9 xu9Var = (xu9) this.c;
                g76 I = g76.I(yu9Var.c, yu9Var.K0, yu9Var.U1);
                I.b(2131231903, xo6.M0(2131745697, null), new tu9(xu9Var, (byte) 3), false);
                I.b(2131231901, xo6.M0(2131745701, null), new tu9(xu9Var, (byte) 4), false);
                I.b(2131231902, xo6.M0(2131745699, null), new tu9(xu9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, cn.M(-8.0f));
                I.c0();
                return;
            case 8:
                ((ly9) this.b).r0((Context) this.c, view);
                return;
            case 9:
                nia niaVar2 = (nia) this.b;
                Context context3 = (Context) this.c;
                if (niaVar2.x == null) {
                    boolean[] zArr2 = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    l9a l9aVar = new l9a(niaVar2, zArr2, (byte) 5);
                    Pattern pattern = el.a;
                    if (context3 == null) {
                        niaVar = niaVar2;
                        zArr = zArr2;
                    } else {
                        int v0 = l8c.v0(null, l8c.d5, false);
                        int v02 = l8c.v0(null, l8c.b5, false);
                        l8c.v0(null, l8c.sj, false);
                        l8c.v0(null, l8c.wj, false);
                        l8c.v0(null, l8c.y8, false);
                        l8c.v0(null, l8c.A8, false);
                        l8c.v0(null, l8c.c6, false);
                        int v03 = l8c.v0(null, l8c.Bi, false);
                        int v04 = l8c.v0(null, l8c.xi, false);
                        int v05 = l8c.v0(null, l8c.zi, false);
                        fxd fxdVar3 = new fxd(context3, (h8c) null);
                        ((i01) fxdVar3.b).x0 = false;
                        h68 h68Var = new h68(context3, null);
                        h68Var.setTextColor(v0);
                        h68Var.setTextOffset(cn.M(10.0f));
                        h68Var.setItemCount(5);
                        h68 h68Var2 = new h68(context3, null);
                        h68Var2.setItemCount(5);
                        h68Var2.setTextColor(v0);
                        h68Var2.setTextOffset(-cn.M(10.0f));
                        h68 h68Var3 = new h68(context3, null);
                        h68Var3.setItemCount(5);
                        h68Var3.setTextColor(v0);
                        h68Var3.setTextOffset(-cn.M(34.0f));
                        vj vjVar = new vj(context3, h68Var, h68Var2, h68Var3, (byte) 4);
                        vjVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        vjVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(xo6.M0(2131745079, null));
                        textView.setTextColor(v0);
                        ax2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new s8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        vjVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context3, (byte) 4);
                        linearLayout.addView(h68Var, mgf.l(0.5f, 0, 270));
                        h68Var.setMinValue(0);
                        h68Var.setMaxValue(365);
                        h68Var.setWrapSelectorWheel(false);
                        h68Var.setFormatter(new wh((byte) 5));
                        eg egVar = new eg(h68Var, h68Var2, h68Var3, (byte) 2);
                        h68Var.setOnValueChangedListener(egVar);
                        h68Var2.setMinValue(0);
                        h68Var2.setMaxValue(23);
                        linearLayout.addView(h68Var2, mgf.l(0.2f, 0, 270));
                        h68Var2.setFormatter(new wh((byte) 6));
                        h68Var2.setOnValueChangedListener(egVar);
                        h68Var3.setMinValue(0);
                        h68Var3.setMaxValue(59);
                        h68Var3.setValue(0);
                        h68Var3.setFormatter(new wh((byte) 7));
                        linearLayout.addView(h68Var3, mgf.l(0.3f, 0, 270));
                        h68Var3.setOnValueChangedListener(egVar);
                        if (currentTimeMillis > 0 && currentTimeMillis != 2147483646) {
                            fxdVar = fxdVar3;
                            long j4 = currentTimeMillis * 1000;
                            niaVar = niaVar2;
                            zArr = zArr2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                h68Var3.setValue(calendar.get(12));
                                h68Var2.setValue(calendar.get(11));
                                h68Var.setValue(timeInMillis);
                            }
                        } else {
                            niaVar = niaVar2;
                            zArr = zArr2;
                            fxdVar = fxdVar3;
                        }
                        el.g(null, null, 0L, 0L, 0, h68Var, h68Var2, h68Var3);
                        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(v03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(cn.o());
                        int M = cn.M(8.0f);
                        acVar.setBackgroundDrawable(l8c.h0(M, M, M, M, v04, v05, v05));
                        acVar.setText(xo6.M0(2131745081, null));
                        vjVar.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
                        fxd fxdVar4 = fxdVar;
                        fxdVar2 = fxdVar4;
                        acVar.setOnClickListener(new sh(h68Var, h68Var2, h68Var3, calendar, l9aVar, fxdVar4, (byte) 1));
                        i01 i01Var = (i01) fxdVar2.b;
                        i01Var.Q = vjVar;
                        i01Var.show();
                        i01Var.o0(v02);
                        i01Var.F(v02);
                    }
                    ch chVar = new ch(niaVar, zArr, (byte) 14);
                    i01 i01Var2 = (i01) fxdVar2.b;
                    i01Var2.J0 = chVar;
                    i01Var2.show();
                    niaVar.x = i01Var2;
                    niaVar.a(false);
                    return;
                }
                return;
            case 10:
                tka tkaVar = (tka) this.b;
                l91 l91Var = (l91) this.c;
                HashSet hashSet2 = tkaVar.T1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = tkaVar.S1.l;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size2) {
                                Object obj7 = arrayList4.get(i3);
                                i3++;
                                savedStarGift = (TL_stars.SavedStarGift) obj7;
                                int i4 = savedStarGift.msg_id;
                                if (i4 != 0) {
                                    if (i4 == longValue) {
                                    }
                                }
                                if (savedStarGift.saved_id == longValue) {
                                }
                            } else {
                                savedStarGift = null;
                            }
                        }
                        if (savedStarGift != null) {
                            arrayList3.add(savedStarGift);
                        }
                    }
                    l91Var.a(arrayList3);
                    tkaVar.dismiss();
                    return;
                }
                return;
            case 11:
                pgb pgbVar = ((ska) this.b).c.S1;
                pgbVar.e = !pgbVar.e;
                ((rka) this.c).run();
                pgbVar.k(true);
                return;
            case 12:
                xka xkaVar = (xka) this.b;
                g18 g18Var = (g18) this.c;
                if (xkaVar.T1.g() != 0) {
                    g18Var.a(new ArrayList(xkaVar.U1.values()));
                    xkaVar.dismiss();
                    return;
                }
                return;
            case 13:
                uma umaVar = (uma) this.b;
                vh9 vh9Var = (vh9) this.c;
                f81 f81Var = umaVar.o1;
                if (f81Var.h0 && !f81Var.U) {
                    cn.x1(umaVar.l1);
                    f81Var.setLoading(true);
                    vh9Var.a(umaVar.x1);
                    return;
                }
                return;
            case 14:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.M0.run();
                Integer num = (Integer) view.getTag();
                if (num.intValue() == 0) {
                    i = 7;
                } else if (num.intValue() == 1) {
                    i = 90;
                } else if (num.intValue() == 2) {
                    i = 183;
                } else if (num.intValue() == 3) {
                    i = 365;
                } else {
                    i = 0;
                }
                TLMethod_account_setAuthorizationTTL tLMethod_account_setAuthorizationTTL = new TLMethod_account_setAuthorizationTTL();
                tLMethod_account_setAuthorizationTTL.authorization_ttl_days = i;
                sessionsActivity.s = i;
                uta utaVar = sessionsActivity.a;
                if (utaVar != null) {
                    utaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(tLMethod_account_setAuthorizationTTL, new lj2((byte) 0));
                return;
            case 15:
                v4b v4bVar = (v4b) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        return;
                    } else {
                        v4bVar.W(s7Var.getFilter());
                        return;
                    }
                }
                return;
            case 16:
                g8b g8bVar = (g8b) this.b;
                f8b f8bVar = (f8b) this.c;
                String str2 = f8bVar.a;
                if (!f8bVar.p0) {
                    if (!f8bVar.r0) {
                        if (f8bVar.q0) {
                            DictationAsr.f0(str2);
                            if (DictationAsr.M()) {
                                DictationAsr.C0(str2);
                            } else {
                                DictationAsr.E0(str2, true);
                            }
                        } else {
                            DictationAsr.E(f8bVar.L, str2);
                        }
                    }
                } else if (DictationAsr.M()) {
                    DictationAsr.C0(str2);
                } else {
                    DictationAsr.E0(str2, !DictationAsr.Q(str2));
                }
                f8bVar.f();
                g8bVar.q0();
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(djb.S0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                return;
            case 18:
                pab pabVar = (pab) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                jab jabVar = pabVar.i2;
                int i5 = pabVar.t2;
                if (i5 == 2) {
                    jabVar.setPreviewingAttributes(arrayList5);
                    pabVar.X0(1);
                    return;
                } else if (i5 == 1) {
                    lab labVar2 = new lab(jabVar.getUpgradeBackdropAttribute(), jabVar.getUpgradePatternAttribute(), jabVar.getUpgradeImageViewAttribute());
                    pabVar.n2 = labVar2;
                    jabVar.setPreviewAttributes(labVar2);
                    pabVar.X0(2);
                    return;
                } else {
                    return;
                }
            case 19:
                lab labVar3 = (lab) this.c;
                pab pabVar2 = ((kab) this.b).T;
                int i6 = pabVar2.t2;
                jab jabVar2 = pabVar2.i2;
                if (i6 == 1) {
                    pabVar2.n2 = new lab(jabVar2.getUpgradeBackdropAttribute(), jabVar2.getUpgradePatternAttribute(), jabVar2.getUpgradeImageViewAttribute());
                    pabVar2.X0(2);
                }
                int i7 = pabVar2.d2.s;
                lab labVar4 = pabVar2.n2;
                if (labVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = labVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = labVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = labVar4.b;
                    if (i7 == 1) {
                        labVar = new lab(labVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        labVar = new lab(stargiftattributebackdrop, labVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        labVar = new lab(stargiftattributebackdrop, stargiftattributepattern, labVar3.c);
                    }
                }
                pabVar2.n2 = labVar;
                jabVar2.setPreviewAttributes(labVar);
                pabVar2.Z0();
                return;
            case 20:
                ((meb) this.b).v2((CharSequence) this.c);
                return;
            case 21:
                meb mebVar = (meb) this.b;
                boolean z2 = !mebVar.B3;
                mebVar.B3 = z2;
                ((jl2) this.c).c(z2, true);
                return;
            case 22:
                m31.w(((meb) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                return;
            case 23:
                m31.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                return;
            case 24:
                llb llbVar = ((rkb) this.b).h0;
                llbVar.getOrCreateStoryViewer().G(llbVar.getParentActivity(), ((jlb) this.c).b(), llbVar.G0, cqb.a(llbVar.W));
                return;
            case 25:
                vkb vkbVar = (vkb) this.b;
                uh6 uh6Var = (uh6) this.c;
                int i8 = vkbVar.c;
                wkb wkbVar = vkbVar.d;
                ot4 ot4Var = vkbVar.a;
                if (ot4Var.c) {
                    ArrayList arrayList6 = wkbVar.n;
                    ji0 ji0Var = wkbVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            if (i9 == i8 || !((vkb) arrayList6.get(i9)).a.c || !((vkb) arrayList6.get(i9)).a.b) {
                                i9++;
                            }
                        } else {
                            z = true;
                        }
                    }
                    wkbVar.f();
                    if (z) {
                        cn.D3(ot4Var);
                        return;
                    }
                    ot4Var.setChecked(!ot4Var.b);
                    uh6Var.n = ot4Var.b;
                    wkbVar.b.z();
                    if (wkbVar.r.c > 0 && i8 < ji0Var.d.size()) {
                        ((uh6) ji0Var.d.get(i8)).n = ot4Var.b;
                        ji0Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                bnb bnbVar = (bnb) this.b;
                t82 t82Var = (t82) this.c;
                ymb[] ymbVarArr = bnbVar.L;
                if (ymbVarArr != null && ymbVarArr.length != 0 && bnbVar.M != null && (j = bnbVar.j(bnbVar.r0, bnbVar.s0)) != null) {
                    t82Var.a(j);
                    return;
                }
                return;
            case 27:
                p13.e().l(((eob) this.b).r.f2);
                p13.e().n((mmb) this.c);
                return;
            case 28:
                qsb qsbVar = (qsb) this.b;
                rpb rpbVar = (rpb) this.c;
                v04 v04Var = qsbVar.S1;
                try {
                    charSequence = ((ClipboardManager) qsbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qsbVar.getContext());
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
                if (charSequence != null) {
                    v04Var.d.setText(charSequence.toString());
                    u04 u04Var = v04Var.d;
                    u04Var.setSelection(0, u04Var.getText().length());
                }
                rpbVar.run();
                return;
            default:
                svb svbVar = (svb) this.b;
                new dtb((Activity) this.c, svbVar.c, true, svbVar.B0, new dub(svbVar, (byte) 21), svbVar.a).show();
                return;
        }
    }
}
