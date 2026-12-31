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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
public final class su8 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public su8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        Object[] objArr;
        String str;
        f4a f4aVar;
        nj njVar;
        jt2 jt2Var;
        etc etcVar;
        int i;
        b6b j;
        jt2 jt2Var2 = null;
        CharSequence charSequence = null;
        r13 = null;
        eua euaVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                iqb iqbVar = (iqb) this.c;
                RectF rectF = ProfileActivity.o7;
                long j2 = profileActivity.h1;
                long j3 = profileActivity.H1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = iqbVar.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity.K2;
                if (channelParticipant != null) {
                    tL_chatBannedRights = channelParticipant.banned_rights;
                } else {
                    tL_chatBannedRights = null;
                }
                ce2 ce2Var = new ce2(j2, j3, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
                ce2Var.b1 = new mv8(profileActivity, iqbVar, ce2Var);
                profileActivity.presentFragment(ce2Var);
                return;
            case 1:
                a29 a29Var = (a29) this.b;
                sv3 sv3Var = (sv3) this.c;
                if (a29Var.N.getTag() == null) {
                    int max = (int) Math.max(1.0f, a29Var.getValue());
                    vg6 vg6Var = (vg6) sv3Var.b;
                    s8d s8dVar = (s8d) sv3Var.c;
                    if (vg6Var.getLocationController().h(vg6Var.p0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg6Var.getParentActivity());
                        alertDialog$Builder.a.V = rf6.M0(2131744976, null);
                        alertDialog$Builder.a.X = rf6.M0(2131744977, null);
                        alertDialog$Builder.j(rf6.M0(2131744978, null), new ug(vg6Var, s8dVar, max, (byte) 8));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        vg6Var.showDialog(alertDialog$Builder.a);
                        objArr = null;
                    } else {
                        vg6Var.R.P = true;
                        vg6Var.c.setImageResource(2131232226);
                        vg6Var.y0().k(0L, 24, Integer.valueOf(max), s8dVar, null, null);
                        vg6Var.getLocationController().o(max, vg6Var.p0, true);
                        objArr = 1;
                    }
                    if (objArr != null) {
                        a29Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                n29 n29Var = (n29) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = n29Var.a[0].getText().toString();
                String obj2 = n29Var.a[3].getText().toString();
                String obj3 = n29Var.a[2].getText().toString();
                String obj4 = n29Var.a[1].getText().toString();
                String obj5 = n29Var.a[4].getText().toString();
                try {
                    if (n29Var.w == 3) {
                        x96 a = i29.a();
                        a.o(n29Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        n29Var.i0(context, a.c().e());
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
                    if (n29Var.w == 2) {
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
                        n29Var.i0(context, str.concat(sb.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 3:
                j39 j39Var = (j39) this.b;
                Context context2 = (Context) this.c;
                Uri D0 = pm.D0(j39Var.k1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (D0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", D0);
                    try {
                        pm.X(context2).startActivityForResult(Intent.createChooser(intent, j39Var.n0.getText()), 500);
                        return;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            case 4:
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", (String) this.b);
                Intent createChooser = Intent.createChooser(intent2, rf6.M0(2131744981, null));
                createChooser.setFlags(268435456);
                ((Context) this.c).startActivity(createChooser);
                return;
            case 5:
                z99 z99Var = (z99) this.b;
                iqb iqbVar2 = (iqb) this.c;
                ArrayList arrayList = z99Var.R1;
                if (!arrayList.isEmpty()) {
                    a65 a65Var = z99Var.U1;
                    if (!a65Var.U) {
                        a65Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj6 = arrayList.get(i2);
                            i2++;
                            djc djcVar = (djc) obj6;
                            arrayList2.add(Integer.valueOf(djcVar.slot));
                            hashSet.add(Long.valueOf(nth.n(djcVar.peer)));
                        }
                        fp0.a(iqbVar2.id, arrayList2, new qv0(z99Var, iqbVar2, arrayList2, hashSet, (byte) 18), new i87(z99Var, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 6:
                th9 th9Var = (th9) this.b;
                sh9 sh9Var = (sh9) this.c;
                wx5 I = wx5.I(th9Var.c, th9Var.K0, th9Var.U1);
                I.b(2131231903, rf6.M0(2131745667, null), new oh9(sh9Var, (byte) 3), false);
                I.b(2131231901, rf6.M0(2131745671, null), new oh9(sh9Var, (byte) 4), false);
                I.b(2131231902, rf6.M0(2131745669, null), new oh9(sh9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, pm.M(-8.0f));
                I.c0();
                return;
            case 7:
                ((zk9) this.b).r0((Context) this.c, view);
                return;
            case 8:
                f4a f4aVar2 = (f4a) this.b;
                Context context3 = (Context) this.c;
                if (f4aVar2.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    zs9 zs9Var = new zs9(f4aVar2, zArr, (byte) 6);
                    Pattern pattern = sk.a;
                    if (context3 == null) {
                        f4aVar = f4aVar2;
                    } else {
                        int v0 = ave.v0(null, ave.d5, false);
                        int v02 = ave.v0(null, ave.b5, false);
                        ave.v0(null, ave.sj, false);
                        ave.v0(null, ave.wj, false);
                        ave.v0(null, ave.y8, false);
                        ave.v0(null, ave.A8, false);
                        ave.v0(null, ave.c6, false);
                        int v03 = ave.v0(null, ave.Bi, false);
                        int v04 = ave.v0(null, ave.xi, false);
                        int v05 = ave.v0(null, ave.zi, false);
                        jt2 jt2Var3 = new jt2(context3, (wue) null);
                        ((sy0) jt2Var3.b).x0 = false;
                        vv7 vv7Var = new vv7(context3, null);
                        vv7Var.setTextColor(v0);
                        vv7Var.setTextOffset(pm.M(10.0f));
                        vv7Var.setItemCount(5);
                        vv7 vv7Var2 = new vv7(context3, null);
                        vv7Var2.setItemCount(5);
                        vv7Var2.setTextColor(v0);
                        vv7Var2.setTextOffset(-pm.M(10.0f));
                        vv7 vv7Var3 = new vv7(context3, null);
                        vv7Var3.setItemCount(5);
                        vv7Var3.setTextColor(v0);
                        vv7Var3.setTextOffset(-pm.M(34.0f));
                        nj njVar2 = new nj(context3, vv7Var, vv7Var2, vv7Var3, (byte) 4);
                        njVar2.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        njVar2.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(rf6.M0(2131745049, null));
                        textView.setTextColor(v0);
                        os2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new s8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        njVar2.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context3, (byte) 8);
                        linearLayout.addView(vv7Var, g2i.l(0.5f, 0, 270));
                        vv7Var.setMinValue(0);
                        vv7Var.setMaxValue(365);
                        vv7Var.setWrapSelectorWheel(false);
                        vv7Var.setFormatter(new uh((byte) 5));
                        cg cgVar = new cg(vv7Var, vv7Var2, vv7Var3, (byte) 2);
                        vv7Var.setOnValueChangedListener(cgVar);
                        vv7Var2.setMinValue(0);
                        vv7Var2.setMaxValue(23);
                        linearLayout.addView(vv7Var2, g2i.l(0.2f, 0, 270));
                        vv7Var2.setFormatter(new uh((byte) 6));
                        vv7Var2.setOnValueChangedListener(cgVar);
                        vv7Var3.setMinValue(0);
                        vv7Var3.setMaxValue(59);
                        vv7Var3.setValue(0);
                        vv7Var3.setFormatter(new uh((byte) 7));
                        linearLayout.addView(vv7Var3, g2i.l(0.3f, 0, 270));
                        vv7Var3.setOnValueChangedListener(cgVar);
                        if (currentTimeMillis > 0 && currentTimeMillis != 2147483646) {
                            jt2Var = jt2Var3;
                            long j4 = currentTimeMillis * 1000;
                            f4aVar = f4aVar2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            njVar = njVar2;
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                vv7Var3.setValue(calendar.get(12));
                                vv7Var2.setValue(calendar.get(11));
                                vv7Var.setValue(timeInMillis);
                            }
                        } else {
                            f4aVar = f4aVar2;
                            njVar = njVar2;
                            jt2Var = jt2Var3;
                        }
                        sk.g(null, null, 0L, 0L, 0, vv7Var, vv7Var2, vv7Var3);
                        acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(v03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(pm.o());
                        int M = pm.M(8.0f);
                        acVar.setBackgroundDrawable(ave.h0(M, M, M, M, v04, v05, v05));
                        acVar.setText(rf6.M0(2131745051, null));
                        njVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
                        jt2 jt2Var4 = jt2Var;
                        jt2Var2 = jt2Var4;
                        acVar.setOnClickListener(new qh(vv7Var, vv7Var2, vv7Var3, calendar, zs9Var, jt2Var4, (byte) 1));
                        sy0 sy0Var = (sy0) jt2Var2.b;
                        sy0Var.Q = njVar;
                        sy0Var.show();
                        sy0Var.o0(v02);
                        sy0Var.E(v02);
                    }
                    ah ahVar = new ah(f4aVar, zArr, (byte) 14);
                    sy0 sy0Var2 = (sy0) jt2Var2.b;
                    sy0Var2.J0 = ahVar;
                    sy0Var2.show();
                    f4aVar.x = sy0Var2;
                    f4aVar.a(false);
                    return;
                }
                return;
            case 9:
                d6a d6aVar = (d6a) this.b;
                p71 p71Var = (p71) this.c;
                HashSet hashSet2 = d6aVar.T1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = d6aVar.S1.l;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size2) {
                                Object obj7 = arrayList4.get(i3);
                                i3++;
                                etcVar = (etc) obj7;
                                int i4 = etcVar.msg_id;
                                if (i4 != 0) {
                                    if (i4 == longValue) {
                                    }
                                }
                                if (etcVar.saved_id == longValue) {
                                }
                            } else {
                                etcVar = null;
                            }
                        }
                        if (etcVar != null) {
                            arrayList3.add(etcVar);
                        }
                    }
                    p71Var.a(arrayList3);
                    d6aVar.dismiss();
                    return;
                }
                return;
            case 10:
                c0b c0bVar = ((c6a) this.b).c.S1;
                c0bVar.e = !c0bVar.e;
                ((b6a) this.c).run();
                c0bVar.k(true);
                return;
            case 11:
                g6a g6aVar = (g6a) this.b;
                uq7 uq7Var = (uq7) this.c;
                if (g6aVar.T1.g() != 0) {
                    uq7Var.a(new ArrayList(g6aVar.U1.values()));
                    g6aVar.dismiss();
                    return;
                }
                return;
            case 12:
                c8a c8aVar = (c8a) this.b;
                li9 li9Var = (li9) this.c;
                k61 k61Var = c8aVar.o1;
                if (k61Var.h0 && !k61Var.U) {
                    pm.x1(c8aVar.l1);
                    k61Var.setLoading(true);
                    li9Var.a(c8aVar.x1);
                    return;
                }
                return;
            case 13:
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
                ?? tLMethod = new TLMethod();
                tLMethod.authorization_ttl_days = i;
                sessionsActivity.s = i;
                st stVar = sessionsActivity.a;
                if (stVar != null) {
                    stVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
                return;
            case 14:
                poa poaVar = (poa) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        return;
                    } else {
                        poaVar.X(s7Var.getFilter());
                        return;
                    }
                }
                return;
            case 15:
                asa asaVar = (asa) this.b;
                zra zraVar = (zra) this.c;
                String str2 = zraVar.a;
                if (!zraVar.p0) {
                    if (!zraVar.r0) {
                        if (zraVar.q0) {
                            DictationAsr.f0(str2);
                            if (DictationAsr.M()) {
                                DictationAsr.C0(str2);
                            } else {
                                DictationAsr.E0(str2, true);
                            }
                        } else {
                            DictationAsr.E(zraVar.L, str2);
                        }
                    }
                } else if (DictationAsr.M()) {
                    DictationAsr.C0(str2);
                } else {
                    DictationAsr.E0(str2, !DictationAsr.Q(str2));
                }
                zraVar.f();
                asaVar.q0();
                return;
            case 16:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(n2b.S0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                return;
            case 17:
                iua iuaVar = (iua) this.b;
                ArrayList<hwc> arrayList5 = (ArrayList) this.c;
                dua duaVar = iuaVar.i2;
                int i5 = iuaVar.t2;
                if (i5 == 2) {
                    duaVar.setPreviewingAttributes(arrayList5);
                    iuaVar.X0(1);
                    return;
                } else if (i5 == 1) {
                    eua euaVar2 = new eua(duaVar.getUpgradeBackdropAttribute(), duaVar.getUpgradePatternAttribute(), duaVar.getUpgradeImageViewAttribute());
                    iuaVar.n2 = euaVar2;
                    duaVar.setPreviewAttributes(euaVar2);
                    iuaVar.X0(2);
                    return;
                } else {
                    return;
                }
            case 18:
                eua euaVar3 = (eua) this.c;
                iua iuaVar2 = (iua) ((zb) this.b).U;
                int i6 = iuaVar2.t2;
                dua duaVar2 = iuaVar2.i2;
                if (i6 == 1) {
                    iuaVar2.n2 = new eua(duaVar2.getUpgradeBackdropAttribute(), duaVar2.getUpgradePatternAttribute(), duaVar2.getUpgradeImageViewAttribute());
                    iuaVar2.X0(2);
                }
                int i7 = iuaVar2.d2.s;
                eua euaVar4 = iuaVar2.n2;
                if (euaVar4 != null) {
                    twc twcVar = euaVar4.a;
                    vwc vwcVar = euaVar4.c;
                    zwc zwcVar = euaVar4.b;
                    if (i7 == 1) {
                        euaVar = new eua(euaVar3.a, zwcVar, vwcVar);
                    } else if (i7 == 2) {
                        euaVar = new eua(twcVar, euaVar3.b, vwcVar);
                    } else if (i7 == 0) {
                        euaVar = new eua(twcVar, zwcVar, euaVar3.c);
                    }
                }
                iuaVar2.n2 = euaVar;
                duaVar2.setPreviewAttributes(euaVar);
                iuaVar2.Z0();
                return;
            case 19:
                zxa zxaVar = (zxa) this.b;
                boolean z2 = !zxaVar.B3;
                zxaVar.B3 = z2;
                ((bh2) this.c).c(z2, true);
                return;
            case 20:
                j4h.w(((zxa) this.b).getContext(), ((yrd) this.c).fragment_listed_url, false);
                return;
            case 21:
                ((zxa) this.b).w2((CharSequence) this.c);
                return;
            case 22:
                j4h.u((Context) this.b, ((kyc) this.c).transaction_url);
                return;
            case 23:
                t4b t4bVar = ((a4b) this.b).h0;
                t4bVar.getOrCreateStoryViewer().G(t4bVar.getParentActivity(), ((r4b) this.c).b(), t4bVar.G0, b9b.a(t4bVar.W));
                return;
            case 24:
                e4b e4bVar = (e4b) this.b;
                c86 c86Var = (c86) this.c;
                int i8 = e4bVar.c;
                f4b f4bVar = e4bVar.d;
                ym4 ym4Var = e4bVar.a;
                if (ym4Var.c) {
                    ArrayList arrayList6 = f4bVar.n;
                    hh0 hh0Var = f4bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            if (i9 == i8 || !((e4b) arrayList6.get(i9)).a.c || !((e4b) arrayList6.get(i9)).a.b) {
                                i9++;
                            }
                        } else {
                            z = true;
                        }
                    }
                    f4bVar.f();
                    if (z) {
                        pm.E3(ym4Var);
                        return;
                    }
                    ym4Var.setChecked(!ym4Var.b);
                    c86Var.n = ym4Var.b;
                    f4bVar.b.z();
                    if (f4bVar.r.c > 0 && i8 < hh0Var.d.size()) {
                        ((c86) hh0Var.d.get(i8)).n = ym4Var.b;
                        hh0Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 25:
                e6b e6bVar = (e6b) this.b;
                j52 j52Var = (j52) this.c;
                b6b[] b6bVarArr = e6bVar.L;
                if (b6bVarArr != null && b6bVarArr.length != 0 && e6bVar.M != null && (j = e6bVar.j(e6bVar.r0, e6bVar.s0)) != null) {
                    j52Var.a(j);
                    return;
                }
                return;
            case 26:
                zw2.e().l(((h7b) this.b).r.f2);
                zw2.e().n((p5b) this.c);
                return;
            case 27:
                qbb qbbVar = (qbb) this.b;
                q8b q8bVar = (q8b) this.c;
                zv3 zv3Var = qbbVar.S1;
                try {
                    charSequence = ((ClipboardManager) qbbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qbbVar.getContext());
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
                if (charSequence != null) {
                    zv3Var.d.setText(charSequence.toString());
                    yv3 yv3Var = zv3Var.d;
                    yv3Var.setSelection(0, yv3Var.getText().length());
                }
                q8bVar.run();
                return;
            case 28:
                neb nebVar = (neb) this.b;
                new zbb((Activity) this.c, nebVar.c, true, nebVar.B0, new ycb(nebVar, (byte) 21), nebVar.a).show();
                return;
            default:
                ((ol3) this.b).a((bqd) this.c);
                return;
        }
    }
}
