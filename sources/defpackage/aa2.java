package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;
public final class aa2 extends e6 {
    public final byte a;
    public final Object b;
    public final ss7 c;

    public aa2(ss7 ss7Var, Object obj, byte b) {
        this.a = b;
        this.c = ss7Var;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        VoIPService sharedInstance;
        int i4;
        ?? r11;
        int v0;
        int i5;
        int i6;
        int i7;
        String str;
        ?? r5;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        rsb rsbVar;
        boolean z;
        int i18;
        boolean z2;
        j6f j6fVar;
        fyb fybVar;
        byte b = this.a;
        Object obj = this.b;
        ss7 ss7Var = this.c;
        int i19 = 0;
        switch (b) {
            case 0:
                ga2 ga2Var = (ga2) ss7Var;
                if (i == -1) {
                    ga2Var.finishFragment();
                    return;
                } else if (i == 1) {
                    soa soaVar = ga2Var.r;
                    if (soaVar == null || !soaVar.y.f) {
                        String K = gd2.K(false, ga2Var.b0);
                        if (ga2Var.Z && !TextUtils.isEmpty(K)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ga2Var.getResourceProvider(), (Context) obj);
                            if (ga2Var.e0) {
                                i2 = 2131748308;
                            } else {
                                i2 = 2131748306;
                            }
                            String M0 = rf6.M0(i2, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (ga2Var.e0) {
                                i3 = 2131748309;
                            } else {
                                i3 = 2131748307;
                            }
                            bfVar.X = pm.X2(rf6.a0(null, null, i3, zo6.q(ga2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                            alertDialog$Builder.j(rf6.M0(2131751694, null), new xc1(this, (byte) 24));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            ga2Var.showDialog(bfVar);
                            return;
                        }
                        ga2Var.m0();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 1:
                rd5 rd5Var = (rd5) ss7Var;
                c8 c8Var = rd5Var.h3;
                if (i == -1) {
                    rd5Var.onBackPressed();
                    return;
                } else if (i == 1) {
                    rd5Var.S2.b.join_muted = false;
                    rd5Var.y1();
                    return;
                } else if (i == 2) {
                    rd5Var.S2.b.join_muted = true;
                    rd5Var.y1();
                    return;
                } else if (i == 3) {
                    rd5Var.W0(false);
                    return;
                } else if (i == 12) {
                    rd5Var.r1(true);
                    return;
                } else if (i == 13) {
                    rd5Var.r1(false);
                    return;
                } else if (i == 4) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rd5Var.getContext());
                    boolean W = gd2.W(rd5Var.R2);
                    bf bfVar2 = alertDialog$Builder2.a;
                    if (W) {
                        r5 = 0;
                        bfVar2.V = rf6.M0(2131742890, null);
                        bfVar2.X = rf6.M0(2131742891, null);
                    } else {
                        r5 = 0;
                        bfVar2.V = rf6.M0(2131742789, null);
                        bfVar2.X = rf6.M0(2131742790, null);
                    }
                    bfVar2.M = ave.Yg;
                    alertDialog$Builder2.j(rf6.M0(2131742791, r5), new sc5(this));
                    alertDialog$Builder2.g(rf6.M0(2131752532, r5), r5);
                    bfVar2.k(ave.v0(r5, ave.dh, false));
                    bfVar2.show();
                    TextView textView = (TextView) bfVar2.d(-1);
                    if (textView != null) {
                        bwe.X(textView, ave.eh, r5);
                    }
                    bfVar2.p(ave.v0(r5, ave.Qg, false));
                    return;
                } else if (i == 9) {
                    rd5Var.c3.callOnClick();
                    return;
                } else if (i == 5) {
                    ed2 ed2Var = rd5Var.S2;
                    if (ed2Var.w) {
                        boolean z3 = ed2Var.b.record_video_active;
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(rd5Var.getContext());
                        int i20 = ave.Yg;
                        bf bfVar3 = alertDialog$Builder3.a;
                        bfVar3.M = i20;
                        bfVar3.V = rf6.M0(2131742729, null);
                        if (gd2.W(rd5Var.R2)) {
                            bfVar3.X = rf6.M0(2131742862, null);
                        } else {
                            bfVar3.X = rf6.M0(2131742730, null);
                        }
                        alertDialog$Builder3.j(rf6.M0(2131744259, null), new y51(this, z3, (byte) 7));
                        alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                        bfVar3.k(ave.v0(null, ave.dh, false));
                        bfVar3.show();
                        bfVar3.p(ave.v0(null, ave.Wg, false));
                        return;
                    }
                    uc5 uc5Var = new uc5(this, rd5Var.getContext(), rd5Var.R2, rd5Var.x4);
                    if (rd5Var.e1()) {
                        uc5Var.y0(2);
                        return;
                    } else {
                        uc5Var.show();
                        return;
                    }
                } else if (i == 7) {
                    rd5Var.d2 = true;
                    rd5Var.o3.setVisibility(0);
                    rd5Var.p3.setVisibility(0);
                    rd5Var.d3.setVisibility(8);
                    rd5Var.r3.setVisibility(8);
                    rd5Var.s3.setVisibility(8);
                    rd5Var.q3.setVisibility(8);
                    rd5Var.l3.setVisibility(8);
                    rd5Var.e3.setVisibility(8);
                    rd5Var.m3.setVisibility(8);
                    rd5Var.n3.setVisibility(8);
                    rd5Var.c2.setVisibility(8);
                    rd5Var.f3.setVisibility(8);
                    rd5Var.g3.setVisibility(8);
                    c8Var.setVisibility(8);
                    t7 t7Var = rd5Var.a3;
                    o8 o8Var = t7Var.d;
                    if (o8Var != null && o8Var.isShowing()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
                        Point point = pm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(qp8.g(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        t7Var.X(true, true);
                        return;
                    }
                    return;
                } else if (i == 6) {
                    rd5Var.p2 = false;
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(rd5Var.getContext());
                    editTextBoldCursor.setBackgroundDrawable(ave.R(rd5Var.getContext()));
                    String str2 = "";
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(rd5Var.getContext());
                    int i21 = ave.Yg;
                    bf bfVar4 = alertDialog$Builder4.a;
                    bfVar4.M = i21;
                    if (gd2.W(rd5Var.R2)) {
                        str = null;
                        bfVar4.V = rf6.M0(2131742861, null);
                    } else {
                        str = null;
                        bfVar4.V = rf6.M0(2131742728, null);
                    }
                    bfVar4.B0 = false;
                    alertDialog$Builder4.g(rf6.M0(2131752532, str), new tg4(editTextBoldCursor, (byte) 1));
                    LinearLayout linearLayout = new LinearLayout(rd5Var.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder4.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i22 = ave.Wg;
                    bwe.X(editTextBoldCursor, i22, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    iqb iqbVar = rd5Var.R2;
                    if (iqbVar != null) {
                        str2 = iqbVar.title;
                    }
                    editTextBoldCursor.setHint(str2);
                    bwe.D(editTextBoldCursor, ave.Xg, null);
                    bwe.l(editTextBoldCursor, 30, i22, null);
                    editTextBoldCursor.setCursorSize(pm.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, g2i.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new ug4(alertDialog$Builder4, (byte) 1));
                    editTextBoldCursor.addTextChangedListener(new xg4(editTextBoldCursor, (byte) 1));
                    if (!TextUtils.isEmpty(rd5Var.S2.b.title)) {
                        editTextBoldCursor.setText(rd5Var.S2.b.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder4.j(rf6.M0(2131745475, null), new qu2(this, editTextBoldCursor, alertDialog$Builder4, false, (byte) 14));
                    bfVar4.k(ave.v0(null, ave.Og, false));
                    bfVar4.setOnShowListener(new tc5(this, bfVar4, editTextBoldCursor, (byte) 0));
                    bfVar4.setOnDismissListener(new wg4(editTextBoldCursor, (byte) 1));
                    bfVar4.show();
                    bfVar4.p(ave.v0(null, i22, false));
                    editTextBoldCursor.requestFocus();
                    return;
                } else if (i == 8) {
                    oz5.z0(rd5Var.getContext(), -rd5Var.V0(), rd5Var.m1, null, 2, rd5Var.t2, new sc5(this));
                    return;
                } else if (i == 14) {
                    gg7.g1().edit().putBoolean("asr_live_captions", !ec6.a()).apply();
                    boolean a = ec6.a();
                    rd5Var.i3.a(a, true);
                    if (a) {
                        i7 = 2131744728;
                    } else {
                        i7 = 2131744729;
                    }
                    c8Var.setSubtext(rf6.M0(i7, null));
                    rd5Var.C1();
                    return;
                } else if (i == 11) {
                    oia.E0 = !oia.E0;
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    edit.putBoolean("noiseSupression", oia.E0);
                    edit.apply();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null) {
                        sharedInstance2.setNoiseSupressionEnabled(oia.E0);
                        return;
                    }
                    return;
                } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    c50.t(null, 2131742907, arrayList, 2131232445, arrayList2);
                    arrayList3.add(0);
                    if (sharedInstance.hasEarpiece()) {
                        if (sharedInstance.isHeadsetPlugged()) {
                            i5 = 2131742909;
                        } else {
                            i5 = 2131742908;
                        }
                        arrayList.add(rf6.M0(i5, null));
                        if (sharedInstance.isHeadsetPlugged()) {
                            i6 = 2131232441;
                        } else {
                            i6 = 2131232443;
                        }
                        arrayList2.add(Integer.valueOf(i6));
                        arrayList3.add(1);
                    }
                    if (sharedInstance.isBluetoothHeadsetConnected()) {
                        String str3 = sharedInstance.currentBluetoothDeviceName;
                        if (str3 == null) {
                            str3 = rf6.M0(2131742911, null);
                        }
                        arrayList.add(str3);
                        arrayList2.add(2131232440);
                        arrayList3.add(2);
                    }
                    int size = arrayList.size();
                    CharSequence[] charSequenceArr = new CharSequence[size];
                    int[] iArr = new int[size];
                    for (int i23 = 0; i23 < size; i23++) {
                        charSequenceArr[i23] = (CharSequence) arrayList.get(i23);
                        iArr[i23] = ((Integer) arrayList2.get(i23)).intValue();
                    }
                    sy0 sy0Var = new sy0(1, (wue) null, (Context) ((LaunchActivity) obj), false);
                    sy0Var.D();
                    sy0Var.R = rf6.M0(2131742651, null);
                    sy0Var.S = true;
                    cj cjVar = new cj((Object) this, arrayList3, (byte) 6);
                    sy0Var.O = charSequenceArr;
                    sy0Var.P = iArr;
                    sy0Var.N = cjVar;
                    int i24 = ave.Tg;
                    sy0Var.o0(ave.v0(null, i24, false));
                    sy0Var.E(ave.v0(null, i24, false));
                    if (sharedInstance.getCurrentAudioRoute() == 1) {
                        i4 = 0;
                    } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                        i4 = 1;
                    } else {
                        i4 = 2;
                    }
                    sy0Var.show();
                    int v02 = ave.v0(null, ave.Wg, false);
                    ky0 ky0Var = sy0Var.n0;
                    if (ky0Var != null) {
                        ky0Var.setTextColor(v02);
                    }
                    int i25 = 0;
                    while (true) {
                        ArrayList arrayList4 = sy0Var.y0;
                        if (i25 < arrayList4.size()) {
                            my0 my0Var = (my0) arrayList4.get(i25);
                            if (i25 == i4) {
                                r11 = 0;
                                v0 = ave.v0(null, ave.Yg, false);
                                my0Var.f = true;
                            } else {
                                r11 = 0;
                                v0 = ave.v0(null, ave.Wg, false);
                            }
                            my0Var.setTextColor(v0);
                            my0Var.setIconColor(v0);
                            int i26 = ave.Qg;
                            rq9 d0 = ave.d0(en2.p(ave.v0(r11, i26, false), 12), 2, -1);
                            xve g = bwe.g(i26, 12);
                            my0Var.setBackground(d0);
                            bwe.j(my0Var, d0, r11, g, r11);
                            i25++;
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) ss7Var;
                if (i == -1) {
                    passcodeActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    passcodeActivity.H = !passcodeActivity.H;
                    pm.i3(new dr7(this, (c8) obj, (byte) 22), 150L);
                    passcodeActivity.h.setText("");
                    vk2[] vk2VarArr = passcodeActivity.n.f;
                    int length = vk2VarArr.length;
                    while (i19 < length) {
                        vk2VarArr[i19].setText("");
                        i19++;
                    }
                    passcodeActivity.F0();
                    return;
                } else {
                    return;
                }
            case 3:
                String str4 = (String) obj;
                d09 d09Var = (d09) ss7Var;
                long j = d09Var.h;
                long j2 = d09Var.f;
                if (i == -1) {
                    if (!d09Var.n && d09Var.r) {
                        i14 = ((e) d09Var).currentAccount;
                        gg7.w1(i14).c4.edit().putInt("notify2_" + str4, 0).apply();
                    }
                } else if (i == 1) {
                    i8 = ((e) d09Var).currentAccount;
                    SharedPreferences sharedPreferences = gg7.w1(i8).c4;
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putBoolean("custom_" + str4, true);
                    i9 = ((e) d09Var).currentAccount;
                    qub qubVar = (qub) gg7.w1(i9).W.f(j2);
                    if (d09Var.r) {
                        edit2.putInt("notify2_" + str4, 0);
                        if (j == 0) {
                            i13 = ((e) d09Var).currentAccount;
                            wi7.c0(i13).L1(j2, 0L);
                            if (qubVar != null) {
                                qubVar.notify_settings = new TLObject();
                            }
                        }
                    } else {
                        edit2.putInt("notify2_" + str4, 2);
                        if (j == 0) {
                            i10 = ((e) d09Var).currentAccount;
                            vu7.o(i10).Q(j2);
                            i11 = ((e) d09Var).currentAccount;
                            wi7.c0(i11).L1(j2, 1L);
                            if (qubVar != null) {
                                ?? tLObject = new TLObject();
                                qubVar.notify_settings = tLObject;
                                tLObject.mute_until = Integer.MAX_VALUE;
                            }
                        }
                    }
                    edit2.apply();
                    i12 = ((e) d09Var).currentAccount;
                    vu7.o(i12).g0(d09Var.f, d09Var.h, true);
                    if (d09Var.s != null) {
                        ?? obj2 = new Object();
                        obj2.d = j2;
                        obj2.b = true;
                        int i27 = zo6.i("notify2_", str4, sharedPreferences, 0);
                        obj2.c = i27;
                        if (i27 != 0) {
                            obj2.a = zo6.i("notifyuntil_", str4, sharedPreferences, 0);
                        }
                        d09Var.s.d(obj2);
                    }
                }
                d09Var.finishFragment();
                return;
            case 4:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ss7Var;
                ArrayList arrayList5 = proxyListActivity.I;
                if (i != -1) {
                    if (i != 0) {
                        if (i == 1) {
                            StringBuilder sb = new StringBuilder();
                            int size2 = arrayList5.size();
                            while (i19 < size2) {
                                Object obj3 = arrayList5.get(i19);
                                i19++;
                                nia niaVar = (nia) obj3;
                                if (sb.length() > 0) {
                                    sb.append("\n\n");
                                }
                                sb.append(niaVar.a.e());
                            }
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", sb.toString());
                            if (arrayList5.size() > 1) {
                                i16 = 2131744980;
                            } else {
                                i16 = 2131744981;
                            }
                            Intent createChooser = Intent.createChooser(intent, rf6.M0(i16, null));
                            createChooser.setFlags(268435456);
                            ((Context) obj).startActivity(createChooser);
                            st stVar = proxyListActivity.a;
                            if (stVar != null) {
                                stVar.F();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(proxyListActivity.getParentActivity());
                    if (arrayList5.size() > 1) {
                        i15 = 2131751433;
                    } else {
                        i15 = 2131751434;
                    }
                    String M02 = rf6.M0(i15, null);
                    bf bfVar5 = alertDialog$Builder5.a;
                    bfVar5.X = M02;
                    alertDialog$Builder5.g(rf6.M0(2131752532, null), null);
                    bfVar5.V = rf6.M0(2131751432, null);
                    alertDialog$Builder5.j(rf6.M0(2131751521, null), new s09(this, (byte) 2));
                    proxyListActivity.showDialog(bfVar5);
                    TextView textView2 = (TextView) bfVar5.d(-1);
                    if (textView2 != null) {
                        bwe.X(textView2, ave.k7, null);
                        return;
                    }
                    return;
                } else if (arrayList5.isEmpty()) {
                    proxyListActivity.finishFragment();
                    return;
                } else {
                    proxyListActivity.a.F();
                    return;
                }
            default:
                l6f l6fVar = (l6f) ss7Var;
                r5f r5fVar = l6fVar.s;
                ArrayList arrayList6 = l6fVar.b;
                HashSet hashSet = l6fVar.e0;
                long j3 = l6fVar.a;
                if (i == -1) {
                    if (hashSet.size() > 0) {
                        l6fVar.L0();
                        return;
                    } else {
                        l6fVar.finishFragment();
                        return;
                    }
                }
                switch (i) {
                    case 1:
                        r5f r5fVar2 = l6fVar.getMessagesController().m4;
                        r5fVar2.getClass();
                        ?? tLMethod = new TLMethod();
                        tLMethod.channel = r5fVar2.getMessagesController().j1(j3);
                        tLMethod.enabled = true;
                        r5fVar2.getConnectionsManager().sendRequest(tLMethod, new oka(r5fVar2, (byte) 13));
                        l6fVar.M = true;
                        wu1 wu1Var = new wu1(dd8.i(j3, "chat_id"));
                        wu1Var.Sa = true;
                        l6fVar.presentFragment(wu1Var);
                        return;
                    case 2:
                        lqb P0 = l6fVar.getMessagesController().P0(j3);
                        lqb lqbVar = l6fVar.N;
                        if (lqbVar != null && (rsbVar = lqbVar.participants) != null) {
                            P0.participants = rsbVar;
                        }
                        if (P0 != null) {
                            bm6 bm6Var = new bm6();
                            if (P0.participants != null) {
                                while (i19 < P0.participants.participants.size()) {
                                    bm6Var.k(P0.participants.participants.get(i19).user_id, null);
                                    i19++;
                                }
                            }
                            long j4 = P0.id;
                            i17 = ((e) l6fVar).currentAccount;
                            a6f a6fVar = new a6f(this, (Context) obj, i17, bm6Var, P0.id, l6fVar, j4);
                            a6fVar.e2 = new g02(this, j4, (byte) 15);
                            a6fVar.show();
                            return;
                        }
                        return;
                    case 3:
                        y4f m0 = y4f.m0(j3, 0L);
                        l6fVar.presentFragment(m0);
                        pm.i3(new s4f(m0, (byte) 1), 200L);
                        return;
                    case 4:
                    case 5:
                        if (hashSet.size() > 0) {
                            l6fVar.G0 = true;
                            l6fVar.R0 = true;
                            r5f r5fVar3 = l6fVar.s;
                            long j5 = l6fVar.a;
                            int intValue = ((Integer) hashSet.iterator().next()).intValue();
                            if (i == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            r5fVar3.u(j5, intValue, z, l6fVar);
                            l6fVar = l6fVar;
                        }
                        l6fVar.L0();
                        return;
                    case 6:
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            l6fVar.getNotificationsController().J(-j3, ((Integer) it.next()).intValue(), l6fVar.F0);
                        }
                        l6fVar.L0();
                        return;
                    case 7:
                        l6fVar.M0(hashSet, new ocb(this, (byte) 28));
                        return;
                    case 8:
                        ArrayList arrayList7 = new ArrayList(hashSet);
                        for (int i28 = 0; i28 < arrayList7.size(); i28++) {
                            fyb g2 = r5fVar.g(j3, ((Integer) arrayList7.get(i28)).intValue());
                            if (g2 != null) {
                                l6fVar.getMessagesController().z3(-j3, g2.id);
                                gg7 messagesController = l6fVar.getMessagesController();
                                long j6 = -j3;
                                int i29 = g2.top_message;
                                fac facVar = g2.topMessage;
                                if (facVar != null) {
                                    i18 = facVar.date;
                                } else {
                                    i18 = 0;
                                }
                                messagesController.u3(j6, i29, 0, i18, false, g2.id, 0, true, 0);
                                l6fVar.getMessagesStorage().l2(g2.top_message, 0, l6fVar.a, g2.id);
                            }
                        }
                        l6fVar.L0();
                        return;
                    case 9:
                    case 10:
                        l6fVar.R0 = true;
                        ArrayList arrayList8 = new ArrayList(hashSet);
                        for (int i30 = 0; i30 < arrayList8.size(); i30++) {
                            int intValue2 = ((Integer) arrayList8.get(i30)).intValue();
                            if (i == 9) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r5fVar.A(intValue2, j3, z2);
                        }
                        l6fVar.L0();
                        return;
                    case 11:
                        iqb O0 = l6fVar.getMessagesController().O0(Long.valueOf(j3));
                        sk.r(l6fVar, false, O0, null, false, true, false, false, new zs9(this, O0, (byte) 19));
                        return;
                    case 12:
                    case 13:
                        int i31 = 0;
                        while (true) {
                            if (i31 < l6fVar.R.getChildCount()) {
                                View childAt = l6fVar.R.getChildAt(i31);
                                if (!(childAt instanceof j6f) || (fybVar = (j6fVar = (j6f) childAt).Q) == null || fybVar.id != 1) {
                                    i31++;
                                }
                            } else {
                                j6fVar = null;
                                fybVar = null;
                            }
                        }
                        if (fybVar == null) {
                            while (true) {
                                if (i19 < arrayList6.size()) {
                                    if (arrayList6.get(i19) != null && ((g6f) arrayList6.get(i19)).c != null && ((g6f) arrayList6.get(i19)).c.id == 1) {
                                        fybVar = ((g6f) arrayList6.get(i19)).c;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                        }
                        if (fybVar != null) {
                            if (l6fVar.y <= 0) {
                                l6fVar.I = true;
                                l6fVar.H = (byte) 2;
                            }
                            l6fVar.getMessagesController().m4.B(1, j3, fybVar.hidden);
                            if (j6fVar != null) {
                                l6fVar.g1 = j6fVar;
                            }
                            int i32 = c6f.s3;
                            l6fVar.R.K1(!fybVar.hidden, j6fVar);
                            l6fVar.h1(true, true);
                            if (j6fVar != null) {
                                j6fVar.setTopicIcon(j6fVar.g5);
                            }
                        }
                        l6fVar.L0();
                        return;
                    case 14:
                        if (gd2.N(l6fVar.getMessagesController().O0(Long.valueOf(j3)))) {
                            zp0 zp0Var = new zp0(-j3);
                            osd osdVar = l6fVar.b0;
                            zp0Var.X = osdVar;
                            if (osdVar != null) {
                                zp0Var.getMessagesController().I0().G(zp0Var.V, zp0Var.X, new tp0(zp0Var, (byte) 0));
                            }
                            l6fVar.presentFragment(zp0Var);
                            return;
                        }
                        l6fVar.getNotificationCenter().k(217, Long.valueOf(-j3));
                        return;
                    case 15:
                        bg9.A0(-j3, l6fVar);
                        return;
                    default:
                        return;
                }
        }
    }
}
