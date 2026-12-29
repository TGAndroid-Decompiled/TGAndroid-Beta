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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
public final class rz8 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public rz8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        Object[] objArr;
        String str;
        gaa gaaVar;
        int i;
        j75 j75Var;
        voc vocVar;
        int i2;
        cdb j;
        j75 j75Var2 = null;
        CharSequence charSequence = null;
        r13 = null;
        w0b w0bVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                o41.e();
                f21.u(((ProfileActivity) this.b).getParentActivity(), ((dbd) this.c).url);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                bxb bxbVar = (bxb) this.c;
                RectF rectF2 = ProfileActivity.o7;
                long j2 = profileActivity.h1;
                long j3 = profileActivity.H1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = bxbVar.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity.K2;
                if (channelParticipant != null) {
                    tL_chatBannedRights = channelParticipant.banned_rights;
                } else {
                    tL_chatBannedRights = null;
                }
                mf2 mf2Var = new mf2(j2, j3, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
                mf2Var.b1 = new o09(profileActivity, bxbVar, mf2Var);
                profileActivity.presentFragment(mf2Var);
                return;
            case 2:
                i79 i79Var = (i79) this.b;
                jx3 jx3Var = (jx3) this.c;
                if (i79Var.N.getTag() == null) {
                    int max = (int) Math.max(1.0f, i79Var.getValue());
                    lk6 lk6Var = (lk6) jx3Var.b;
                    k2d k2dVar = (k2d) jx3Var.c;
                    if (lk6Var.getLocationController().h(lk6Var.p0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lk6Var.getParentActivity());
                        alertDialog$Builder.a.V = fj6.M0(2131744976, null);
                        alertDialog$Builder.a.X = fj6.M0(2131744977, null);
                        alertDialog$Builder.j(fj6.M0(2131744978, null), new tg(lk6Var, k2dVar, max, (byte) 8));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        lk6Var.showDialog(alertDialog$Builder.a);
                        objArr = null;
                    } else {
                        lk6Var.R.P = true;
                        lk6Var.c.setImageResource(2131232226);
                        lk6Var.z0().k(0L, 24, Integer.valueOf(max), k2dVar, null, null);
                        lk6Var.getLocationController().o(max, lk6Var.p0, true);
                        objArr = 1;
                    }
                    if (objArr != null) {
                        i79Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                w79 w79Var = (w79) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = w79Var.a[0].getText().toString();
                String obj2 = w79Var.a[3].getText().toString();
                String obj3 = w79Var.a[2].getText().toString();
                String obj4 = w79Var.a[1].getText().toString();
                String obj5 = w79Var.a[4].getText().toString();
                try {
                    if (w79Var.w == 3) {
                        ld6 a = r79.a();
                        a.o(w79Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        w79Var.j0(context, a.c().e());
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
                    if (w79Var.w == 2) {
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
                        w79Var.j0(context, str.concat(sb.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                s89 s89Var = (s89) this.b;
                Context context2 = (Context) this.c;
                Uri D0 = nm.D0(s89Var.k1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (D0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", D0);
                    try {
                        nm.X(context2).startActivityForResult(Intent.createChooser(intent, s89Var.n0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, fj6.M0(2131744981, null));
                createChooser.setFlags(268435456);
                ((Context) this.c).startActivity(createChooser);
                return;
            case 6:
                kf9 kf9Var = (kf9) this.b;
                bxb bxbVar2 = (bxb) this.c;
                ArrayList arrayList = kf9Var.R1;
                if (!arrayList.isEmpty()) {
                    v85 v85Var = kf9Var.U1;
                    if (!v85Var.U) {
                        v85Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj6 = arrayList.get(i3);
                            i3++;
                            fjc fjcVar = (fjc) obj6;
                            arrayList2.add(Integer.valueOf(fjcVar.slot));
                            hashSet.add(Long.valueOf(gj3.n(fjcVar.peer)));
                        }
                        mp0.a(bxbVar2.id, arrayList2, new bw0(kf9Var, bxbVar2, arrayList2, hashSet, (byte) 18), new mc7(kf9Var, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                gn9 gn9Var = (gn9) this.b;
                fn9 fn9Var = (fn9) this.c;
                h16 I = h16.I(gn9Var.c, gn9Var.K0, gn9Var.U1);
                I.b(2131231903, fj6.M0(2131745667, null), new bn9(fn9Var, (byte) 3), false);
                I.b(2131231901, fj6.M0(2131745671, null), new bn9(fn9Var, (byte) 4), false);
                I.b(2131231902, fj6.M0(2131745669, null), new bn9(fn9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, nm.M(-8.0f));
                I.c0();
                return;
            case 8:
                ((qq9) this.b).s0((Context) this.c, view);
                return;
            case 9:
                gaa gaaVar2 = (gaa) this.b;
                Context context3 = (Context) this.c;
                if (gaaVar2.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    hv9 hv9Var = new hv9(gaaVar2, zArr, (byte) 7);
                    Pattern pattern = qk.a;
                    if (context3 == null) {
                        gaaVar = gaaVar2;
                    } else {
                        int v0 = yle.v0(null, yle.d5, false);
                        int v02 = yle.v0(null, yle.b5, false);
                        yle.v0(null, yle.sj, false);
                        yle.v0(null, yle.wj, false);
                        yle.v0(null, yle.y8, false);
                        yle.v0(null, yle.A8, false);
                        yle.v0(null, yle.c6, false);
                        int v03 = yle.v0(null, yle.Bi, false);
                        int v04 = yle.v0(null, yle.xi, false);
                        int v05 = yle.v0(null, yle.zi, false);
                        j75 j75Var3 = new j75(context3, (ule) null);
                        ((dz0) j75Var3.b).x0 = false;
                        c08 c08Var = new c08(context3, null);
                        c08Var.setTextColor(v0);
                        c08Var.setTextOffset(nm.M(10.0f));
                        c08Var.setItemCount(5);
                        c08 c08Var2 = new c08(context3, null);
                        c08Var2.setItemCount(5);
                        c08Var2.setTextColor(v0);
                        c08Var2.setTextOffset(-nm.M(10.0f));
                        c08 c08Var3 = new c08(context3, null);
                        c08Var3.setItemCount(5);
                        c08Var3.setTextColor(v0);
                        c08Var3.setTextOffset(-nm.M(34.0f));
                        lj ljVar = new lj(context3, c08Var, c08Var2, c08Var3, (byte) 4);
                        ljVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        ljVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(fj6.M0(2131745049, null));
                        textView.setTextColor(v0);
                        eu2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new q8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        ljVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        yb ybVar = new yb(context3, (byte) 8);
                        linearLayout.addView(c08Var, euh.l(0.5f, 0, 270));
                        c08Var.setMinValue(0);
                        c08Var.setMaxValue(365);
                        c08Var.setWrapSelectorWheel(false);
                        c08Var.setFormatter(new sh((byte) 5));
                        ag agVar = new ag(c08Var, c08Var2, c08Var3, (byte) 2);
                        c08Var.setOnValueChangedListener(agVar);
                        c08Var2.setMinValue(0);
                        c08Var2.setMaxValue(23);
                        linearLayout.addView(c08Var2, euh.l(0.2f, 0, 270));
                        c08Var2.setFormatter(new sh((byte) 6));
                        c08Var2.setOnValueChangedListener(agVar);
                        c08Var3.setMinValue(0);
                        c08Var3.setMaxValue(59);
                        c08Var3.setValue(0);
                        c08Var3.setFormatter(new sh((byte) 7));
                        linearLayout.addView(c08Var3, euh.l(0.3f, 0, 270));
                        c08Var3.setOnValueChangedListener(agVar);
                        if (currentTimeMillis > 0 && currentTimeMillis != 2147483646) {
                            j75Var = j75Var3;
                            long j4 = currentTimeMillis * 1000;
                            gaaVar = gaaVar2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            i = v02;
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                c08Var3.setValue(calendar.get(12));
                                c08Var2.setValue(calendar.get(11));
                                c08Var.setValue(timeInMillis);
                            }
                        } else {
                            gaaVar = gaaVar2;
                            i = v02;
                            j75Var = j75Var3;
                        }
                        qk.g(null, null, 0L, 0L, 0, c08Var, c08Var2, c08Var3);
                        ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                        ybVar.setGravity(17);
                        ybVar.setTextColor(v03);
                        ybVar.setTextSize(1, 14.0f);
                        ybVar.setTypeface(nm.o());
                        int M = nm.M(8.0f);
                        ybVar.setBackgroundDrawable(yle.h0(M, M, M, M, v04, v05, v05));
                        ybVar.setText(fj6.M0(2131745051, null));
                        ljVar.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
                        j75 j75Var4 = j75Var;
                        j75Var2 = j75Var4;
                        ybVar.setOnClickListener(new oh(c08Var, c08Var2, c08Var3, calendar, hv9Var, j75Var4, (byte) 1));
                        dz0 dz0Var = (dz0) j75Var2.b;
                        dz0Var.Q = ljVar;
                        dz0Var.show();
                        dz0Var.p0(i);
                        dz0Var.E(i);
                    }
                    yg ygVar = new yg(gaaVar, zArr, (byte) 14);
                    dz0 dz0Var2 = (dz0) j75Var2.b;
                    dz0Var2.J0 = ygVar;
                    dz0Var2.show();
                    gaaVar.x = dz0Var2;
                    gaaVar.a(false);
                    return;
                }
                return;
            case 10:
                dca dcaVar = (dca) this.b;
                b81 b81Var = (b81) this.c;
                HashSet hashSet2 = dcaVar.T1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = dcaVar.S1.l;
                        int size2 = arrayList4.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size2) {
                                Object obj7 = arrayList4.get(i4);
                                i4++;
                                vocVar = (voc) obj7;
                                int i5 = vocVar.msg_id;
                                if (i5 != 0) {
                                    if (i5 == longValue) {
                                    }
                                }
                                if (vocVar.saved_id == longValue) {
                                }
                            } else {
                                vocVar = null;
                            }
                        }
                        if (vocVar != null) {
                            arrayList3.add(vocVar);
                        }
                    }
                    b81Var.a(arrayList3);
                    dcaVar.dismiss();
                    return;
                }
                return;
            case 11:
                y6b y6bVar = ((cca) this.b).c.S1;
                y6bVar.e = !y6bVar.e;
                ((bca) this.c).run();
                y6bVar.k(true);
                return;
            case 12:
                gca gcaVar = (gca) this.b;
                bv7 bv7Var = (bv7) this.c;
                if (gcaVar.T1.g() != 0) {
                    bv7Var.a(new ArrayList(gcaVar.U1.values()));
                    gcaVar.dismiss();
                    return;
                }
                return;
            case 13:
                eea eeaVar = (eea) this.b;
                yn9 yn9Var = (yn9) this.c;
                w61 w61Var = eeaVar.o1;
                if (w61Var.h0 && !w61Var.U) {
                    nm.x1(eeaVar.l1);
                    w61Var.setLoading(true);
                    yn9Var.a(eeaVar.x1);
                    return;
                }
                return;
            case 14:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.M0.run();
                Integer num = (Integer) view.getTag();
                if (num.intValue() == 0) {
                    i2 = 7;
                } else if (num.intValue() == 1) {
                    i2 = 90;
                } else if (num.intValue() == 2) {
                    i2 = 183;
                } else if (num.intValue() == 3) {
                    i2 = 365;
                } else {
                    i2 = 0;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.authorization_ttl_days = i2;
                sessionsActivity.s = i2;
                n82 n82Var = sessionsActivity.a;
                if (n82Var != null) {
                    n82Var.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
                return;
            case 15:
                gva gvaVar = (gva) this.b;
                q7 q7Var = (q7) this.c;
                if (q7Var.getFilter().h) {
                    if (!q7Var.a.f) {
                        q7Var.setSelectedForDelete(true);
                        return;
                    } else {
                        gvaVar.Y(q7Var.getFilter());
                        return;
                    }
                }
                return;
            case 16:
                sya syaVar = (sya) this.b;
                rya ryaVar = (rya) this.c;
                String str2 = ryaVar.a;
                if (!ryaVar.p0) {
                    if (!ryaVar.r0) {
                        if (ryaVar.q0) {
                            DictationAsr.f0(str2);
                            if (DictationAsr.M()) {
                                DictationAsr.C0(str2);
                            } else {
                                DictationAsr.E0(str2, true);
                            }
                        } else {
                            DictationAsr.E(ryaVar.L, str2);
                        }
                    }
                } else if (DictationAsr.M()) {
                    DictationAsr.C0(str2);
                } else {
                    DictationAsr.E0(str2, !DictationAsr.Q(str2));
                }
                ryaVar.f();
                syaVar.r0();
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(l9b.S0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                return;
            case 18:
                a1b a1bVar = (a1b) this.b;
                ArrayList<xrc> arrayList5 = (ArrayList) this.c;
                v0b v0bVar = a1bVar.i2;
                int i6 = a1bVar.t2;
                if (i6 == 2) {
                    v0bVar.setPreviewingAttributes(arrayList5);
                    a1bVar.X0(1);
                    return;
                } else if (i6 == 1) {
                    w0b w0bVar2 = new w0b(v0bVar.getUpgradeBackdropAttribute(), v0bVar.getUpgradePatternAttribute(), v0bVar.getUpgradeImageViewAttribute());
                    a1bVar.n2 = w0bVar2;
                    v0bVar.setPreviewAttributes(w0bVar2);
                    a1bVar.X0(2);
                    return;
                } else {
                    return;
                }
            case 19:
                w0b w0bVar3 = (w0b) this.c;
                a1b a1bVar2 = (a1b) ((xb) this.b).U;
                int i7 = a1bVar2.t2;
                v0b v0bVar2 = a1bVar2.i2;
                if (i7 == 1) {
                    a1bVar2.n2 = new w0b(v0bVar2.getUpgradeBackdropAttribute(), v0bVar2.getUpgradePatternAttribute(), v0bVar2.getUpgradeImageViewAttribute());
                    a1bVar2.X0(2);
                }
                int i8 = a1bVar2.d2.s;
                w0b w0bVar4 = a1bVar2.n2;
                if (w0bVar4 != null) {
                    jsc jscVar = w0bVar4.a;
                    lsc lscVar = w0bVar4.c;
                    psc pscVar = w0bVar4.b;
                    if (i8 == 1) {
                        w0bVar = new w0b(w0bVar3.a, pscVar, lscVar);
                    } else if (i8 == 2) {
                        w0bVar = new w0b(jscVar, w0bVar3.b, lscVar);
                    } else if (i8 == 0) {
                        w0bVar = new w0b(jscVar, pscVar, w0bVar3.c);
                    }
                }
                a1bVar2.n2 = w0bVar;
                v0bVar2.setPreviewAttributes(w0bVar);
                a1bVar2.Z0();
                return;
            case 20:
                ((v4b) this.b).v2((CharSequence) this.c);
                return;
            case 21:
                v4b v4bVar = (v4b) this.b;
                boolean z2 = !v4bVar.B3;
                v4bVar.B3 = z2;
                ((oi2) this.c).c(z2, true);
                return;
            case 22:
                f21.w(((v4b) this.b).getContext(), ((ejd) this.c).fragment_listed_url, false);
                return;
            case 23:
                f21.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                return;
            case 24:
                sbb sbbVar = ((yab) this.b).h0;
                sbbVar.getOrCreateStoryViewer().G(sbbVar.getParentActivity(), ((qbb) this.c).b(), sbbVar.G0, fgb.a(sbbVar.W));
                return;
            case 25:
                cbb cbbVar = (cbb) this.b;
                nb6 nb6Var = (nb6) this.c;
                int i9 = cbbVar.c;
                dbb dbbVar = cbbVar.d;
                kp4 kp4Var = cbbVar.a;
                if (kp4Var.c) {
                    ArrayList arrayList6 = dbbVar.n;
                    nh0 nh0Var = dbbVar.c;
                    int size3 = arrayList6.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size3) {
                            if (i10 == i9 || !((cbb) arrayList6.get(i10)).a.c || !((cbb) arrayList6.get(i10)).a.b) {
                                i10++;
                            }
                        } else {
                            z = true;
                        }
                    }
                    dbbVar.f();
                    if (z) {
                        nm.E3(kp4Var);
                        return;
                    }
                    kp4Var.setChecked(!kp4Var.b);
                    nb6Var.n = kp4Var.b;
                    dbbVar.b.z();
                    if (dbbVar.r.c > 0 && i9 < nh0Var.d.size()) {
                        ((nb6) nh0Var.d.get(i9)).n = kp4Var.b;
                        nh0Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                fdb fdbVar = (fdb) this.b;
                n62 n62Var = (n62) this.c;
                cdb[] cdbVarArr = fdbVar.L;
                if (cdbVarArr != null && cdbVarArr.length != 0 && fdbVar.M != null && (j = fdbVar.j(fdbVar.r0, fdbVar.s0)) != null) {
                    n62Var.a(j);
                    return;
                }
                return;
            case 27:
                oy2.e().l(((ieb) this.b).r.f2);
                oy2.e().n((qcb) this.c);
                return;
            case 28:
                uib uibVar = (uib) this.b;
                ufb ufbVar = (ufb) this.c;
                qx3 qx3Var = uibVar.S1;
                try {
                    charSequence = ((ClipboardManager) uibVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(uibVar.getContext());
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
                if (charSequence != null) {
                    qx3Var.d.setText(charSequence.toString());
                    px3 px3Var = qx3Var.d;
                    px3Var.setSelection(0, px3Var.getText().length());
                }
                ufbVar.run();
                return;
            default:
                rlb rlbVar = (rlb) this.b;
                new ejb((Activity) this.c, rlbVar.c, true, rlbVar.B0, new dkb(rlbVar, (byte) 21), rlbVar.a).show();
                return;
        }
    }
}
