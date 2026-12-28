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
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class uv8 extends c6 {
    public final byte a;
    public final Object b;

    public uv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        my8 my8Var;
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
            case 1:
                if (i == -1) {
                    ((PrivacySettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((gw8) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((lw8) obj).a(false, false);
                    return;
                }
                return;
            case 4:
                if (i == -1) {
                    ((hhf) obj).a(false, false);
                    return;
                }
                return;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    my8 my8Var2 = profileActivity.R;
                    if (my8Var2 != null) {
                        loa loaVar = my8Var2.O;
                        if (loaVar != null && loaVar.h()) {
                            loaVar.j();
                        }
                        noa noaVar = my8Var2.P;
                        if (noaVar != null && noaVar.f) {
                            my8Var2.x1(true);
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
                    my8 my8Var3 = profileActivity.R;
                    if (my8Var3 == null || !my8Var3.E(true)) {
                        if (!profileActivity.M0 && (my8Var = profileActivity.R) != null && my8Var.v0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.M0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.i1);
                            bundle.putLong("user_id", profileActivity.h1);
                            profileActivity.presentFragment(new i89(bundle));
                            return;
                        } else {
                            profileActivity.finishFragment();
                            return;
                        }
                    }
                    return;
                }
            case 6:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    return;
                }
                return;
            case 7:
                d69 d69Var = (d69) obj;
                boolean z2 = d69Var.M;
                ena enaVar = d69Var.N;
                if (i == -1) {
                    d69Var.finishFragment();
                    return;
                } else if (i == 1 && d69Var.getParentActivity() != null) {
                    hd6 a = y59.a();
                    a.o(d69Var.w);
                    String obj2 = d69Var.a[0].getText().toString();
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (d69Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.A(d69Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (d69Var.w != 1) {
                        str = "";
                    } else {
                        str = d69Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (d69Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = d69Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (d69Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = d69Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str5 = str3;
                    }
                    a.f = str5;
                    enaVar.a = a.c();
                    SharedPreferences g1 = gj7.g1();
                    SharedPreferences.Editor edit = g1.edit();
                    if (z2) {
                        fna.a(enaVar);
                        fna.x1 = enaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = g1.getBoolean("proxy_enabled", false);
                        fna.A();
                    }
                    if (z2 || fna.x1 == enaVar) {
                        enaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, enaVar.a);
                    }
                    edit.commit();
                    yv7.e().k(287, new Object[0]);
                    d69Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 8:
                m99 m99Var = (m99) obj;
                ArrayList arrayList = m99Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        m99Var.finishFragment();
                        return;
                    } else {
                        m99Var.m0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        p99 c = q99.f(m99.h0(m99Var)).c(intValue2);
                        if (c != null) {
                            m99.p0(m99Var.getParentActivity(), m99.i0(m99Var), null, c, m99.j0(m99Var), new fs0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m99Var.getResourceProvider(), m99Var.getParentActivity());
                    String G = ki6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = G;
                    zeVar.X = ki6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(ki6.M0(2131745885, null), new e58(this, (byte) 27));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    m99Var.showDialog(zeVar);
                    return;
                } else {
                    return;
                }
            case 9:
                if (i == -1) {
                    ((zc9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((ol9) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((gm9) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((px9) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                final kz9 kz9Var = (kz9) obj;
                ne2 ne2Var = kz9Var.c;
                kz9Var.j();
                if (i == -1) {
                    kz9Var.onBackPressed();
                    return;
                } else if (i == 1) {
                    oz9.f(kz9Var.a);
                    return;
                } else if (i == 9) {
                    kz9Var.f();
                    return;
                } else if (i == 10) {
                    AlertDialog$Builder c2 = kz9Var.c();
                    ze zeVar2 = c2.a;
                    if (pe2.W(kz9Var.d)) {
                        i5 = 2131742898;
                    } else {
                        i5 = 2131742765;
                    }
                    zeVar2.V = ki6.M0(i5, null);
                    tub tubVar = kz9Var.d;
                    if (tubVar != null) {
                        str5 = tubVar.title;
                    }
                    final EditTextBoldCursor d = kz9Var.d(c2, str5);
                    d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
                    if (!TextUtils.isEmpty(ne2Var.b.title)) {
                        d.setText(ne2Var.b.title);
                        d.setSelection(d.length());
                    }
                    c2.j(ki6.M0(2131745508, null), new re() {
                        @Override
                        public final void u(ze zeVar3, int i7) {
                            byte b3 = r3;
                            EditTextBoldCursor editTextBoldCursor = d;
                            kz9 kz9Var2 = kz9Var;
                            switch (b3) {
                                case 0:
                                    nm.x1(editTextBoldCursor);
                                    kz9Var2.c.C(2, editTextBoldCursor.getText().toString());
                                    kz9Var2.M.j(100, 0L, null);
                                    if (VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().playStartRecordSound();
                                        return;
                                    }
                                    return;
                                default:
                                    nm.x1(editTextBoldCursor);
                                    kz9Var2.c.z(editTextBoldCursor.getText().toString());
                                    return;
                            }
                        }
                    });
                    c2.g(ki6.M0(2131752532, null), new xi4(d, (byte) 4));
                    zeVar2.setOnShowListener(new zi4(d, (byte) 2));
                    d.setOnEditorActionListener(new bz9(zeVar2, (byte) 0));
                    kz9.o(zeVar2);
                    return;
                } else if (i == 11) {
                    AlertDialog$Builder c3 = kz9Var.c();
                    ze zeVar3 = c3.a;
                    if (ne2Var.w) {
                        boolean z3 = ne2Var.b.record_video_active;
                        zeVar3.V = ki6.M0(2131742766, null);
                        if (pe2.W(kz9Var.d)) {
                            i4 = 2131742899;
                        } else {
                            i4 = 2131742767;
                        }
                        zeVar3.X = ki6.M0(i4, null);
                        c3.j(ki6.M0(2131744294, null), new j61(kz9Var, z3, (byte) 13));
                        c3.g(ki6.M0(2131752532, null), null);
                        kz9.o(zeVar3);
                        return;
                    }
                    zeVar3.V = ki6.M0(2131742771, null);
                    zeVar3.X = ki6.M0(2131742773, null);
                    final EditTextBoldCursor d2 = kz9Var.d(c3, ki6.M0(2131742788, null));
                    c3.j(ki6.M0(2131744368, null), new re() {
                        @Override
                        public final void u(ze zeVar32, int i7) {
                            byte b3 = r3;
                            EditTextBoldCursor editTextBoldCursor = d2;
                            kz9 kz9Var2 = kz9Var;
                            switch (b3) {
                                case 0:
                                    nm.x1(editTextBoldCursor);
                                    kz9Var2.c.C(2, editTextBoldCursor.getText().toString());
                                    kz9Var2.M.j(100, 0L, null);
                                    if (VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().playStartRecordSound();
                                        return;
                                    }
                                    return;
                                default:
                                    nm.x1(editTextBoldCursor);
                                    kz9Var2.c.z(editTextBoldCursor.getText().toString());
                                    return;
                            }
                        }
                    });
                    c3.g(ki6.M0(2131752532, null), new xi4(d2, (byte) 3));
                    zeVar3.setOnShowListener(new zi4(d2, (byte) 2));
                    d2.setOnEditorActionListener(new bz9(zeVar3, (byte) 0));
                    kz9.o(zeVar3);
                    return;
                } else if (i == 12) {
                    AlertDialog$Builder c4 = kz9Var.c();
                    ze zeVar4 = c4.a;
                    boolean W = pe2.W(kz9Var.d);
                    if (W) {
                        i2 = 2131742927;
                    } else {
                        i2 = 2131742826;
                    }
                    zeVar4.V = ki6.M0(i2, null);
                    if (W) {
                        i3 = 2131742928;
                    } else {
                        i3 = 2131742827;
                    }
                    zeVar4.X = ki6.M0(i3, null);
                    c4.j(ki6.M0(2131742828, null), new az9(kz9Var));
                    c4.g(ki6.M0(2131752532, null), null);
                    kz9.o(zeVar4);
                    View d3 = zeVar4.d(-1);
                    if (d3 instanceof TextView) {
                        ((TextView) d3).setTextColor(aje.v0(null, aje.eh, false));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 14:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 15:
                if (i == -1) {
                    ((SecretMediaViewer) obj).c(true, false);
                    return;
                }
                return;
            case 16:
                if (i == -1) {
                    ((SessionsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 17:
                zja zjaVar = (zja) obj;
                if (i == -1) {
                    if (zjaVar.R) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", zjaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        zjaVar.presentFragment(new i89(bundle2));
                        return;
                    }
                    zjaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    zjaVar.s0(new e(null));
                    return;
                } else {
                    return;
                }
            case 18:
                ((rma) obj).onBackPressed();
                return;
            case 19:
                if (i == -1) {
                    ((z9b) obj).finishFragment();
                    return;
                }
                return;
            case 20:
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
            case 21:
                if (i == -1) {
                    ((fnb) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                ple pleVar = (ple) obj;
                if (i == -1) {
                    if (pleVar.Z0(true)) {
                        pleVar.X0(false);
                        return;
                    }
                    return;
                } else if (i >= 1 && i <= 3) {
                    pleVar.l1(i, true);
                    return;
                } else if (i == 4) {
                    if (pleVar.x) {
                        aje.u1(false);
                    }
                    yie yieVar = pleVar.w;
                    w1d w1dVar = pleVar.b1;
                    if (w1dVar != null) {
                        str5 = w1dVar.slug;
                    }
                    yieVar.o = str5;
                    yieVar.p = pleVar.q1;
                    yieVar.q = pleVar.J1;
                    if (((int) yieVar.j) == 0) {
                        yieVar.j = 4294967296L;
                    }
                    if (((int) yieVar.k) == 0) {
                        yieVar.k = 4294967296L;
                    }
                    if (((int) yieVar.l) == 0) {
                        yieVar.l = 4294967296L;
                    }
                    if (((int) yieVar.m) == 0) {
                        yieVar.m = 4294967296L;
                    }
                    pleVar.j1();
                    yv7.e().n(pleVar, 265);
                    aje.y1(pleVar.j0, true, false, false, true, false);
                    aje.o();
                    yv7.e().k(280, pleVar.j0, Boolean.valueOf(pleVar.k0), null, -1);
                    pleVar.finishFragment();
                    return;
                } else if (i == 5) {
                    if (pleVar.getParentActivity() != null) {
                        StringBuilder sb = new StringBuilder();
                        if (pleVar.K1) {
                            sb.append("blur");
                        }
                        if (pleVar.J1) {
                            if (sb.length() > 0) {
                                sb.append("+");
                            }
                            sb.append("motion");
                        }
                        Object obj3 = pleVar.G1;
                        if (obj3 instanceof w1d) {
                            StringBuilder sb2 = new StringBuilder("https://");
                            i6 = ((e) pleVar).currentAccount;
                            sb2.append(gj7.w1(i6).S2);
                            sb2.append("/bg/");
                            sb2.append(((w1d) obj3).slug);
                            b = sb2.toString();
                            if (sb.length() > 0) {
                                StringBuilder l = h50.l(b, "?mode=");
                                l.append(sb.toString());
                                b = l.toString();
                            }
                        } else if (obj3 instanceof qtf) {
                            w1d w1dVar2 = pleVar.b1;
                            if (w1dVar2 != null) {
                                str4 = w1dVar2.slug;
                            } else {
                                str4 = "c";
                            }
                            qtf qtfVar = new qtf(str4, pleVar.e1, pleVar.g1, pleVar.h1, pleVar.i1, pleVar.m1, pleVar.q1, pleVar.J1);
                            qtfVar.g = w1dVar2;
                            b = qtfVar.b();
                        } else {
                            boolean z4 = y21.a;
                            return;
                        }
                        pleVar.showDialog(new ele(this, pleVar.getParentActivity(), b, b));
                        return;
                    }
                    return;
                } else if (i == 6) {
                    if (fna.Q <= 3) {
                        fna.Q = 10;
                        SharedPreferences.Editor edit2 = gj7.g1().edit();
                        int i7 = fna.Q + 1;
                        fna.Q = i7;
                        edit2.putInt("dayNightWallpaperSwitchHint", i7);
                        edit2.apply();
                    }
                    boolean a2 = pleVar.u1.a();
                    ile ileVar = pleVar.u1;
                    if (ileVar != null) {
                        if (!ileVar.p()) {
                            pleVar.t1();
                            return;
                        }
                        pleVar.u1.t(true);
                        pa9 pa9Var = pleVar.S1;
                        pa9Var.h = true;
                        if (a2) {
                            pa9Var.L(0);
                        } else {
                            pa9Var.L(36);
                        }
                        pleVar.S1.start();
                        if (pleVar.R1) {
                            ile ileVar2 = pleVar.u1;
                            float f = 0.0f;
                            if (ileVar2 != null && ileVar2.a()) {
                                pleVar.W1.setVisibility(0);
                                pleVar.W1.a(pleVar.s1);
                            } else {
                                pleVar.W1.a(0.0f);
                            }
                            ValueAnimator valueAnimator = pleVar.U1;
                            if (valueAnimator != null) {
                                valueAnimator.removeAllListeners();
                                pleVar.U1.cancel();
                            }
                            float f2 = pleVar.t1;
                            if (pleVar.u1.a()) {
                                f = 1.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                            pleVar.U1 = ofFloat;
                            ofFloat.addUpdateListener(new ogb(this, (byte) 8));
                            pleVar.U1.addListener(new jxa(this, (byte) 15));
                            pleVar.U1.setDuration(250L);
                            pleVar.U1.setInterpolator(h63.f);
                            pleVar.U1.start();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 7) {
                    Object obj4 = pleVar.G1;
                    if ((obj4 instanceof rtf) && (file = ((rtf) obj4).e) != null) {
                        uu6 uu6Var = new uu6(0, file.getAbsolutePath(), 0, false, 0, 0);
                        uu6Var.b = false;
                        uu6Var.c = null;
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(uu6Var);
                        PhotoViewer.s0().U1(pleVar.getParentActivity(), null, null);
                        PhotoViewer.s0().p1(arrayList2, 0, 3, false, new fle(this, uu6Var), null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 23:
                zle zleVar = (zle) obj;
                if (i == -1) {
                    zleVar.finishFragment();
                    return;
                } else if (i == 1) {
                    zleVar.m0();
                    return;
                } else {
                    return;
                }
            case 24:
                if (i == -1) {
                    ((boe) obj).finishFragment();
                    return;
                }
                return;
            case 25:
                if (i == -1) {
                    ((dse) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == -1) {
                    ((ave) obj).finishFragment();
                    return;
                }
                return;
            case 27:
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
            case 28:
                q2f q2fVar = (q2f) obj;
                if (i == -1) {
                    if (q2fVar.M >= 0 && q2f.h0(q2fVar).getFragmentStack().size() == 1) {
                        q2fVar.P0();
                        return;
                    } else {
                        q2fVar.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    q2fVar.K0();
                    return;
                } else if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                    p3d p3dVar = q2fVar.X;
                    if (p3dVar != null && p3dVar.has_password) {
                        M0 = ki6.M0(2131752529, null);
                    } else {
                        M0 = ki6.M0(2131752521, null);
                    }
                    String M02 = ki6.M0(2131752528, null);
                    String M03 = ki6.M0(2131754946, null);
                    ze zeVar5 = alertDialog$Builder2.a;
                    zeVar5.X = M0;
                    zeVar5.V = M02;
                    alertDialog$Builder2.j(M03, new uce(this, (byte) 13));
                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                    q2fVar.showDialog(zeVar5);
                    TextView textView = (TextView) zeVar5.d(-1);
                    if (textView != null) {
                        cke.X(textView, aje.k7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    ((q4f) obj).finishFragment();
                    return;
                }
                return;
        }
    }
}
