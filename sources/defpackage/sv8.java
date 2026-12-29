package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class sv8 extends c6 {
    public final byte a;
    public final Object b;

    public sv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        e09 e09Var;
        a aVar;
        a aVar2;
        int intValue;
        String str;
        String str2;
        String str3;
        int i2;
        int i3;
        int i4;
        int i5;
        File file;
        String str4;
        String b;
        int i6;
        String M0;
        byte b2 = this.a;
        String str5 = "";
        c6 c6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                if (i == -1) {
                    ((PremiumPreviewFragment) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                if (i == -1) {
                    if (privacyControlActivity.H0(true)) {
                        privacyControlActivity.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    privacyControlActivity.R0();
                    return;
                } else {
                    return;
                }
            case 2:
                if (i == -1) {
                    ((PrivacySettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((xx8) obj).finishFragment();
                    return;
                }
                return;
            case 4:
                if (i == -1) {
                    ((cy8) obj).a(false, false);
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((flf) obj).a(false, false);
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    e09 e09Var2 = profileActivity.R;
                    if (e09Var2 != null) {
                        eqa eqaVar = e09Var2.O;
                        if (eqaVar != null && eqaVar.h()) {
                            eqaVar.j();
                        }
                        gqa gqaVar = e09Var2.P;
                        if (gqaVar != null && gqaVar.f) {
                            e09Var2.x1(true);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i != -1) {
                    aVar = ((e) profileActivity).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) profileActivity).actionBar;
                        c6Var = aVar2.getActionBarMenuOnItemClick();
                    }
                    if (c6Var != null) {
                        c6Var.b(i);
                        return;
                    }
                    return;
                } else {
                    e09 e09Var3 = profileActivity.R;
                    if (e09Var3 == null || !e09Var3.E(true)) {
                        if (!profileActivity.M0 && (e09Var = profileActivity.R) != null && e09Var.v0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.M0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.i1);
                            bundle.putLong("user_id", profileActivity.h1);
                            profileActivity.presentFragment(new ba9(bundle));
                            return;
                        } else {
                            profileActivity.finishFragment();
                            return;
                        }
                    }
                    return;
                }
            case 7:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                w79 w79Var = (w79) obj;
                boolean z2 = w79Var.M;
                zoa zoaVar = w79Var.N;
                if (i == -1) {
                    w79Var.finishFragment();
                    return;
                } else if (i == 1 && w79Var.getParentActivity() != null) {
                    ld6 a = r79.a();
                    a.o(w79Var.w);
                    String obj2 = w79Var.a[0].getText().toString();
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (w79Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.A(w79Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (w79Var.w != 1) {
                        str = "";
                    } else {
                        str = w79Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (w79Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = w79Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (w79Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = w79Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str5 = str3;
                    }
                    a.f = str5;
                    zoaVar.a = a.c();
                    SharedPreferences g1 = mk7.g1();
                    SharedPreferences.Editor edit = g1.edit();
                    if (z2) {
                        apa.a(zoaVar);
                        apa.x1 = zoaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = g1.getBoolean("proxy_enabled", false);
                        apa.A();
                    }
                    if (z2 || apa.x1 == zoaVar) {
                        zoaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, zoaVar.a);
                    }
                    edit.commit();
                    ex7.e().k(287, new Object[0]);
                    w79Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 9:
                fb9 fb9Var = (fb9) obj;
                ArrayList arrayList = fb9Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        fb9Var.finishFragment();
                        return;
                    } else {
                        fb9Var.m0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        ib9 c = jb9.f(fb9.h0(fb9Var)).c(intValue2);
                        if (c != null) {
                            fb9.p0(fb9Var.getParentActivity(), fb9.i0(fb9Var), null, c, fb9.j0(fb9Var), new fs0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fb9Var.getResourceProvider(), fb9Var.getParentActivity());
                    String G = fj6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = G;
                    zeVar.X = fj6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(fj6.M0(2131745852, null), new o79(this, (byte) 1));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    fb9Var.showDialog(zeVar);
                    return;
                } else {
                    return;
                }
            case 10:
                if (i == -1) {
                    ((re9) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((hn9) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((zn9) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                if (i == -1) {
                    ((jz9) obj).finishFragment();
                    return;
                }
                return;
            case 14:
                final d1a d1aVar = (d1a) obj;
                oe2 oe2Var = d1aVar.c;
                d1aVar.j();
                if (i == -1) {
                    d1aVar.onBackPressed();
                    return;
                } else if (i == 1) {
                    h1a.f(d1aVar.a);
                    return;
                } else if (i == 9) {
                    d1aVar.f();
                    return;
                } else if (i == 10) {
                    AlertDialog$Builder c2 = d1aVar.c();
                    ze zeVar2 = c2.a;
                    if (qe2.W(d1aVar.d)) {
                        i5 = 2131742863;
                    } else {
                        i5 = 2131742730;
                    }
                    zeVar2.V = fj6.M0(i5, null);
                    bxb bxbVar = d1aVar.d;
                    if (bxbVar != null) {
                        str5 = bxbVar.title;
                    }
                    final EditTextBoldCursor d = d1aVar.d(c2, str5);
                    d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
                    if (!TextUtils.isEmpty(oe2Var.b.title)) {
                        d.setText(oe2Var.b.title);
                        d.setSelection(d.length());
                    }
                    c2.j(fj6.M0(2131745475, null), new re() {
                        @Override
                        public final void u(ze zeVar3, int i7) {
                            byte b3 = r3;
                            EditTextBoldCursor editTextBoldCursor = d;
                            d1a d1aVar2 = d1aVar;
                            switch (b3) {
                                case 0:
                                    nm.x1(editTextBoldCursor);
                                    d1aVar2.c.C(2, editTextBoldCursor.getText().toString());
                                    d1aVar2.M.j(100, 0L, null);
                                    if (VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().playStartRecordSound();
                                        return;
                                    }
                                    return;
                                default:
                                    nm.x1(editTextBoldCursor);
                                    d1aVar2.c.z(editTextBoldCursor.getText().toString());
                                    return;
                            }
                        }
                    });
                    c2.g(fj6.M0(2131752532, null), new yi4(d, (byte) 4));
                    zeVar2.setOnShowListener(new aj4(d, (byte) 2));
                    d.setOnEditorActionListener(new u0a(zeVar2, (byte) 0));
                    d1a.o(zeVar2);
                    return;
                } else if (i == 11) {
                    AlertDialog$Builder c3 = d1aVar.c();
                    ze zeVar3 = c3.a;
                    if (oe2Var.w) {
                        boolean z3 = oe2Var.b.record_video_active;
                        zeVar3.V = fj6.M0(2131742731, null);
                        if (qe2.W(d1aVar.d)) {
                            i4 = 2131742864;
                        } else {
                            i4 = 2131742732;
                        }
                        zeVar3.X = fj6.M0(i4, null);
                        c3.j(fj6.M0(2131744261, null), new k61(d1aVar, z3, (byte) 13));
                        c3.g(fj6.M0(2131752532, null), null);
                        d1a.o(zeVar3);
                        return;
                    }
                    zeVar3.V = fj6.M0(2131742736, null);
                    zeVar3.X = fj6.M0(2131742738, null);
                    final EditTextBoldCursor d2 = d1aVar.d(c3, fj6.M0(2131742753, null));
                    c3.j(fj6.M0(2131744335, null), new re() {
                        @Override
                        public final void u(ze zeVar32, int i7) {
                            byte b3 = r3;
                            EditTextBoldCursor editTextBoldCursor = d2;
                            d1a d1aVar2 = d1aVar;
                            switch (b3) {
                                case 0:
                                    nm.x1(editTextBoldCursor);
                                    d1aVar2.c.C(2, editTextBoldCursor.getText().toString());
                                    d1aVar2.M.j(100, 0L, null);
                                    if (VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().playStartRecordSound();
                                        return;
                                    }
                                    return;
                                default:
                                    nm.x1(editTextBoldCursor);
                                    d1aVar2.c.z(editTextBoldCursor.getText().toString());
                                    return;
                            }
                        }
                    });
                    c3.g(fj6.M0(2131752532, null), new yi4(d2, (byte) 3));
                    zeVar3.setOnShowListener(new aj4(d2, (byte) 2));
                    d2.setOnEditorActionListener(new u0a(zeVar3, (byte) 0));
                    d1a.o(zeVar3);
                    return;
                } else if (i == 12) {
                    AlertDialog$Builder c4 = d1aVar.c();
                    ze zeVar4 = c4.a;
                    boolean W = qe2.W(d1aVar.d);
                    if (W) {
                        i2 = 2131742892;
                    } else {
                        i2 = 2131742791;
                    }
                    zeVar4.V = fj6.M0(i2, null);
                    if (W) {
                        i3 = 2131742893;
                    } else {
                        i3 = 2131742792;
                    }
                    zeVar4.X = fj6.M0(i3, null);
                    c4.j(fj6.M0(2131742793, null), new t0a(d1aVar));
                    c4.g(fj6.M0(2131752532, null), null);
                    d1a.o(zeVar4);
                    View d3 = zeVar4.d(-1);
                    if (d3 instanceof TextView) {
                        ((TextView) d3).setTextColor(yle.v0(null, yle.eh, false));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 15:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 16:
                if (i == -1) {
                    ((SecretMediaViewer) obj).c(true, false);
                    return;
                }
                return;
            case 17:
                if (i == -1) {
                    ((SessionsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 18:
                ula ulaVar = (ula) obj;
                if (i == -1) {
                    if (ulaVar.R) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", ulaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        ulaVar.presentFragment(new ba9(bundle2));
                        return;
                    }
                    ulaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    ulaVar.s0(new e(null));
                    return;
                } else {
                    return;
                }
            case 19:
                ((noa) obj).onBackPressed();
                return;
            case 20:
                if (i == -1) {
                    ((sbb) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i == -1) {
                    if (stickersActivity.onBackPressed(true)) {
                        stickersActivity.finishFragment();
                        return;
                    }
                    return;
                }
                stickersActivity.w0(i);
                return;
            case 22:
                if (i == -1) {
                    ((npb) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                ooe ooeVar = (ooe) obj;
                if (i == -1) {
                    if (ooeVar.Z0(true)) {
                        ooeVar.X0(false);
                        return;
                    }
                    return;
                } else if (i >= 1 && i <= 3) {
                    ooeVar.l1(i, true);
                    return;
                } else if (i == 4) {
                    if (ooeVar.x) {
                        yle.u1(false);
                    }
                    wle wleVar = ooeVar.w;
                    q4d q4dVar = ooeVar.b1;
                    if (q4dVar != null) {
                        str5 = q4dVar.slug;
                    }
                    wleVar.o = str5;
                    wleVar.p = ooeVar.q1;
                    wleVar.q = ooeVar.J1;
                    if (((int) wleVar.j) == 0) {
                        wleVar.j = 4294967296L;
                    }
                    if (((int) wleVar.k) == 0) {
                        wleVar.k = 4294967296L;
                    }
                    if (((int) wleVar.l) == 0) {
                        wleVar.l = 4294967296L;
                    }
                    if (((int) wleVar.m) == 0) {
                        wleVar.m = 4294967296L;
                    }
                    ooeVar.j1();
                    ex7.e().n(ooeVar, 265);
                    yle.y1(ooeVar.j0, true, false, false, true, false);
                    yle.o();
                    ex7.e().k(280, ooeVar.j0, Boolean.valueOf(ooeVar.k0), null, -1);
                    ooeVar.finishFragment();
                    return;
                } else if (i == 5) {
                    if (ooeVar.getParentActivity() != null) {
                        StringBuilder sb = new StringBuilder();
                        if (ooeVar.K1) {
                            sb.append("blur");
                        }
                        if (ooeVar.J1) {
                            if (sb.length() > 0) {
                                sb.append("+");
                            }
                            sb.append("motion");
                        }
                        Object obj3 = ooeVar.G1;
                        if (obj3 instanceof q4d) {
                            StringBuilder sb2 = new StringBuilder("https://");
                            i6 = ((e) ooeVar).currentAccount;
                            sb2.append(mk7.w1(i6).S2);
                            sb2.append("/bg/");
                            sb2.append(((q4d) obj3).slug);
                            b = sb2.toString();
                            if (sb.length() > 0) {
                                StringBuilder l = h50.l(b, "?mode=");
                                l.append(sb.toString());
                                b = l.toString();
                            }
                        } else if (obj3 instanceof mxf) {
                            q4d q4dVar2 = ooeVar.b1;
                            if (q4dVar2 != null) {
                                str4 = q4dVar2.slug;
                            } else {
                                str4 = "c";
                            }
                            mxf mxfVar = new mxf(str4, ooeVar.e1, ooeVar.g1, ooeVar.h1, ooeVar.i1, ooeVar.m1, ooeVar.q1, ooeVar.J1);
                            mxfVar.g = q4dVar2;
                            b = mxfVar.b();
                        } else {
                            boolean z4 = z21.a;
                            return;
                        }
                        ooeVar.showDialog(new doe(this, ooeVar.getParentActivity(), b, b));
                        return;
                    }
                    return;
                } else if (i == 6) {
                    if (apa.Q <= 3) {
                        apa.Q = 10;
                        SharedPreferences.Editor edit2 = mk7.g1().edit();
                        int i7 = apa.Q + 1;
                        apa.Q = i7;
                        edit2.putInt("dayNightWallpaperSwitchHint", i7);
                        edit2.apply();
                    }
                    boolean a2 = ooeVar.u1.a();
                    hoe hoeVar = ooeVar.u1;
                    if (hoeVar != null) {
                        if (!hoeVar.p()) {
                            ooeVar.u1();
                            return;
                        }
                        ooeVar.u1.t(true);
                        ic9 ic9Var = ooeVar.S1;
                        ic9Var.h = true;
                        if (a2) {
                            ic9Var.L(0);
                        } else {
                            ic9Var.L(36);
                        }
                        ooeVar.S1.start();
                        if (ooeVar.R1) {
                            hoe hoeVar2 = ooeVar.u1;
                            float f = 0.0f;
                            if (hoeVar2 != null && hoeVar2.a()) {
                                ooeVar.W1.setVisibility(0);
                                ooeVar.W1.a(ooeVar.s1);
                            } else {
                                ooeVar.W1.a(0.0f);
                            }
                            ValueAnimator valueAnimator = ooeVar.U1;
                            if (valueAnimator != null) {
                                valueAnimator.removeAllListeners();
                                ooeVar.U1.cancel();
                            }
                            float f2 = ooeVar.t1;
                            if (ooeVar.u1.a()) {
                                f = 1.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                            ooeVar.U1 = ofFloat;
                            ofFloat.addUpdateListener(new jib(this, (byte) 8));
                            ooeVar.U1.addListener(new eza(this, (byte) 15));
                            ooeVar.U1.setDuration(250L);
                            ooeVar.U1.setInterpolator(i63.f);
                            ooeVar.U1.start();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 7) {
                    Object obj4 = ooeVar.G1;
                    if ((obj4 instanceof nxf) && (file = ((nxf) obj4).e) != null) {
                        bw6 bw6Var = new bw6(0, file.getAbsolutePath(), 0, false, 0, 0);
                        bw6Var.b = false;
                        bw6Var.c = null;
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(bw6Var);
                        PhotoViewer.s0().U1(ooeVar.getParentActivity(), null, null);
                        PhotoViewer.s0().p1(arrayList2, 0, 3, false, new eoe(this, bw6Var), null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 24:
                yoe yoeVar = (yoe) obj;
                if (i == -1) {
                    yoeVar.finishFragment();
                    return;
                } else if (i == 1) {
                    yoeVar.m0();
                    return;
                } else {
                    return;
                }
            case 25:
                if (i == -1) {
                    ((cre) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == -1) {
                    ((eve) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((dye) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i == -1) {
                    if (twoStepVerificationActivity.b0 >= 0) {
                        twoStepVerificationActivity.K0();
                        return;
                    } else {
                        twoStepVerificationActivity.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    twoStepVerificationActivity.G0();
                    return;
                } else {
                    return;
                }
            default:
                i6f i6fVar = (i6f) obj;
                if (i == -1) {
                    if (i6fVar.M >= 0 && i6f.h0(i6fVar).getFragmentStack().size() == 1) {
                        i6fVar.P0();
                        return;
                    } else {
                        i6fVar.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    i6fVar.K0();
                    return;
                } else if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(i6fVar.getParentActivity());
                    j6d j6dVar = i6fVar.X;
                    if (j6dVar != null && j6dVar.has_password) {
                        M0 = fj6.M0(2131752529, null);
                    } else {
                        M0 = fj6.M0(2131752521, null);
                    }
                    String M02 = fj6.M0(2131752528, null);
                    String M03 = fj6.M0(2131754946, null);
                    ze zeVar5 = alertDialog$Builder2.a;
                    zeVar5.X = M0;
                    zeVar5.V = M02;
                    alertDialog$Builder2.j(M03, new tlb(this, (byte) 18));
                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                    i6fVar.showDialog(zeVar5);
                    TextView textView = (TextView) zeVar5.d(-1);
                    if (textView != null) {
                        ane.X(textView, yle.k7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
