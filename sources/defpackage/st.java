package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Wallet.c;
public final class st extends qb9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public st(u7a u7aVar) {
        this.c = (byte) 28;
        this.e = u7aVar;
        this.d = new ArrayList();
    }

    private final void G(defpackage.rc9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st.G(rc9, int):void");
    }

    private final void H(rc9 rc9Var, int i) {
        int i2;
        Activity activity = (Activity) this.d;
        my0 my0Var = (my0) rc9Var.a;
        jj4 jj4Var = (jj4) this.e;
        ArrayList arrayList = jj4Var.u1;
        ArrayList arrayList2 = jj4Var.t1;
        if (i < arrayList2.size()) {
            bwe.s(my0Var.getImageView(), ave.D5, null, PorterDuff.Mode.MULTIPLY);
            mf7 mf7Var = (mf7) arrayList2.get(i);
            bwe.X(my0Var.getTextView(), ave.d5, null);
            int i3 = mf7Var.g;
            int i4 = gg7.B5;
            int i5 = i3 & i4;
            boolean z = true;
            if (i5 == 3) {
                i2 = 2131232281;
            } else if ((i3 & 64) != 0 && i5 == i4) {
                i2 = 2131232231;
            } else if (i5 == 8) {
                i2 = 2131232103;
            } else if (i5 == 4) {
                i2 = 2131232190;
            } else if (i5 == 1) {
                i2 = 2131232115;
            } else if (i5 == 16) {
                i2 = 2131232088;
            } else {
                i2 = 2131232171;
            }
            my0Var.a(z77.Q5(wx3.m(mf7Var.b, my0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), mf7Var.c, my0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new wp4(jj4Var.getContext(), i2, mf7Var.m), false);
            my0Var.getTextView().setEmojiColor(ave.u0(ave.xi, jj4Var.K0));
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                if (!mf7Var.a(l5.a(jj4Var.a), ((Long) arrayList.get(i6)).longValue())) {
                    z = false;
                }
            }
            my0Var.setChecked(z);
            return;
        }
        my0Var.getImageView().setColorFilter((ColorFilter) null);
        Drawable drawable = activity.getResources().getDrawable(2131232590);
        Drawable drawable2 = activity.getResources().getDrawable(2131232591);
        ImageView imageView = my0Var.getImageView();
        int i7 = ave.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.x(imageView, drawable, i7, null, mode);
        bwe.x(my0Var.getImageView(), drawable2, ave.e7, null, mode);
        in2 in2Var = new in2(drawable, drawable2);
        bwe.X(my0Var.getTextView(), ave.k6, null);
        my0Var.a(rf6.M0(2131751639, null), 0, in2Var, false);
    }

    private final void I(rc9 rc9Var, int i) {
        String str;
        ug5 ug5Var = (ug5) this.e;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    qre qreVar = (qre) view;
                    kxb kxbVar = ug5Var.f;
                    if (kxbVar != null) {
                        str = kxbVar.link;
                    } else {
                        str = "error";
                    }
                    qreVar.a.setText(str);
                    qreVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            hse hseVar = (hse) view;
            if (i == ug5Var.w) {
                hseVar.setText("");
                return;
            } else if (i == ug5Var.h) {
                iqb O0 = ug5Var.getMessagesController().O0(Long.valueOf(ug5Var.d));
                if (gd2.T(O0) && !O0.megagroup) {
                    hseVar.setText(rf6.M0(2131752317, null));
                    return;
                } else {
                    hseVar.setText(rf6.M0(2131748547, null));
                    return;
                }
            } else {
                return;
            }
        }
        pte pteVar = (pte) view;
        if (i == ug5Var.n) {
            pteVar.b(rf6.M0(2131751685, null), true);
        } else if (i == ug5Var.s) {
            pteVar.b(rf6.M0(2131744981, null), false);
        } else if (i == ug5Var.r) {
            pteVar.b(rf6.M0(2131745551, null), true);
        }
    }

    private final void J(rc9 rc9Var, int i) {
        boolean z;
        long j;
        int i2;
        int i3;
        ch5 ch5Var = (ch5) this.e;
        boolean z2 = ch5Var.R;
        int i4 = rc9Var.f;
        View view = rc9Var.a;
        boolean z3 = true;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 4) {
                    if (i4 == 5) {
                        ah5 ah5Var = (ah5) view;
                        if (ch5Var.N <= 0) {
                            z3 = false;
                        }
                        dpd dpdVar = ch5Var.r;
                        ah5Var.b = z3;
                        xv3 xv3Var = ah5Var.a;
                        ez4 ez4Var = ah5Var.f;
                        xv3Var.removeTextChangedListener(ez4Var);
                        if (dpdVar == null) {
                            xv3Var.setText("");
                        } else {
                            String str = dpdVar.set.short_name;
                            xv3Var.setText(str);
                            xv3Var.setSelection(str.length());
                        }
                        xv3Var.addTextChangedListener(ez4Var);
                        return;
                    }
                    return;
                } else if (i == ch5Var.L) {
                    ((xi5) view).setText(rf6.M0(2131754427, null));
                    return;
                } else {
                    xi5 xi5Var = (xi5) view;
                    if (z2) {
                        i3 = 2131752053;
                    } else {
                        i3 = 2131752038;
                    }
                    xi5Var.setText(rf6.M0(i3, null));
                    return;
                }
            } else if (i == ch5Var.y) {
                if (z2) {
                    i2 = 2131752052;
                } else {
                    i2 = 2131752037;
                }
                String M0 = rf6.M0(i2, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new lj(this, (byte) 3), indexOf, indexOf + 9, 18);
                        ((hse) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        ((hse) view).setText(M0);
                        return;
                    }
                }
                ((hse) view).setText(M0);
                return;
            } else if (i == ch5Var.O) {
                ((hse) view).setText(rf6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        j6b j6bVar = (j6b) view;
        if (i == ch5Var.N) {
            j6bVar.b(false, false);
            j6bVar.d(ch5Var.r, false, false);
            j6bVar.setDeleteAction(new c15(this, (byte) 12));
            return;
        }
        ArrayList u0 = cw6.e0(ch5.i0(ch5Var)).u0(ch5Var.l0());
        int i5 = i - ch5Var.I;
        dpd dpdVar2 = (dpd) u0.get(i5);
        dpd dpdVar3 = (dpd) u0.get(i5);
        if (i5 != u0.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        j6bVar.d(dpdVar3, z, false);
        j6bVar.setDeleteAction(null);
        dpd dpdVar4 = ch5Var.r;
        if (dpdVar4 != null) {
            j = dpdVar4.set.id;
        } else if (ch5Var.k0(ch5Var.w) != null) {
            j = ch5Var.k0(ch5Var.w).id;
        } else {
            j = 0;
        }
        if (dpdVar2.set.id != j) {
            z3 = false;
        }
        j6bVar.b(z3, false);
    }

    private final void K(rc9 rc9Var, int i) {
        TLObject O0;
        String str;
        oz5 oz5Var = (oz5) this.e;
        long G1 = z77.G1((bnc) oz5Var.r1.get(i));
        int i2 = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
        int i3 = oz5Var.a;
        if (i2 > 0) {
            O0 = gg7.w1(i3).b2(Long.valueOf(G1));
            str = rf6.M0(2131742757, null);
        } else {
            O0 = gg7.w1(i3).O0(Long.valueOf(-G1));
            str = null;
        }
        int i4 = oz5Var.u1;
        View view = rc9Var.a;
        boolean z = false;
        if (i4 == 0) {
            eia eiaVar = (eia) view;
            if (G1 == z77.G1(oz5Var.v1)) {
                z = true;
            }
            eiaVar.c(G1, z, null);
            return;
        }
        tg5 tg5Var = (tg5) view;
        if (i != b() - 1) {
            z = true;
        }
        tg5Var.e(O0, null, str, z);
    }

    private final void L(rc9 rc9Var, int i) {
        wl6 wl6Var = (wl6) this.e;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        hse hseVar = (hse) view;
                        if (i == wl6Var.s) {
                            hseVar.setText(rf6.M0(2131748348, null));
                            return;
                        }
                        return;
                    }
                    return;
                }
                pte pteVar = (pte) view;
                if (i == wl6Var.r) {
                    bwe.X(pteVar.getTextView(), ave.j7, null);
                    pteVar.b(rf6.M0(2131748347, null), false);
                    return;
                }
                return;
            }
            cse cseVar = (cse) view;
            if (i == wl6Var.c) {
                cseVar.b(2131232114, rf6.M0(2131754461, null), rf6.M0(2131754460, null), true);
                return;
            } else if (i == wl6Var.d) {
                cseVar.b(2131232291, rf6.M0(2131745044, null), rf6.M0(2131745043, null), true);
                return;
            } else if (i == wl6Var.e) {
                cseVar.b(2131232110, rf6.M0(2131752021, null), rf6.M0(2131752017, null), true);
                return;
            } else if (i == wl6Var.f) {
                cseVar.b(2131232274, rf6.M0(2131752480, null), rf6.M0(2131752479, null), true);
                return;
            } else if (i == wl6Var.h) {
                cseVar.b(2131232197, rf6.M0(2131751706, null), rf6.M0(2131751705, null), false);
                return;
            } else {
                return;
            }
        }
        xi5 xi5Var = (xi5) view;
        if (i == 0) {
            xi5Var.setText(rf6.M0(2131754223, null));
        }
    }

    private final void M(defpackage.rc9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st.M(rc9, int):void");
    }

    private final void N(defpackage.rc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st.N(rc9, int):void");
    }

    private final void O(defpackage.rc9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st.O(rc9, int):void");
    }

    private final void P(rc9 rc9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            t48 t48Var = (t48) view;
                            t48Var.a.f(2131624337, 100, 100, null);
                            t48Var.a.d();
                            return;
                        }
                        return;
                    }
                    xi5 xi5Var = (xi5) view;
                    xi5Var.setHeight(46);
                    if (i == passcodeActivity.Q) {
                        xi5Var.setText(rf6.M0(2131745372, null));
                        return;
                    } else if (i == passcodeActivity.M) {
                        xi5Var.setText(rf6.M0(2131742484, null));
                        return;
                    } else {
                        return;
                    }
                }
                hse hseVar = (hse) view;
                if (i == passcodeActivity.K) {
                    hseVar.setText(rf6.M0(2131747187, null));
                    hseVar.setBackground(null);
                    hseVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.L) {
                    hseVar.setText(rf6.M0(2131753751, null));
                    aa6 textView = hseVar.getTextView();
                    if (rf6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    hseVar.setText(rf6.M0(2131742483, null));
                    aa6 textView2 = hseVar.getTextView();
                    if (rf6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.S) {
                    hseVar.setText(rf6.M0(2131745371, null));
                    aa6 textView3 = hseVar.getTextView();
                    if (rf6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            pte pteVar = (pte) view;
            if (i == PasscodeActivity.f0(passcodeActivity)) {
                pteVar.b(rf6.M0(2131752487, null), true);
                if (oia.q.isEmpty()) {
                    int i4 = ave.y6;
                    pteVar.setTag(Integer.valueOf(i4));
                    bwe.X(pteVar.getTextView(), i4, null);
                    return;
                }
                int i5 = ave.A6;
                pteVar.setTag(Integer.valueOf(i5));
                bwe.X(pteVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.e0(passcodeActivity)) {
                int i6 = oia.w;
                if (i6 == 0) {
                    a0 = rf6.a0("AutoLockDisabled", null, 2131753753, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = rf6.a0("AutoLockInTime", null, 2131753752, rf6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = rf6.a0("AutoLockInTime", null, 2131753752, rf6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = rf6.a0("AutoLockInTime", null, 2131753752, rf6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                pteVar.c(rf6.M0(2131753754, null), a0, false, true);
                int i7 = ave.A6;
                pteVar.setTag(Integer.valueOf(i7));
                bwe.X(pteVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.i0(passcodeActivity)) {
                pteVar.b(rf6.M0(2131751356, null), false);
                int i8 = ave.k7;
                pteVar.setTag(Integer.valueOf(i8));
                bwe.X(pteVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        vre vreVar = (vre) view;
        if (i == PasscodeActivity.j0(passcodeActivity)) {
            vreVar.f(rf6.M0(2131743286, null), oia.B, false);
        } else if (i == passcodeActivity.R) {
            vreVar.f(rf6.M0(2131745370, null), oia.y, false);
        } else if (i == passcodeActivity.O) {
            String M0 = rf6.M0(2131742572, null);
            if (!c.F(PasscodeActivity.q0(passcodeActivity)).e() || !c.F(PasscodeActivity.r0(passcodeActivity)).X()) {
                z = false;
            }
            vreVar.f(M0, z, false);
        } else if (i == passcodeActivity.N) {
            vreVar.f(rf6.M0(2131742571, null), c.F(PasscodeActivity.s0(passcodeActivity)).Y(), false);
        }
    }

    private final void Q(rc9 rc9Var, int i) {
        ge8 ge8Var = (ge8) this.e;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                qd8 qd8Var = (qd8) view;
                qd8Var.setTag(Integer.valueOf(i));
                if (i == ge8Var.H) {
                    qd8Var.a(ge8Var.R, rf6.M0(2131743525, null));
                    return;
                } else if (i == ge8Var.I) {
                    qd8Var.a(ge8Var.S, rf6.M0(2131743526, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        rd8 rd8Var = (rd8) view;
        rd8Var.setTag(Integer.valueOf(i));
        if (i == ge8Var.b) {
            rd8Var.a(rf6.M0(2131751049, null), 0, ge8Var.K);
        } else if (i == ge8Var.r) {
            rd8Var.a(rf6.M0(2131748944, null), -100, ge8Var.T);
        } else if (i == ge8Var.d) {
            rd8Var.a(rf6.M0(2131751692, null), -100, ge8Var.M);
        } else if (i == ge8Var.c) {
            rd8Var.a(rf6.M0(2131750780, null), -100, ge8Var.L);
        } else if (i == ge8Var.f) {
            rd8Var.a(rf6.M0(2131742258, null), -100, ge8Var.N);
        } else if (i == ge8Var.e) {
            rd8Var.a(rf6.M0(2131745476, null), -100, ge8Var.O);
        } else if (i == ge8Var.w) {
            rd8Var.a(rf6.M0(2131742933, null), 0, ge8Var.V);
        } else if (i == ge8Var.s) {
            rd8Var.a(rf6.M0(2131744988, null), -100, ge8Var.U);
        } else if (i == ge8Var.x) {
            rd8Var.a(rf6.M0(2131749183, null), 0, ge8Var.W);
        } else if (i == ge8Var.y) {
            rd8Var.a(rf6.M0(2131744890, null), 0, ge8Var.b0);
        } else if (i == ge8Var.h) {
            rd8Var.a(rf6.M0(2131750769, null), 0, ge8Var.P);
        } else if (i == ge8Var.n) {
            rd8Var.a(rf6.M0(2131744785, null), 0, ge8Var.Q);
        }
    }

    private final void R(rc9 rc9Var, int i) {
        boolean R0;
        boolean z;
        pe8 pe8Var = (pe8) this.e;
        ur6 ur6Var = pe8Var.N;
        ArrayList arrayList = pe8Var.n;
        ArrayList arrayList2 = pe8Var.c;
        HashMap hashMap = pe8Var.b;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        rre rreVar = (rre) view;
                        if (i < arrayList.size()) {
                            rreVar.o(2131232342, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            rreVar.o(2131232109, rf6.M0(2131751990, null), false);
                            return;
                        }
                    }
                    return;
                }
                ds6 ds6Var = (ds6) ur6Var.e.get(i);
                qia qiaVar = (qia) view;
                qiaVar.setPhotoEntry(ds6Var);
                qiaVar.b(hashMap.containsKey(Integer.valueOf(ds6Var.C)), false);
                qiaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = pe8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        id8 id8Var = (id8) view;
        id8Var.setItemSize(pe8Var.V);
        id8Var.setUnderColor(ave.v0(null, pe8Var.y0, false));
        wf0 imageView = id8Var.getImageView();
        id8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (ur6Var != null) {
            ds6 ds6Var2 = (ds6) ur6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            id8Var.h(ds6Var2, z, true, false, false);
            int i5 = ds6Var2.C;
            if (pe8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            id8Var.e(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            R0 = PhotoViewer.R0(ds6Var2.I);
        } else {
            hs6 hs6Var = (hs6) pe8Var.f.get(i);
            id8Var.i(hs6Var);
            id8Var.getVideoInfoContainer().setVisibility(4);
            if (pe8Var.e) {
                i3 = arrayList2.indexOf(hs6Var.B);
            }
            id8Var.e(i3, hashMap.containsKey(hs6Var.B), false);
            R0 = PhotoViewer.R0(hs6Var.g());
        }
        imageView.getImageReceiver().t0(!R0, true);
        id8Var.getCheckBox().setVisibility((pe8Var.X != 0 || R0) ? 8 : 8);
    }

    private final void S(rc9 rc9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        ue8 ue8Var = (ue8) rc9Var.a;
        int M = pm.M(85.0f);
        if (i != 0) {
            i2 = pm.M(6.0f);
        } else {
            i2 = 0;
        }
        ue8Var.f = M;
        xg2 xg2Var = ue8Var.c;
        wf0 wf0Var = ue8Var.a;
        te8 te8Var = ue8Var.e;
        ue8Var.h = i2;
        ((FrameLayout.LayoutParams) ue8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) wf0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) te8Var.getLayoutParams()).rightMargin = i2;
        wf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof ds6) {
            ds6 ds6Var = (ds6) obj;
            int i3 = ds6Var.C;
            ue8Var.setTag(ds6Var);
            te8Var.setVisibility(4);
            String str = ds6Var.c;
            if (str != null) {
                wf0Var.p(str, null, context.getResources().getDrawable(2131232481));
            } else if (ds6Var.I != null) {
                wf0Var.s(ds6Var.J, ds6Var.K, true);
                if (ds6Var.b && !ds6Var.d()) {
                    te8Var.setVisibility(0);
                    ue8Var.d.setText(pm.h0(ds6Var.E, false, false));
                    wf0Var.p("vthumb://" + i3 + ":" + ds6Var.I, null, context.getResources().getDrawable(2131232481));
                } else {
                    StringBuilder n = loa.n(i3, "thumb://", ":");
                    n.append(ds6Var.I);
                    wf0Var.p(n.toString(), null, context.getResources().getDrawable(2131232481));
                }
            } else {
                wf0Var.setImageResource(2131232481);
            }
            xg2Var.a.f(-1, true, false);
            xg2Var.setVisibility(0);
        } else if (obj instanceof hs6) {
            hs6 hs6Var = (hs6) obj;
            ue8Var.setTag(hs6Var);
            ue8Var.setImage(hs6Var);
            te8Var.setVisibility(4);
            xg2Var.a.f(-1, true, false);
            xg2Var.setVisibility(0);
        }
    }

    private final void T(rc9 rc9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        Context context = (Context) this.d;
        fn8 fn8Var = (fn8) this.e;
        byte b = fn8Var.R;
        boolean z = fn8Var.h0;
        int i6 = rc9Var.f;
        View view = rc9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                if (i6 != 2) {
                    if (i6 == 3) {
                        rre rreVar = (rre) view;
                        rreVar.g(-1, ave.k6);
                        Drawable drawable = context.getResources().getDrawable(2131232590);
                        Drawable drawable2 = context.getResources().getDrawable(2131232591);
                        int i7 = ave.H6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        bwe.x(rreVar, drawable, i7, null, mode);
                        bwe.x(rreVar, drawable2, ave.e7, null, mode);
                        in2 in2Var = new in2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743479;
                        } else {
                            i5 = 2131754464;
                        }
                        rreVar.p(rf6.M0(i5, null), in2Var, false);
                        return;
                    }
                    return;
                }
                hse hseVar = (hse) view;
                hseVar.setFixedSize(0);
                bwe.Z(hseVar, context, 2131231239, ave.V6);
                if (i == fn8Var.o0) {
                    hseVar.setText(rf6.M0(2131754465, null));
                    return;
                } else if (i == fn8Var.A0) {
                    hseVar.setFixedSize(12);
                    hseVar.setText(null);
                    return;
                } else {
                    int i8 = fn8Var.n - fn8Var.H;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743519;
                        } else {
                            i4 = 2131754462;
                        }
                        hseVar.setText(rf6.M0(i4, null));
                        return;
                    } else if (z) {
                        hseVar.setText(rf6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        hseVar.setText(rf6.a0("AddAnOptionInfo", null, 2131754463, rf6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            vre vreVar = (vre) view;
            vreVar.setEnabled(!fn8Var.M);
            Switch checkBox = vreVar.getCheckBox();
            if (!fn8Var.M) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == fn8Var.y0) {
                vreVar.f(rf6.M0(2131743504, null), fn8Var.L, true);
                vreVar.e(null, true);
                return;
            } else if (i == fn8Var.z0) {
                vreVar.f(rf6.M0(2131743503, null), fn8Var.N, false);
                vreVar.e(null, true);
                return;
            } else if (i == fn8Var.v0) {
                String M0 = rf6.M0(2131746709, null);
                boolean z4 = fn8Var.K;
                if (fn8Var.w0 != -1 || fn8Var.x0 != -1) {
                    z3 = true;
                }
                vreVar.f(M0, z4, z3);
                vreVar.e(null, true);
                return;
            } else if (i == fn8Var.w0) {
                String M02 = rf6.M0(2131746697, null);
                boolean z5 = fn8Var.O;
                if (fn8Var.x0 != -1) {
                    z3 = true;
                }
                vreVar.f(M02, z5, z3);
                vreVar.e(null, true);
                return;
            } else if (i == fn8Var.x0) {
                vreVar.f(rf6.M0(2131746695, null), fn8Var.P, false);
                if (b != 0) {
                    z2 = false;
                }
                vreVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        xi5 xi5Var = (xi5) view;
        if (i == fn8Var.l0) {
            if (z) {
                if (fn8Var.D0 != null) {
                    i3 = 2131743485;
                } else {
                    i3 = 2131743465;
                }
            } else {
                i3 = 2131746696;
            }
            xi5Var.setText(rf6.M0(i3, null));
        } else if (i == fn8Var.q0) {
            if (b == 1) {
                xi5Var.setText(rf6.M0(2131745978, null));
                return;
            }
            if (z) {
                i2 = 2131743483;
            } else {
                i2 = 2131754199;
            }
            xi5Var.setText(rf6.M0(i2, null));
        } else if (i == fn8Var.u0) {
            xi5Var.setText(rf6.M0(2131745018, null));
        }
    }

    private final void U(rc9 rc9Var, int i) {
        boolean z;
        lr8 lr8Var = (lr8) rc9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = ((zq8) this.e).n;
        br8 br8Var = (br8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        lr8Var.a(br8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        lr8Var.c(z2, false);
    }

    private final void V(rc9 rc9Var, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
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
        String M0;
        boolean z2;
        CharSequence H0;
        int i18;
        boolean z3;
        CharSequence I0;
        boolean z4;
        int i19;
        boolean z5;
        boolean z6;
        String I02;
        String I03;
        String I04;
        String I05;
        float f;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z7;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        String str;
        String M02;
        String str2;
        String str3;
        int i30;
        String str4;
        boolean z8;
        String str5;
        String str6;
        String M03;
        String str7;
        int i31 = rc9Var.f;
        byte b = 16;
        String str8 = null;
        boolean z9 = false;
        boolean z10 = true;
        if (i31 != 0) {
            if (i31 != 1) {
                if (i31 != 2) {
                    if (i31 != 3) {
                        if (i31 == 5) {
                            View view = rc9Var.a;
                            rre rreVar = (rre) view;
                            if (view.getTag() != null && ((Integer) rc9Var.a.getTag()).intValue() == i) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            rc9Var.a.setTag(Integer.valueOf(i));
                            rreVar.setPrioritizeTitleOverValue(false);
                            i24 = ((PrivacySettingsActivity) this.e).autoDeleteMesages;
                            PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.e;
                            if (i == i24) {
                                int i32 = privacySettingsActivity.getUserConfig().t0;
                                if (i32 == -1) {
                                    str7 = null;
                                    z9 = true;
                                } else {
                                    if (i32 > 0) {
                                        M03 = rf6.c0(i32 * 60);
                                    } else {
                                        M03 = rf6.M0(2131746971, "PasswordOff");
                                    }
                                    str7 = M03;
                                }
                                rreVar.u(rf6.M0(2131753804, "AutoDeleteMessages"), str7, true, 2131232032, true);
                            } else {
                                String str9 = "";
                                if (i != privacySettingsActivity.s) {
                                    i25 = privacySettingsActivity.emailLoginRow;
                                    PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.e;
                                    if (i != i25) {
                                        i26 = privacySettingsActivity2.passwordRow;
                                        PrivacySettingsActivity privacySettingsActivity3 = (PrivacySettingsActivity) this.e;
                                        if (i != i26) {
                                            i27 = privacySettingsActivity3.passkeysRow;
                                            PrivacySettingsActivity privacySettingsActivity4 = (PrivacySettingsActivity) this.e;
                                            if (i != i27) {
                                                i28 = privacySettingsActivity4.passcodeRow;
                                                if (i != i28) {
                                                    i29 = ((PrivacySettingsActivity) this.e).blockedRow;
                                                    if (i == i29) {
                                                        int i33 = ((PrivacySettingsActivity) this.e).getMessagesController().D0;
                                                        if (i33 == 0) {
                                                            str = rf6.M0(2131753636, "BlockedEmpty");
                                                        } else if (i33 > 0) {
                                                            str = String.format(rf6.D0().y, "%d", Integer.valueOf(i33));
                                                        } else {
                                                            z9 = true;
                                                            str = str9;
                                                        }
                                                        rreVar.u(rf6.M0(2131753635, "BlockedUsers"), str, true, 2131232034, true);
                                                    }
                                                } else {
                                                    if (oia.q.length() != 0) {
                                                        M02 = rf6.M0(2131746970, null);
                                                    } else {
                                                        M02 = rf6.M0(2131746971, null);
                                                    }
                                                    rreVar.u(rf6.M0(2131747189, null), M02, true, 2131232050, true);
                                                }
                                            } else {
                                                ArrayList arrayList = privacySettingsActivity4.e;
                                                if (arrayList == null) {
                                                    z9 = true;
                                                    str2 = str9;
                                                } else if (arrayList.size() == 1 && rreVar.c.getPaint().measureText(((tmc) ((PrivacySettingsActivity) this.e).e.get(0)).name) < pm.q.x / 3.0f) {
                                                    str2 = ((tmc) ((PrivacySettingsActivity) this.e).e.get(0)).name;
                                                } else if (((PrivacySettingsActivity) this.e).e.size() > 0) {
                                                    str2 = ((PrivacySettingsActivity) this.e).e.size() + "";
                                                } else {
                                                    str2 = rf6.M0(2131746971, null);
                                                }
                                                rreVar.u(rf6.M0(2131747183, null), str2, true, 2131232047, true);
                                            }
                                        } else {
                                            led ledVar = privacySettingsActivity3.d;
                                            int i34 = 2131231774;
                                            if (ledVar == null) {
                                                i30 = 2131231774;
                                                z9 = true;
                                                str4 = str9;
                                            } else {
                                                if (ledVar.has_password) {
                                                    i34 = 2131231775;
                                                    str3 = rf6.M0(2131746970, null);
                                                } else {
                                                    str3 = rf6.M0(2131746971, null);
                                                }
                                                i30 = i34;
                                                str4 = str3;
                                            }
                                            rreVar.u(rf6.M0(2131743351, null), str4, true, i30, true);
                                        }
                                    } else {
                                        led ledVar2 = privacySettingsActivity2.d;
                                        if (ledVar2 == null) {
                                            z8 = true;
                                            str5 = str9;
                                        } else {
                                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ledVar2.login_email_pattern);
                                            int indexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.indexOf(42);
                                            int lastIndexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.lastIndexOf(42);
                                            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                                ?? obj = new Object();
                                                obj.a |= 256;
                                                obj.b = indexOf;
                                                int i35 = lastIndexOf + 1;
                                                obj.c = i35;
                                                valueOf.setSpan(new rte(obj, 0), indexOf, i35, 0);
                                            }
                                            z8 = false;
                                            str5 = valueOf;
                                        }
                                        rreVar.setPrioritizeTitleOverValue(true);
                                        String M04 = rf6.M0(2131751125, null);
                                        rreVar.y = rreVar.getDefaultImageLeft();
                                        rreVar.s = rreVar.c(false);
                                        kpa kpaVar = rreVar.a;
                                        kpaVar.l(M04, false);
                                        kpaVar.i(null);
                                        kpa kpaVar2 = rreVar.d;
                                        kpaVar2.setVisibility(0);
                                        kpaVar2.l(str5, false);
                                        rreVar.c.setVisibility(8);
                                        rreVar.h.setVisibility(8);
                                        d79 d79Var = rreVar.e;
                                        d79Var.setVisibility(0);
                                        d79Var.setTranslationX(0.0f);
                                        d79Var.setTranslationY(0.0f);
                                        d79Var.setPadding(0, pm.M(7.0f), 0, 0);
                                        d79Var.setImageResource(2131232040);
                                        rreVar.r = true;
                                        rreVar.setWillNotDraw(false);
                                        Switch r1 = rreVar.f;
                                        if (r1 != null) {
                                            r1.setVisibility(8);
                                        }
                                        cn cnVar = rreVar.P;
                                        if (cnVar != null) {
                                            cnVar.g(null, false);
                                        }
                                        z9 = z8;
                                    }
                                } else {
                                    if (privacySettingsActivity.e0.p0() == 0) {
                                        if (((PrivacySettingsActivity) this.e).getMessagesController().a == 0) {
                                            z9 = true;
                                            str6 = str9;
                                        } else {
                                            str6 = String.format(rf6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).getMessagesController().a));
                                        }
                                    } else {
                                        str6 = String.format(rf6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).e0.p0()));
                                    }
                                    ((PrivacySettingsActivity) this.e).getMessagesController().a = ((PrivacySettingsActivity) this.e).e0.p0();
                                    rreVar.u(rf6.M0(2131745074, null), str6, true, 2131232038, false);
                                }
                            }
                            rreVar.h(16, z9, z7);
                            return;
                        }
                        return;
                    }
                    vre vreVar = (vre) rc9Var.a;
                    i20 = ((PrivacySettingsActivity) this.e).secretWebpageRow;
                    if (i != i20) {
                        i21 = ((PrivacySettingsActivity) this.e).contactsSyncRow;
                        if (i != i21) {
                            i22 = ((PrivacySettingsActivity) this.e).contactsSuggestRow;
                            if (i != i22) {
                                i23 = ((PrivacySettingsActivity) this.e).newChatsRow;
                                if (i == i23) {
                                    vreVar.f(rf6.M0(2131754124, "ArchiveAndMute"), ((PrivacySettingsActivity) this.e).a0, false);
                                    return;
                                }
                                return;
                            }
                            vreVar.f(rf6.M0(2131743825, "SuggestContacts"), ((PrivacySettingsActivity) this.e).Z, false);
                            return;
                        }
                        vreVar.f(rf6.M0(2131743711, "SyncContacts"), ((PrivacySettingsActivity) this.e).X, true);
                        return;
                    }
                    String M05 = rf6.M0(2131745213, "SecretWebPage");
                    if (((PrivacySettingsActivity) this.e).getMessagesController().E2 != 1) {
                        z10 = false;
                    }
                    vreVar.f(M05, z10, false);
                    return;
                }
                xi5 xi5Var = (xi5) rc9Var.a;
                PrivacySettingsActivity privacySettingsActivity5 = (PrivacySettingsActivity) this.e;
                if (i == privacySettingsActivity5.f) {
                    xi5Var.setText(rf6.M0(2131746302, "PrivacyTitle"));
                    return;
                } else if (i == 0) {
                    xi5Var.setText(rf6.M0(2131745205, "SecurityTitle"));
                    return;
                } else if (i == privacySettingsActivity5.H) {
                    xi5Var.setText(rf6.M0(2131751441, "DeleteMyAccount"));
                    return;
                } else if (i == privacySettingsActivity5.Q) {
                    xi5Var.setText(rf6.M0(2131745224, "SecretChat"));
                    return;
                } else if (i == privacySettingsActivity5.J) {
                    xi5Var.setText(rf6.M0(2131746383, "PrivacyBots"));
                    return;
                } else if (i == privacySettingsActivity5.O) {
                    xi5Var.setText(rf6.M0(2131751703, "Contacts"));
                    return;
                } else if (i == privacySettingsActivity5.x) {
                    xi5Var.setText(rf6.M0(2131747886, "NewChatsFromNonContacts"));
                    return;
                } else {
                    return;
                }
            }
            hse hseVar = (hse) rc9Var.a;
            PrivacySettingsActivity privacySettingsActivity6 = (PrivacySettingsActivity) this.e;
            if (i == privacySettingsActivity6.I) {
                hseVar.setText(rf6.M0(2131751520, "DeleteAccountHelp"));
                return;
            } else if (i == privacySettingsActivity6.r) {
                hseVar.setText(rf6.M0(2131749023, "GroupsAndChannelsHelp"));
                return;
            } else if (i == privacySettingsActivity6.w) {
                hseVar.setText(rf6.M0(2131745075, "SessionsSettingsInfo"));
                return;
            } else if (i == privacySettingsActivity6.R) {
                hseVar.setText(rf6.M0(2131745212, "SecretWebPageInfo"));
                return;
            } else if (i == privacySettingsActivity6.M) {
                hseVar.setText(rf6.M0(2131746382, "PrivacyBotsInfo"));
                return;
            } else if (i == privacySettingsActivity6.h) {
                hseVar.setText(rf6.M0(2131746349, null));
                return;
            } else if (i == privacySettingsActivity6.P) {
                hseVar.setText(rf6.M0(2131743823, "SuggestContactsInfo"));
                return;
            } else if (i == privacySettingsActivity6.y) {
                hseVar.setText(rf6.M0(2131754123, "ArchiveAndMuteInfo"));
                return;
            } else {
                return;
            }
        }
        if (rc9Var.a.getTag() != null && ((Integer) rc9Var.a.getTag()).intValue() == i) {
            z = true;
        } else {
            z = false;
        }
        rc9Var.a.setTag(Integer.valueOf(i));
        pte pteVar = (pte) rc9Var.a;
        pteVar.setBetterLayout(true);
        i2 = ((PrivacySettingsActivity) this.e).webSessionsRow;
        if (i != i2) {
            i3 = ((PrivacySettingsActivity) this.e).phoneNumberRow;
            PrivacySettingsActivity privacySettingsActivity7 = (PrivacySettingsActivity) this.e;
            if (i != i3) {
                i4 = privacySettingsActivity7.lastSeenRow;
                PrivacySettingsActivity privacySettingsActivity8 = (PrivacySettingsActivity) this.e;
                if (i == i4) {
                    if (privacySettingsActivity8.getContactsController().t(0)) {
                        z6 = true;
                        b = 30;
                    } else {
                        str8 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 0);
                        z6 = false;
                    }
                    pteVar.c(rf6.M0(2131746348, "PrivacyLastSeen"), str8, false, true);
                } else {
                    if (i != privacySettingsActivity8.n) {
                        i5 = privacySettingsActivity8.callsRow;
                        PrivacySettingsActivity privacySettingsActivity9 = (PrivacySettingsActivity) this.e;
                        if (i != i5) {
                            i6 = privacySettingsActivity9.profilePhotoRow;
                            PrivacySettingsActivity privacySettingsActivity10 = (PrivacySettingsActivity) this.e;
                            if (i != i6) {
                                i7 = privacySettingsActivity10.bioRow;
                                PrivacySettingsActivity privacySettingsActivity11 = (PrivacySettingsActivity) this.e;
                                if (i != i7) {
                                    i8 = privacySettingsActivity11.musicRow;
                                    PrivacySettingsActivity privacySettingsActivity12 = (PrivacySettingsActivity) this.e;
                                    if (i != i8) {
                                        i9 = privacySettingsActivity12.birthdayRow;
                                        PrivacySettingsActivity privacySettingsActivity13 = (PrivacySettingsActivity) this.e;
                                        if (i != i9) {
                                            i10 = privacySettingsActivity13.giftsRow;
                                            PrivacySettingsActivity privacySettingsActivity14 = (PrivacySettingsActivity) this.e;
                                            if (i != i10) {
                                                i11 = privacySettingsActivity14.forwardsRow;
                                                PrivacySettingsActivity privacySettingsActivity15 = (PrivacySettingsActivity) this.e;
                                                if (i != i11) {
                                                    i12 = privacySettingsActivity15.voicesRow;
                                                    PrivacySettingsActivity privacySettingsActivity16 = (PrivacySettingsActivity) this.e;
                                                    int i36 = 2131747285;
                                                    if (i != i12) {
                                                        i13 = privacySettingsActivity16.noncontactsRow;
                                                        PrivacySettingsActivity privacySettingsActivity17 = (PrivacySettingsActivity) this.e;
                                                        if (i == i13) {
                                                            if (privacySettingsActivity17.c0) {
                                                                i36 = 2131751702;
                                                            } else if (privacySettingsActivity17.b0) {
                                                                i36 = 2131751701;
                                                            }
                                                            String M06 = rf6.M0(i36, null);
                                                            if (((PrivacySettingsActivity) this.e).getMessagesController().r4.F2.f && !((PrivacySettingsActivity) this.e).getMessagesController().r4.c2.f) {
                                                                H0 = rf6.M0(2131746343, null);
                                                            } else {
                                                                H0 = ((PrivacySettingsActivity) this.e).H0(rf6.M0(2131746343, null));
                                                            }
                                                            i18 = ((PrivacySettingsActivity) this.e).musicRow;
                                                            if (i18 != -1) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            pteVar.c(H0, M06, false, z3);
                                                        } else if (i != privacySettingsActivity17.K) {
                                                            i14 = privacySettingsActivity17.deleteAccountRow;
                                                            PrivacySettingsActivity privacySettingsActivity18 = (PrivacySettingsActivity) this.e;
                                                            if (i != i14) {
                                                                i15 = privacySettingsActivity18.paymentsClearRow;
                                                                if (i == i15) {
                                                                    pteVar.b(rf6.M0(2131746330, "PrivacyPaymentsClear"), true);
                                                                } else {
                                                                    PrivacySettingsActivity privacySettingsActivity19 = (PrivacySettingsActivity) this.e;
                                                                    if (i != privacySettingsActivity19.L) {
                                                                        i16 = privacySettingsActivity19.secretMapRow;
                                                                        if (i != i16) {
                                                                            i17 = ((PrivacySettingsActivity) this.e).contactsDeleteRow;
                                                                            if (i == i17) {
                                                                                pteVar.b(rf6.M0(2131743709, "SyncContactsDelete"), true);
                                                                            }
                                                                        } else {
                                                                            int i37 = oia.j0;
                                                                            if (i37 != 0) {
                                                                                if (i37 != 1) {
                                                                                    if (i37 != 2) {
                                                                                        M0 = rf6.M0(2131748290, "MapPreviewProviderYandex");
                                                                                    } else {
                                                                                        M0 = rf6.M0(2131748293, "MapPreviewProviderNobody");
                                                                                    }
                                                                                } else {
                                                                                    M0 = rf6.M0(2131748294, "MapPreviewProviderGoogle");
                                                                                }
                                                                            } else {
                                                                                M0 = rf6.M0(2131748292, "MapPreviewProviderTelegram");
                                                                            }
                                                                            pteVar.c(rf6.M0(2131748295, "MapPreviewProvider"), M0, ((PrivacySettingsActivity) this.e).V, true);
                                                                            ((PrivacySettingsActivity) this.e).V = false;
                                                                        }
                                                                    } else {
                                                                        pteVar.b(rf6.M0(2131746395, null), true);
                                                                    }
                                                                }
                                                            } else {
                                                                if (privacySettingsActivity18.getContactsController().K != 2) {
                                                                    z2 = true;
                                                                } else {
                                                                    int i38 = ((PrivacySettingsActivity) this.e).getContactsController().L;
                                                                    if (i38 <= 182) {
                                                                        str8 = rf6.G(i38 / 30, "Months", new Object[0]);
                                                                    } else if (i38 == 365) {
                                                                        str8 = rf6.G(12, "Months", new Object[0]);
                                                                    } else if (i38 == 548) {
                                                                        str8 = rf6.G(18, "Months", new Object[0]);
                                                                    } else if (i38 == 730) {
                                                                        str8 = rf6.G(24, "Months", new Object[0]);
                                                                    } else if (i38 > 30) {
                                                                        str8 = rf6.G((int) Math.round(i38 / 30.0d), "Months", new Object[0]);
                                                                    } else {
                                                                        str8 = rf6.G(i38, "Days", new Object[0]);
                                                                    }
                                                                    z2 = false;
                                                                }
                                                                pteVar.c(rf6.M0(2131751518, "DeleteAccountIfAwayFor3"), str8, ((PrivacySettingsActivity) this.e).U, false);
                                                                ((PrivacySettingsActivity) this.e).U = false;
                                                            }
                                                        } else {
                                                            pteVar.b(rf6.M0(2131743650, "TelegramPassport"), true);
                                                        }
                                                    } else {
                                                        if (privacySettingsActivity16.getContactsController().t(8)) {
                                                            I0 = null;
                                                            z4 = true;
                                                            b = 30;
                                                        } else {
                                                            if (!((PrivacySettingsActivity) this.e).getUserConfig().p()) {
                                                                I0 = rf6.M0(2131747285, null);
                                                            } else {
                                                                I0 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 8);
                                                            }
                                                            z4 = false;
                                                        }
                                                        SpannableStringBuilder H02 = ((PrivacySettingsActivity) this.e).H0(rf6.M0(2131746291, null));
                                                        i19 = ((PrivacySettingsActivity) this.e).noncontactsRow;
                                                        if (i19 != -1) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        pteVar.c(H02, I0, false, z5);
                                                        bwe.s(pteVar.getValueImageView(), ave.g6, null, PorterDuff.Mode.MULTIPLY);
                                                        z9 = z4;
                                                    }
                                                } else {
                                                    if (privacySettingsActivity15.getContactsController().t(5)) {
                                                        z6 = true;
                                                        b = 30;
                                                    } else {
                                                        str8 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 5);
                                                        z6 = false;
                                                    }
                                                    pteVar.c(rf6.M0(2131746370, "PrivacyForwards"), str8, false, true);
                                                }
                                            } else {
                                                if (privacySettingsActivity14.getContactsController().t(12)) {
                                                    I02 = null;
                                                    z2 = true;
                                                    b = 30;
                                                } else {
                                                    I02 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 12);
                                                    z2 = false;
                                                }
                                                pteVar.c(rf6.M0(2131746362, null), I02, false, true);
                                            }
                                        } else {
                                            if (privacySettingsActivity13.getContactsController().t(11)) {
                                                I03 = null;
                                                z2 = true;
                                                b = 30;
                                            } else {
                                                I03 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 11);
                                                z2 = false;
                                            }
                                            pteVar.c(rf6.M0(2131746393, null), I03, false, true);
                                        }
                                    } else {
                                        if (privacySettingsActivity12.getContactsController().t(14)) {
                                            I04 = null;
                                            z2 = true;
                                            b = 30;
                                        } else {
                                            I04 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 14);
                                            z2 = false;
                                        }
                                        pteVar.c(rf6.M0(2131746337, null), I04, false, true);
                                    }
                                } else {
                                    if (privacySettingsActivity11.getContactsController().t(9)) {
                                        z6 = true;
                                        b = 30;
                                    } else {
                                        str8 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 9);
                                        z6 = false;
                                    }
                                    pteVar.c(rf6.M0(2131746400, "PrivacyBio"), str8, false, true);
                                }
                            } else {
                                if (privacySettingsActivity10.getContactsController().t(4)) {
                                    z6 = true;
                                    b = 30;
                                } else {
                                    str8 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 4);
                                    z6 = false;
                                }
                                pteVar.c(rf6.M0(2131746310, "PrivacyProfilePhoto"), str8, false, true);
                            }
                        } else {
                            if (privacySettingsActivity9.getContactsController().t(2)) {
                                z6 = true;
                                b = 30;
                            } else {
                                str8 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 2);
                                z6 = false;
                            }
                            pteVar.c(rf6.M0(2131752539, "Calls"), str8, false, true);
                        }
                    } else {
                        if (privacySettingsActivity8.getContactsController().t(1)) {
                            I05 = null;
                            z2 = true;
                            b = 30;
                        } else {
                            I05 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 1);
                            z2 = false;
                        }
                        pteVar.c(rf6.M0(2131746350, null), I05, false, false);
                    }
                    z9 = z2;
                }
            } else {
                if (privacySettingsActivity7.getContactsController().t(6)) {
                    z6 = true;
                    b = 30;
                } else {
                    str8 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 6);
                    z6 = false;
                }
                pteVar.c(rf6.M0(2131746323, "PrivacyPhone"), str8, false, true);
            }
            z9 = z6;
        } else {
            pteVar.b(rf6.M0(2131742220, "WebSessionsTitle"), false);
        }
        pteVar.r = z9;
        pteVar.H = b;
        if (!z) {
            if (z9) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            pteVar.y = f;
        } else {
            pteVar.I = true;
        }
        pteVar.invalidate();
    }

    private final void W(rc9 rc9Var, int i) {
        String M0;
        String M02;
        xs8 xs8Var = (xs8) this.e;
        boolean z = xs8Var.H;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        xi5 xi5Var = (xi5) view;
                        if (i == xs8Var.n) {
                            if (z) {
                                xi5Var.setText(rf6.G(xs8Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                xi5Var.setText(rf6.M0(2131746373, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                kn6 kn6Var = (kn6) view;
                kn6Var.a(ave.p6, ave.o6);
                if (z) {
                    kn6Var.b(2131232114, 5, rf6.M0(2131753646, null), false);
                    return;
                } else {
                    rf6.M0(2131746401, null);
                    throw null;
                }
            }
            hse hseVar = (hse) view;
            if (i == xs8Var.h) {
                if (z) {
                    hseVar.setFixedSize(0);
                    hseVar.setText(rf6.M0(2131753631, null));
                    return;
                }
                hseVar.setFixedSize(8);
                hseVar.setText(null);
                return;
            } else if (i == xs8Var.w) {
                hseVar.setFixedSize(12);
                hseVar.setText("");
                return;
            } else {
                return;
            }
        }
        nn6 nn6Var = (nn6) view;
        if (z) {
            long keyAt = xs8Var.getMessagesController().C0.keyAt(i - xs8Var.r);
            nn6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                s8d b2 = xs8Var.getMessagesController().b2(Long.valueOf(keyAt));
                if (b2 != null) {
                    if (b2.bot) {
                        M02 = rf6.M0(2131753111, null).substring(0, 1).toUpperCase() + rf6.M0(2131753111, null).substring(1);
                    } else {
                        String str = b2.phone;
                        if (str != null && str.length() != 0) {
                            M02 = loa.m(new StringBuilder("+"), b2.phone, oc8.g());
                        } else {
                            M02 = rf6.M0(2131747364, null);
                        }
                    }
                    if (i != xs8Var.s - 1) {
                        z2 = true;
                    }
                    nn6Var.c(b2, null, M02, z2);
                    return;
                }
                return;
            }
            iqb O0 = xs8Var.getMessagesController().O0(Long.valueOf(-keyAt));
            if (O0 != null) {
                int i3 = O0.participants_count;
                if (i3 != 0) {
                    M0 = rf6.G(i3, "Members", new Object[0]);
                } else if (O0.has_geo) {
                    M0 = rf6.M0(2131748248, null);
                } else if (!gd2.t0(O0)) {
                    M0 = rf6.M0(2131748247, null);
                } else {
                    M0 = rf6.M0(2131748244, null);
                }
                if (i != xs8Var.s - 1) {
                    z2 = true;
                }
                nn6Var.c(O0, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    private final void X(rc9 rc9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                pte pteVar = (pte) view;
                bwe.X(pteVar.getTextView(), ave.A6, null);
                if (i == ProxyListActivity.e0(proxyListActivity)) {
                    String M0 = rf6.M0(2131754384, null);
                    if (proxyListActivity.H == -1) {
                        z2 = false;
                    }
                    pteVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.H) {
                    bwe.X(pteVar.getTextView(), ave.j7, null);
                    pteVar.b(rf6.M0(2131751503, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                xi5 xi5Var = (xi5) view;
                if (i == proxyListActivity.h) {
                    xi5Var.setText(rf6.M0(2131746136, null));
                    return;
                }
                return;
            case 3:
                vre vreVar = (vre) view;
                if (i == ProxyListActivity.f0(proxyListActivity)) {
                    String M02 = rf6.M0(2131743196, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    vreVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    vreVar.f(rf6.M0(2131743198, null), oia.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                hse hseVar = (hse) view;
                if (i == proxyListActivity.y) {
                    hseVar.setText(rf6.M0(2131746134, null));
                    return;
                }
                return;
            case 5:
                g29 g29Var = (g29) view;
                nia niaVar = (nia) arrayList2.get(i - proxyListActivity.n);
                g29Var.setProxy(niaVar);
                if (oia.x1 == niaVar) {
                    z = true;
                } else {
                    z = false;
                }
                g29Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                g29Var.h = contains;
                g29Var.f.a(contains, false);
                g29Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    fqa fqaVar = (fqa) view;
                    ArrayList arrayList3 = new ArrayList(h29.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = rf6.a0(null, null, 2131746133, arrayList3.get(i3));
                    }
                    fqaVar.setCallback(new h58((byte) 18));
                    fqaVar.b(oia.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void Y(rc9 rc9Var, int i) {
        g99 g99Var = (g99) this.e;
        if (d(i) != 1) {
            return;
        }
        blb blbVar = (blb) g99Var.getMediaDataController().h.get(i - g99Var.d);
        ((uc0) rc9Var.a).a(blbVar, blbVar.reaction.contains(cw6.e0(g99.f0(g99Var)).T()), g99.i0(g99Var));
    }

    private final void Z(rc9 rc9Var, int i) {
        bnc bncVar;
        long j;
        iqb iqbVar;
        s8d s8dVar;
        long j2;
        e0d e0dVar;
        byte b;
        boolean z;
        boolean z2;
        String str;
        long j3;
        boolean z3;
        float f;
        byte b2;
        long j4;
        e0d e0dVar2;
        byte b3;
        boolean z4;
        float f2;
        String str2;
        fac facVar;
        u7a u7aVar = (u7a) this.e;
        ArrayList arrayList = (ArrayList) this.d;
        if (rc9Var.f == 1 && i >= 0 && i < arrayList.size()) {
            o7a o7aVar = (o7a) arrayList.get(i);
            d89 d89Var = (d89) rc9Var.a;
            s0d s0dVar = o7aVar.b;
            o0d o0dVar = o7aVar.c;
            if (s0dVar != null) {
                if (s0dVar instanceof v0d) {
                    bncVar = s0dVar.peer_id;
                } else if ((s0dVar instanceof u0d) && (facVar = s0dVar.message) != null) {
                    bncVar = facVar.peer_id;
                } else {
                    ?? tLObject = new TLObject();
                    tLObject.user_id = s0dVar.user_id;
                    bncVar = tLObject;
                }
            } else if (o0dVar != null) {
                bnc bncVar2 = o0dVar.peer_id;
                bncVar = bncVar2;
                if (o0dVar instanceof q0d) {
                    fac facVar2 = o0dVar.message;
                    bncVar = bncVar2;
                    if (facVar2 != null) {
                        bncVar = facVar2.peer_id;
                    }
                }
            } else {
                bncVar = null;
            }
            long n = nth.n(bncVar);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = u7aVar.w;
            if (i2 >= 0) {
                s8dVar = gg7.w1(i3).b2(Long.valueOf(n));
                j = n;
                iqbVar = null;
            } else {
                iqb O0 = gg7.w1(i3).O0(Long.valueOf(-n));
                j = n;
                iqbVar = O0;
                s8dVar = null;
            }
            boolean remove = u7aVar.J.p.remove(Long.valueOf(j));
            if (s0dVar != null) {
                qqc qqcVar = s0dVar.reaction;
                if (qqcVar != null && (str2 = p99.e(qqcVar).f) != null && str2.equals("❤")) {
                    j3 = 0;
                    z3 = true;
                } else {
                    j3 = 0;
                    z3 = false;
                }
                if (s0dVar instanceof v0d) {
                    f = 1.0f;
                    b2 = 11;
                    d89Var.c(s8dVar, null, null, z3, 0L, s0dVar.story, false, true, remove);
                } else {
                    f = 1.0f;
                    b2 = 11;
                    qqc qqcVar2 = null;
                    s8d s8dVar2 = s8dVar;
                    if (s0dVar instanceof u0d) {
                        fac facVar3 = s0dVar.message;
                        if (facVar3 != null) {
                            j4 = facVar3.date;
                        } else {
                            j4 = j3;
                        }
                        a8a a8aVar = u7aVar.H;
                        if (a8aVar == null) {
                            e0dVar2 = null;
                        } else {
                            e0dVar2 = a8aVar.a;
                        }
                        d89Var.c(s8dVar2, null, null, z3, j4, e0dVar2, true, true, remove);
                    } else {
                        if (!z3) {
                            qqcVar2 = s0dVar.reaction;
                        }
                        d89Var.c(s8dVar2, null, qqcVar2, z3, s0dVar.date, null, false, true, remove);
                    }
                }
                if (i < arrayList.size() - 1) {
                    b3 = ((o7a) arrayList.get(i + 1)).a;
                } else {
                    b3 = -1;
                }
                if (b3 != 1 && b3 != b2 && b3 != 12) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                d89Var.a = z4;
                if (u7aVar.b(s0dVar)) {
                    f2 = f;
                } else {
                    f2 = 0.5f;
                }
                d89Var.a(false, f2);
                return;
            }
            qqc qqcVar3 = null;
            s8d s8dVar3 = s8dVar;
            if (o0dVar != null) {
                if (o0dVar instanceof p0d) {
                    p0d p0dVar = (p0d) o0dVar;
                    qqc qqcVar4 = p0dVar.reaction;
                    if (qqcVar4 != null && (str = p99.e(qqcVar4).f) != null && str.equals("❤")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        qqcVar3 = p0dVar.reaction;
                    }
                    d89Var.c(s8dVar3, iqbVar, qqcVar3, z2, p0dVar.date, null, false, true, remove);
                } else if (o0dVar instanceof r0d) {
                    d89Var.c(s8dVar3, iqbVar, null, false, 0L, ((r0d) o0dVar).story, false, true, remove);
                } else if (o0dVar instanceof q0d) {
                    fac facVar4 = o0dVar.message;
                    if (facVar4 != null) {
                        j2 = facVar4.date;
                    } else {
                        j2 = 0;
                    }
                    a8a a8aVar2 = u7aVar.H;
                    if (a8aVar2 == null) {
                        e0dVar = null;
                    } else {
                        e0dVar = a8aVar2.a;
                    }
                    d89Var.c(s8dVar3, iqbVar, null, false, j2, e0dVar, true, true, remove);
                }
                if (i < arrayList.size() - 1) {
                    b = ((o7a) arrayList.get(i + 1)).a;
                } else {
                    b = -1;
                }
                if (b != 1 && b != 11 && b != 12) {
                    z = false;
                } else {
                    z = true;
                }
                d89Var.a = z;
                d89Var.a(false, 1.0f);
            }
        }
    }

    private final rc9 a0(ViewGroup viewGroup, int i) {
        qd8 qd8Var;
        Context context = (Context) this.d;
        if (i == 0) {
            wue wueVar = ((ge8) this.e).M0;
            ?? frameLayout = new FrameLayout(context);
            frameLayout.e = new js6(frameLayout, (byte) 12);
            TextView textView = new TextView(context);
            frameLayout.a = textView;
            textView.setGravity(5);
            textView.setTextColor(-1);
            textView.setTextSize(1, 12.0f);
            textView.setMaxLines(1);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            frameLayout.addView(textView, g2i.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            TextView textView2 = new TextView(context);
            frameLayout.b = textView2;
            bwe.X(textView2, ave.ig, wueVar);
            textView2.setTextSize(1, 12.0f);
            textView2.setGravity(5);
            textView2.setSingleLine(true);
            frameLayout.addView(textView2, g2i.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            ?? view = new View(context);
            Paint paint = new Paint();
            view.a = paint;
            Paint paint2 = new Paint(1);
            view.b = paint2;
            view.c = pm.M(16.0f);
            view.d = 0;
            view.e = 0.0f;
            view.f = false;
            paint.setColor(-11711155);
            paint2.setColor(-1);
            frameLayout.c = view;
            frameLayout.addView(view, g2i.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
            frameLayout.setSeekBarDelegate(new kv7(this, (byte) 14));
            qd8Var = frameLayout;
        } else {
            qd8 qd8Var2 = new qd8(context);
            qd8Var2.setOnClickListener(new ln6(this, (byte) 19));
            qd8Var = qd8Var2;
        }
        return new rc9(qd8Var);
    }

    private final rc9 b0(ViewGroup viewGroup, int i) {
        int i2;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        pe8 pe8Var = (pe8) this.e;
        boolean z = pe8Var.v0;
        Context context = (Context) this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        hr3 hr3Var = new hr3(context, null);
                        hr3Var.setForceDarkTheme(z);
                        viewGroup3 = hr3Var;
                    } else {
                        rre rreVar = new rre(23, context, true);
                        rreVar.setLayoutParams(new dc9(-1, -2));
                        viewGroup2 = rreVar;
                        if (z) {
                            bwe.W(rreVar.a, pe8Var.z0, null);
                            bwe.s(rreVar.e, ave.ah, null, PorterDuff.Mode.MULTIPLY);
                            viewGroup2 = rreVar;
                        }
                    }
                } else {
                    viewGroup3 = new qia(1, null, context);
                }
            } else {
                ViewGroup frameLayout = new FrameLayout(context);
                frameLayout.setLayoutParams(new dc9(-1, -2));
                RadialProgressView radialProgressView = new RadialProgressView(context, null);
                radialProgressView.setProgressColor(-11371101);
                frameLayout.addView(radialProgressView, g2i.c(-1.0f, -1));
                viewGroup3 = frameLayout;
            }
            return new rc9(viewGroup3);
        }
        id8 id8Var = new id8(context, null);
        id8Var.setDelegate(new fx6(this, (byte) 11));
        FrameLayout checkFrame = id8Var.getCheckFrame();
        if (pe8Var.X != 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        checkFrame.setVisibility(i2);
        viewGroup2 = id8Var;
        viewGroup3 = viewGroup2;
        return new rc9(viewGroup3);
    }

    private final rc9 c0(ViewGroup viewGroup, int i) {
        Context context = (Context) this.d;
        ?? frameLayout = new FrameLayout(context);
        frameLayout.setWillNotDraw(false);
        wf0 wf0Var = new wf0(context);
        frameLayout.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(4.0f));
        frameLayout.addView(wf0Var, g2i.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.b = frameLayout2;
        frameLayout.addView(frameLayout2, g2i.e(42, 42, 53));
        te8 te8Var = new te8(context);
        frameLayout.e = te8Var;
        te8Var.setWillNotDraw(false);
        te8Var.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        frameLayout.addView(te8Var, g2i.e(-1, 16, 83));
        te8Var.addView(of4.m(context, 2131231472), g2i.e(-2, -2, 19));
        TextView textView = new TextView(context);
        frameLayout.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        te8Var.addView(textView, g2i.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
        xg2 xg2Var = new xg2(24, null, context);
        frameLayout.c = xg2Var;
        xg2Var.setDrawBackgroundAsArc(11);
        xg2Var.b(ave.Q9, ave.R9, ave.P9);
        frameLayout.addView(xg2Var, g2i.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
        xg2Var.setVisibility(0);
        frameLayout.setFocusable(true);
        frameLayout2.setOnClickListener(new ln6(this, (byte) 23));
        return new rc9(frameLayout);
    }

    private final rc9 d0(ViewGroup viewGroup, int i) {
        dn8 dn8Var;
        fn8 fn8Var = (fn8) this.e;
        boolean z = fn8Var.g0;
        Object obj = this.d;
        Context context = (Context) obj;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    dn8 dn8Var2 = new dn8(this, context, z ? 1 : 0, new ln6(fn8Var, (byte) 27));
                                    bwe.h(ave.X5, null, dn8Var2);
                                    dn8Var2.d(new m00(this, dn8Var2, (byte) 9));
                                    dn8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = dn8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new bh(this, dn8Var2, (byte) 3));
                                    textView.setOnKeyListener(new z6(dn8Var2, (byte) 5));
                                    dn8Var = dn8Var2;
                                } else {
                                    cn8 cn8Var = new cn8(this, context, z ? 1 : 0);
                                    cn8Var.e();
                                    bwe.h(ave.X5, null, cn8Var);
                                    cn8Var.d(new m00(this, cn8Var, (byte) 8));
                                    dn8Var = cn8Var;
                                }
                            } else {
                                View vreVar = new vre(context);
                                bwe.h(ave.X5, null, vreVar);
                                dn8Var = vreVar;
                            }
                        } else {
                            bn8 bn8Var = new bn8(this, context, z ? 1 : 0);
                            bn8Var.e();
                            bwe.h(ave.X5, null, bn8Var);
                            bn8Var.d(new m00(this, bn8Var, (byte) 7));
                            dn8Var = bn8Var;
                        }
                    } else {
                        View rreVar = new rre(context);
                        bwe.h(ave.X5, null, rreVar);
                        dn8Var = rreVar;
                    }
                } else {
                    dn8Var = new hse(context);
                }
            } else {
                dn8Var = new iga(context, (dd8) null);
            }
        } else {
            View xi5Var = new xi5((Context) obj, ave.F6, 21, 15, false, null);
            bwe.h(ave.X5, null, xi5Var);
            dn8Var = xi5Var;
        }
        return zo6.j(dn8Var, dn8Var, -1, -2);
    }

    private final rc9 e0(ViewGroup viewGroup, int i) {
        xi5 xi5Var;
        Object obj = this.d;
        Context context = (Context) obj;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        xi5 xi5Var2 = new xi5((Context) obj, ave.F6, 21, 11, false, null);
                        xi5Var2.setHeight(43);
                        xi5Var = xi5Var2;
                    } else {
                        rre rreVar = new rre(viewGroup.getContext());
                        rreVar.k(rf6.M0(2131747447, null), false);
                        rreVar.g(-1, ave.j7);
                        xi5Var = rreVar;
                    }
                } else {
                    xi5Var = new kn6(context, null);
                }
            } else {
                xi5Var = new hse(context);
            }
        } else {
            nn6 nn6Var = new nn6(7, 6, null, (Context) obj, true);
            nn6Var.setDelegate(new kv7(this, (byte) 26));
            xi5Var = nn6Var;
        }
        return new rc9(xi5Var);
    }

    private final rc9 f0(ViewGroup viewGroup, int i) {
        View igaVar;
        Context context = (Context) this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                igaVar = new g29((ProxyListActivity) this.e, context);
                                bwe.h(ave.X5, null, igaVar);
                            } else {
                                igaVar = new fqa(context, null);
                                bwe.h(ave.X5, null, igaVar);
                            }
                        } else {
                            igaVar = new hse(context);
                        }
                    } else {
                        igaVar = new vre(context);
                        bwe.h(ave.X5, null, igaVar);
                    }
                } else {
                    igaVar = new xi5(context);
                    bwe.h(ave.X5, null, igaVar);
                }
            } else {
                igaVar = new pte(context);
                bwe.h(ave.X5, null, igaVar);
            }
        } else {
            igaVar = new iga(context, (dd8) null);
        }
        return zo6.j(igaVar, igaVar, -1, -2);
    }

    private final rc9 g0(ViewGroup viewGroup, int i) {
        View view;
        hse hseVar;
        g99 g99Var = (g99) this.e;
        Context context = (Context) this.d;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        hseVar = new uc0(context, true, true);
                    } else {
                        View b72Var = new b72(context, (byte) 23);
                        b72Var.setTag(-33024);
                        hseVar = b72Var;
                    }
                } else {
                    f99 f99Var = new f99(g99Var, context);
                    f99Var.a(false);
                    view = f99Var;
                }
            } else {
                hse hseVar2 = new hse(context);
                hseVar2.setText(rf6.M0(2131751275, null));
                hseVar = hseVar2;
            }
            return new rc9(hseVar);
        }
        pxe pxeVar = new pxe(context, g99.e0(g99Var), 2);
        pxeVar.setImportantForAccessibility(4);
        pxeVar.y = g99Var;
        view = pxeVar;
        hseVar = view;
        return new rc9(hseVar);
    }

    private final rc9 h0(ViewGroup viewGroup, int i) {
        int i2;
        aa6 aa6Var;
        u7a u7aVar = (u7a) this.e;
        int i3 = u7aVar.w;
        j63 j63Var = u7aVar.s;
        switch (i) {
            case 0:
                aa6Var = new p7a(this, u7aVar.getContext(), (byte) 0);
                break;
            case 1:
                c97 c97Var = d89.L;
                aa6Var = new q7a(i3, this, j63Var, u7aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                aa6Var = new p7a(this, u7aVar.getContext(), (byte) 1);
                break;
            case 3:
                aa6Var = new gm4(u7aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                zm4 zm4Var = new zm4(u7aVar.getContext(), j63Var);
                zm4Var.setIsSingleCell(true);
                zm4Var.setViewType(28);
                zm4Var.x = false;
                aa6Var = zm4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (u7aVar.J.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                l32 l32Var = new l32(i2, this, j63Var, u7aVar.getContext());
                ysa ysaVar = l32Var.d;
                if (i == 7) {
                    ysaVar.setVisibility(8);
                    l32Var.setSubtitle(rf6.M0(2131747703, null));
                } else if (i == 8) {
                    ysaVar.setVisibility(8);
                    l32Var.setSubtitle(rf6.M0(2131747758, null));
                } else if (i == 10) {
                    ysaVar.setVisibility(0);
                    ysaVar.setText(rf6.M0(2131745085, null));
                    l32Var.setSubtitle(rf6.M0(2131745087, null));
                } else if (u7aVar.J.j) {
                    ysaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) pm.X2(rf6.M0(2131750794, null)));
                    boolean R3 = gg7.w1(i3).R3();
                    aa6 aa6Var2 = l32Var.e;
                    if (!R3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) pm.S2(rf6.M0(2131750793, null), -1, 0, new d5a(u7aVar, (byte) 5), null));
                        String M0 = rf6.M0(2131748646, null);
                        d5a d5aVar = new d5a(u7aVar, (byte) 5);
                        ((LinearLayout.LayoutParams) aa6Var2.getLayoutParams()).topMargin = pm.M(12.0f);
                        TextView textView = new TextView(l32Var.getContext());
                        textView.setText(M0);
                        int i4 = ave.Bi;
                        wue wueVar = l32Var.n;
                        bwe.X(textView, i4, wueVar);
                        textView.setPadding(pm.M(45.0f), pm.M(12.0f), pm.M(45.0f), pm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(pm.o());
                        textView.setTextSize(1, 15.0f);
                        yi8 yi8Var = new yi8(l32Var.getContext(), (byte) 18);
                        yi8Var.setOnClickListener(new nea(d5aVar, (byte) 17));
                        int M = pm.M(8.0f);
                        int i5 = ave.xi;
                        int u0 = ave.u0(i5, wueVar);
                        int p = en2.p(ave.u0(i4, wueVar), 30);
                        rq9 h0 = ave.h0(M, M, M, M, u0, p, p);
                        xve M2 = bwe.M(i5);
                        xve g = bwe.g(i4, 30);
                        yi8Var.setBackground(h0);
                        bwe.j(yi8Var, h0, M2, g, wueVar);
                        u8i.b(yi8Var, 0.05f, 1.5f);
                        yi8Var.addView(textView);
                        nve nveVar = l32Var.a;
                        nveVar.setClipChildren(false);
                        nveVar.addView(yi8Var, g2i.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    aa6Var2.setText(spannableStringBuilder);
                } else {
                    ysaVar.setVisibility(0);
                    if (u7aVar.J.f) {
                        ysaVar.setText(rf6.M0(2131747711, null));
                        l32Var.setSubtitle(rf6.M0(2131747709, null));
                    } else {
                        ysaVar.setText(rf6.M0(2131747668, null));
                        l32Var.setSubtitle(rf6.M0(2131747667, null));
                    }
                }
                l32Var.e(false, false);
                aa6Var = l32Var;
                break;
            case 6:
                zm4 zm4Var2 = new zm4(u7aVar.getContext(), j63Var);
                zm4Var2.setIsSingleCell(true);
                zm4Var2.setIgnoreHeightCheck(true);
                zm4Var2.setItemsCount(20);
                zm4Var2.setViewType(28);
                zm4Var2.x = false;
                aa6Var = zm4Var2;
                break;
            case 11:
            case 12:
                aa6 aa6Var3 = new aa6(u7aVar.getContext(), null);
                aa6Var3.setTextSize(1, 13.0f);
                bwe.X(aa6Var3, ave.s6, j63Var);
                bwe.G(aa6Var3, ave.D6, j63Var);
                int M3 = pm.M(16.0f);
                int M4 = pm.M(21.0f);
                aa6Var3.setPadding(M4, M3, M4, M3);
                aa6Var3.setMaxLines(Integer.MAX_VALUE);
                aa6Var3.setGravity(17);
                aa6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    aa6Var3.setText(pm.S2(rf6.M0(2131743860, null), -1, 0, new d5a(this, (byte) 4), null));
                } else {
                    aa6Var3.setText(rf6.M0(2131745086, null));
                }
                aa6Var3.setLayoutParams(new dc9(-1, -2));
                aa6Var = aa6Var3;
                break;
        }
        return new rc9(aa6Var);
    }

    @Override
    public final void A(rc9 rc9Var) {
        switch (this.c) {
            case 2:
                View view = rc9Var.a;
                if (view instanceof nn6) {
                    ((nn6) view).a();
                    return;
                }
                return;
            case 14:
                View view2 = rc9Var.a;
                if (view2 instanceof nn6) {
                    ((nn6) view2).a();
                    return;
                }
                return;
            case 15:
                View view3 = rc9Var.a;
                if (view3 instanceof nn6) {
                    ((nn6) view3).a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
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
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (rc9Var.f != 0) {
                    return false;
                }
                return true;
            case 1:
                int b2 = rc9Var.b();
                i72 i72Var = (i72) obj;
                if (b2 != i72Var.J0 && b2 != i72Var.V0 && b2 != i72Var.Q0 && b2 != i72Var.U0 && b2 != i72Var.R0 && b2 != i72Var.W0 && b2 != i72Var.S0 && b2 != i72Var.T0 && b2 != i72Var.X0 && b2 != i72Var.Y0 && b2 != i72Var.c1.b && b2 != i72Var.b1.b && b2 != i72Var.a1) {
                    return false;
                }
                return true;
            case 2:
                int i30 = rc9Var.f;
                if (i30 != 0 && i30 != 2) {
                    return false;
                }
                return true;
            case 3:
                return true;
            case 4:
                int b3 = rc9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b3 != DataAutoDownloadActivity.i0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.l0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.f0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.j0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 5:
                int b4 = rc9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s && b4 != DataSettingsActivity.m0(dataSettingsActivity) && b4 != dataSettingsActivity.w && b4 != DataSettingsActivity.f0(dataSettingsActivity) && b4 != DataSettingsActivity.e0(dataSettingsActivity) && b4 != dataSettingsActivity.I && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.J && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.O && b4 != dataSettingsActivity.N && b4 != dataSettingsActivity.n && b4 != DataSettingsActivity.k0(dataSettingsActivity) && b4 != DataSettingsActivity.l0(dataSettingsActivity) && b4 != DataSettingsActivity.j0(dataSettingsActivity) && b4 != DataSettingsActivity.i0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 6:
                return true;
            case 7:
                return false;
            case 8:
                return true;
            case 9:
                if (qp8.G(3)[rc9Var.f] != 1) {
                    return false;
                }
                return true;
            case 10:
                int b5 = rc9Var.b();
                ug5 ug5Var = (ug5) obj;
                if (b5 != ug5Var.r && b5 != ug5Var.n && b5 != ug5Var.s && b5 != 0) {
                    return false;
                }
                return true;
            case 11:
                if (rc9Var.f != 0) {
                    return false;
                }
                return true;
            case 12:
                return true;
            case 13:
                int b6 = rc9Var.b();
                wl6 wl6Var = (wl6) obj;
                if (b6 != wl6Var.c && b6 != wl6Var.d && b6 != wl6Var.e && b6 != wl6Var.f && b6 != wl6Var.h && b6 != wl6Var.r) {
                    return false;
                }
                return true;
            case 14:
                int b7 = rc9Var.b();
                zn6 zn6Var = (zn6) obj;
                if (zn6Var.U != b7 && zn6Var.y != b7 && ((b7 < zn6Var.H || b7 >= zn6Var.I) && ((b7 < zn6Var.L || b7 >= zn6Var.M) && b7 != zn6Var.R && (b7 < zn6Var.Y || b7 >= zn6Var.Z)))) {
                    return false;
                }
                return true;
            case 15:
                if (rc9Var.f != 0) {
                    return false;
                }
                return ((nn6) rc9Var.a).getCurrentObject() instanceof TLObject;
            case 16:
                int b8 = rc9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b8 == notificationsSettingsActivity.y || b8 == notificationsSettingsActivity.H || b8 == notificationsSettingsActivity.I || b8 == notificationsSettingsActivity.O || b8 == notificationsSettingsActivity.Q || b8 == notificationsSettingsActivity.W || b8 == notificationsSettingsActivity.R || b8 == notificationsSettingsActivity.P || b8 == notificationsSettingsActivity.V || b8 == notificationsSettingsActivity.J || b8 == notificationsSettingsActivity.K || b8 == notificationsSettingsActivity.S || b8 == notificationsSettingsActivity.r || b8 == notificationsSettingsActivity.s || b8 == notificationsSettingsActivity.X || b8 == notificationsSettingsActivity.N) {
                    return false;
                }
                return true;
            case 17:
                int b9 = rc9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (b9 != PasscodeActivity.j0(passcodeActivity) && b9 != PasscodeActivity.e0(passcodeActivity) && b9 != passcodeActivity.R && b9 != PasscodeActivity.f0(passcodeActivity) && b9 != PasscodeActivity.i0(passcodeActivity) && b9 != passcodeActivity.N && b9 != passcodeActivity.O) {
                    return false;
                }
                return true;
            case 18:
                return true;
            case 19:
                return false;
            case 20:
                pe8 pe8Var = (pe8) obj;
                if (pe8Var.N == null) {
                    if (TextUtils.isEmpty(pe8Var.w)) {
                        if (rc9Var.f != 3) {
                            return false;
                        }
                    } else if (rc9Var.b() >= pe8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 21:
                return false;
            case 22:
                int b10 = rc9Var.b();
                fn8 fn8Var = (fn8) obj;
                if (b10 != fn8Var.m0 && b10 != fn8Var.y0 && b10 != fn8Var.z0) {
                    if (fn8Var.M && b10 >= (i = fn8Var.r0) && b10 < fn8Var.H + i) {
                        if (b10 - i < fn8Var.y) {
                            return false;
                        }
                    } else if (b10 != fn8Var.s0 && b10 != fn8Var.v0 && b10 != fn8Var.w0 && (fn8Var.R != 0 || b10 != fn8Var.x0)) {
                        return false;
                    }
                    return true;
                }
                return !fn8Var.M;
            case 23:
                return !((br8) ((zq8) obj).n.d.get(rc9Var.b())).a.current;
            case 24:
                int b11 = rc9Var.b();
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                i2 = privacySettingsActivity.passcodeRow;
                if (b11 != i2) {
                    i3 = privacySettingsActivity.passwordRow;
                    if (b11 != i3) {
                        i4 = privacySettingsActivity.passkeysRow;
                        if (b11 != i4) {
                            i5 = privacySettingsActivity.blockedRow;
                            if (b11 != i5 && b11 != privacySettingsActivity.s) {
                                i6 = privacySettingsActivity.secretWebpageRow;
                                if (b11 != i6) {
                                    i7 = privacySettingsActivity.webSessionsRow;
                                    if (b11 != i7 && (b11 != privacySettingsActivity.n || privacySettingsActivity.getContactsController().t(1))) {
                                        i8 = privacySettingsActivity.lastSeenRow;
                                        if (b11 != i8 || privacySettingsActivity.getContactsController().t(0)) {
                                            i9 = privacySettingsActivity.callsRow;
                                            if (b11 != i9 || privacySettingsActivity.getContactsController().t(2)) {
                                                i10 = privacySettingsActivity.profilePhotoRow;
                                                if (b11 != i10 || privacySettingsActivity.getContactsController().t(4)) {
                                                    i11 = privacySettingsActivity.bioRow;
                                                    if (b11 != i11 || privacySettingsActivity.getContactsController().t(9)) {
                                                        i12 = privacySettingsActivity.musicRow;
                                                        if (b11 != i12 || privacySettingsActivity.getContactsController().t(14)) {
                                                            i13 = privacySettingsActivity.birthdayRow;
                                                            if (b11 != i13 || privacySettingsActivity.getContactsController().t(11)) {
                                                                i14 = privacySettingsActivity.giftsRow;
                                                                if (b11 != i14 || privacySettingsActivity.getContactsController().t(12)) {
                                                                    i15 = privacySettingsActivity.forwardsRow;
                                                                    if (b11 != i15 || privacySettingsActivity.getContactsController().t(5)) {
                                                                        i16 = privacySettingsActivity.phoneNumberRow;
                                                                        if (b11 != i16 || privacySettingsActivity.getContactsController().t(6)) {
                                                                            i17 = privacySettingsActivity.voicesRow;
                                                                            if (b11 != i17 || privacySettingsActivity.getContactsController().t(8)) {
                                                                                i18 = privacySettingsActivity.noncontactsRow;
                                                                                if (b11 != i18) {
                                                                                    i19 = privacySettingsActivity.deleteAccountRow;
                                                                                    if (b11 != i19 || privacySettingsActivity.getContactsController().K != 2) {
                                                                                        i20 = privacySettingsActivity.newChatsRow;
                                                                                        if (b11 != i20 || privacySettingsActivity.getContactsController().J != 2) {
                                                                                            i21 = privacySettingsActivity.emailLoginRow;
                                                                                            if (b11 != i21) {
                                                                                                i22 = privacySettingsActivity.paymentsClearRow;
                                                                                                if (b11 != i22) {
                                                                                                    i23 = privacySettingsActivity.secretMapRow;
                                                                                                    if (b11 != i23) {
                                                                                                        i24 = privacySettingsActivity.contactsSyncRow;
                                                                                                        if (b11 != i24 && b11 != privacySettingsActivity.K) {
                                                                                                            i25 = privacySettingsActivity.contactsDeleteRow;
                                                                                                            if (b11 != i25) {
                                                                                                                i26 = privacySettingsActivity.contactsSuggestRow;
                                                                                                                if (b11 != i26) {
                                                                                                                    i27 = privacySettingsActivity.autoDeleteMesages;
                                                                                                                    if (b11 != i27 && b11 != privacySettingsActivity.L) {
                                                                                                                        return false;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            case 25:
                int i31 = rc9Var.f;
                if (i31 != 0 && i31 != 2 && i31 != 4) {
                    return false;
                }
                return true;
            case 26:
                int b12 = rc9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b12 != ProxyListActivity.f0(proxyListActivity) && b12 != proxyListActivity.w && b12 != ProxyListActivity.e0(proxyListActivity) && b12 != proxyListActivity.H && (b12 < proxyListActivity.n || b12 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 27:
                int i32 = rc9Var.f;
                if (i32 != 3 && i32 != 2) {
                    return false;
                }
                return true;
            case 28:
                if (rc9Var.f != 1) {
                    return false;
                }
                return true;
            default:
                int b13 = rc9Var.b();
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                i28 = sessionsActivity.terminateAllSessionsRow;
                if (b13 != i28 && ((b13 < sessionsActivity.N || b13 >= sessionsActivity.O) && ((b13 < sessionsActivity.P || b13 >= sessionsActivity.Q) && ((b13 < sessionsActivity.J || b13 >= sessionsActivity.K) && b13 != sessionsActivity.y)))) {
                    i29 = sessionsActivity.ttlRow;
                    if (b13 != i29) {
                        return false;
                    }
                }
                return true;
        }
    }

    public final void E() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        boolean M = ProxyListActivity.i0(proxyListActivity).M();
        if (size > 0) {
            ProxyListActivity.j0(proxyListActivity).Z(size, M);
            if (!M) {
                ProxyListActivity.k0(proxyListActivity).g0();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (M) {
            ProxyListActivity.l0(proxyListActivity).L();
            int i2 = proxyListActivity.n;
            n(i2, proxyListActivity.r - i2, 2);
        }
    }

    public final void F() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        proxyListActivity.I.clear();
        int i = proxyListActivity.n;
        n(i, proxyListActivity.r - i, 1);
        E();
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        int i = 0;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                return ((tt) obj2).K;
            case 1:
                return ((i72) obj2).f1;
            case 2:
                wa2 wa2Var = (wa2) obj2;
                if (wa2Var.x && !wa2Var.y) {
                    return 0;
                }
                return wa2Var.Q;
            case 3:
                return ((ArrayList) obj).size();
            case 4:
                return ((DataAutoDownloadActivity) obj2).y;
            case 5:
                return ((DataSettingsActivity) obj2).X;
            case 6:
                return ((qi4) obj2).h.size();
            case 7:
                hj4 hj4Var = (hj4) obj2;
                ArrayList arrayList = hj4Var.f;
                if (arrayList.isEmpty()) {
                    return 0;
                }
                return ((int) Math.ceil(arrayList.size() / hj4Var.s)) + (!hj4Var.R ? 1 : 0);
            case 8:
                int size = ((jj4) obj2).t1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 9:
                return ((rn4) obj2).I.size();
            case 10:
                ug5 ug5Var = (ug5) obj2;
                if (ug5Var.e) {
                    return 0;
                }
                return ug5Var.x;
            case 11:
                return ((ch5) obj2).K;
            case 12:
                return ((oz5) obj2).r1.size();
            case 13:
                return ((wl6) obj2).w;
            case 14:
                return ((zn6) obj2).b0;
            case 15:
                return ((da7) obj2).U;
            case 16:
                return ((NotificationsSettingsActivity) obj2).Y;
            case 17:
                return ((PasscodeActivity) obj2).T;
            case 18:
                ad8 ad8Var = (ad8) obj2;
                ArrayList arrayList2 = ad8Var.d;
                if (arrayList2 == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList2.size() / ad8Var.n);
            case 19:
                return ((ge8) obj2).J;
            case 20:
                pe8 pe8Var = (pe8) obj2;
                ArrayList arrayList3 = pe8Var.n;
                ArrayList arrayList4 = pe8Var.f;
                ur6 ur6Var = pe8Var.N;
                if (ur6Var == null) {
                    if (arrayList4.isEmpty()) {
                        if (!TextUtils.isEmpty(pe8Var.w) || arrayList3.isEmpty()) {
                            return 0;
                        }
                        return arrayList3.size() + 2;
                    }
                    return arrayList4.size() + (!pe8Var.s ? 1 : 0);
                }
                return ur6Var.e.size();
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                ki8 ki8Var = photoViewer.d;
                if (ki8Var == null || ki8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 22:
                return ((fn8) obj2).B0;
            case 23:
                return ((zq8) obj2).n.d.size();
            case 24:
                return ((PrivacySettingsActivity) obj2).S;
            case 25:
                return ((xs8) obj2).e;
            case 26:
                return ((ProxyListActivity) obj2).e;
            case 27:
                g99 g99Var = (g99) obj2;
                int i2 = g99Var.f;
                if (g99Var.e < 0) {
                    i = g99Var.getMediaDataController().h.size();
                }
                return i2 + i + 1;
            case 28:
                return ((ArrayList) obj).size();
            default:
                return ((SessionsActivity) obj2).V;
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        int i3;
        int hash;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 6:
                return ((qi4) obj).p0.get(i);
            case 19:
            case 20:
                return i;
            case 26:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f) {
                    return -1L;
                }
                if (i == proxyListActivity.s) {
                    return -2L;
                }
                if (i == ProxyListActivity.e0(proxyListActivity)) {
                    return -3L;
                }
                if (i == ProxyListActivity.f0(proxyListActivity)) {
                    return -4L;
                }
                if (i == proxyListActivity.h) {
                    return -6L;
                }
                if (i == proxyListActivity.H) {
                    return -8L;
                }
                if (i == proxyListActivity.w) {
                    return -9L;
                }
                if (i == proxyListActivity.x) {
                    return -10L;
                }
                if (i == proxyListActivity.y) {
                    return -11L;
                }
                int i4 = proxyListActivity.n;
                if (i >= i4 && i < proxyListActivity.r) {
                    return ((nia) proxyListActivity.J.get(i - i4)).hashCode();
                }
                return -7L;
            case 29:
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                i2 = sessionsActivity.terminateAllSessionsRow;
                if (i == i2) {
                    hash = Objects.hash(0, 0);
                } else if (i == sessionsActivity.H) {
                    hash = Objects.hash(0, 1);
                } else if (i == sessionsActivity.R) {
                    hash = Objects.hash(0, 2);
                } else if (i == sessionsActivity.L) {
                    hash = Objects.hash(0, 3);
                } else if (i == sessionsActivity.U) {
                    hash = Objects.hash(0, 4);
                } else if (i == sessionsActivity.X) {
                    hash = Objects.hash(0, 5);
                } else if (i == sessionsActivity.S) {
                    hash = Objects.hash(0, 6);
                } else if (i == sessionsActivity.x) {
                    hash = Objects.hash(0, 7);
                } else if (i == sessionsActivity.M) {
                    hash = Objects.hash(0, 8);
                } else if (i == sessionsActivity.I) {
                    hash = Objects.hash(0, 9);
                } else if (i == sessionsActivity.W) {
                    hash = Objects.hash(0, 10);
                } else if (i == sessionsActivity.y) {
                    hash = Objects.hash(0, 11);
                } else {
                    int i5 = sessionsActivity.N;
                    if (i >= i5 && i < sessionsActivity.O) {
                        TLObject tLObject = (TLObject) sessionsActivity.d.get(i - i5);
                        if (tLObject instanceof ykb) {
                            hash = Objects.hash(1, Long.valueOf(((ykb) tLObject).hash));
                        } else {
                            if (tLObject instanceof ncd) {
                                hash = Objects.hash(1, Long.valueOf(((ncd) tLObject).hash));
                            }
                            hash = Objects.hash(0, -1);
                        }
                    } else {
                        int i6 = sessionsActivity.P;
                        if (i >= i6 && i < sessionsActivity.Q) {
                            hash = Objects.hash(3, Long.valueOf(((hub) sessionsActivity.f.get(i - i6)).bot_id));
                        } else {
                            int i7 = sessionsActivity.J;
                            if (i >= i7 && i < sessionsActivity.K) {
                                TLObject tLObject2 = (TLObject) sessionsActivity.e.get(i - i7);
                                if (tLObject2 instanceof ykb) {
                                    hash = Objects.hash(2, Long.valueOf(((ykb) tLObject2).hash));
                                } else {
                                    if (tLObject2 instanceof ncd) {
                                        hash = Objects.hash(2, Long.valueOf(((ncd) tLObject2).hash));
                                    }
                                    hash = Objects.hash(0, -1);
                                }
                            } else if (i != sessionsActivity.T) {
                                i3 = sessionsActivity.ttlRow;
                                if (i == i3) {
                                    hash = Objects.hash(0, 13);
                                }
                                hash = Objects.hash(0, -1);
                            } else {
                                hash = Objects.hash(0, 12);
                            }
                        }
                    }
                }
                return hash;
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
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
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                tt ttVar = (tt) obj;
                if (i < ttVar.y || i >= ttVar.H) {
                    if (i == ttVar.I) {
                        return 1;
                    }
                    if (i == ttVar.J || i == ttVar.x) {
                        return 2;
                    }
                }
                return 0;
            case 1:
                i72 i72Var = (i72) obj;
                if (i == i72Var.Q0 || i == i72Var.U0 || i == i72Var.V0 || i == i72Var.R0 || i == i72Var.S0 || i == i72Var.T0 || i == i72Var.W0 || i == i72Var.b1.b || i == i72Var.c1.b) {
                    return 10;
                }
                if (i == i72Var.A0 || i == i72Var.H0 || i == i72Var.L0 || i == i72Var.D0) {
                    return 0;
                }
                if (i == i72Var.G0) {
                    return 1;
                }
                if (i == i72Var.K0 || i == i72Var.M0 || i == i72Var.F0 || i == i72Var.Z0) {
                    return 2;
                }
                if (i == i72Var.J0 || i == i72Var.X0 || i == i72Var.a1) {
                    return 3;
                }
                if (i == i72Var.B0) {
                    return 4;
                }
                if (i == i72Var.C0) {
                    return 11;
                }
                if (i == i72Var.E0) {
                    return 7;
                }
                if (i == i72Var.N0 || i == i72Var.O0 || i == i72Var.Y0) {
                    return 6;
                }
                if (i == i72Var.P0) {
                    return 8;
                }
                if (i == 0) {
                    return 9;
                }
                return 5;
            case 2:
                wa2 wa2Var = (wa2) obj;
                if (i == 0) {
                    return 3;
                }
                if (i == wa2Var.J || i == wa2Var.M) {
                    return 2;
                }
                if (i >= wa2Var.K && i < wa2Var.L) {
                    return 0;
                }
                if (i == wa2Var.O) {
                    return 4;
                }
                return 1;
            case 3:
            case 23:
            default:
                return super.d(i);
            case 4:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (i == DataAutoDownloadActivity.e0(dataAutoDownloadActivity)) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                if (i == DataAutoDownloadActivity.k0(dataAutoDownloadActivity)) {
                    return 3;
                }
                if (i != DataAutoDownloadActivity.i0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.l0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.f0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.j0(dataAutoDownloadActivity)) {
                    return 5;
                }
                return 4;
            case 5:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (i == dataSettingsActivity.r || i == dataSettingsActivity.x || i == dataSettingsActivity.R || i == dataSettingsActivity.T || i == dataSettingsActivity.P || i == dataSettingsActivity.U || i == dataSettingsActivity.W) {
                    return 0;
                }
                if (i == dataSettingsActivity.d || i == dataSettingsActivity.y || i == dataSettingsActivity.Q || i == 0 || i == dataSettingsActivity.S || i == dataSettingsActivity.M || i == dataSettingsActivity.V) {
                    return 2;
                }
                if (i == dataSettingsActivity.I || i == dataSettingsActivity.H || i == dataSettingsActivity.J || i == dataSettingsActivity.K || i == dataSettingsActivity.N || i == dataSettingsActivity.O) {
                    return 3;
                }
                if (i == dataSettingsActivity.L) {
                    return 4;
                }
                if (i == dataSettingsActivity.e || i == dataSettingsActivity.h || i == dataSettingsActivity.f || i == DataSettingsActivity.k0(dataSettingsActivity) || i == DataSettingsActivity.l0(dataSettingsActivity) || i == DataSettingsActivity.j0(dataSettingsActivity)) {
                    return 5;
                }
                if (i == dataSettingsActivity.s || i == dataSettingsActivity.w || i == dataSettingsActivity.n) {
                    return 6;
                }
                return 1;
            case 6:
                return 0;
            case 7:
                hj4 hj4Var = (hj4) obj;
                if (i >= ((int) Math.ceil(hj4Var.f.size() / hj4Var.s))) {
                    return 1;
                }
                return 0;
            case 8:
                return 0;
            case 9:
                return qp8.F(((jn4) ((rn4) obj).I.get(i)).b);
            case 10:
                ug5 ug5Var = (ug5) obj;
                if (i != ug5Var.n && i != ug5Var.s && i != ug5Var.r) {
                    if (i == ug5Var.w || i == ug5Var.h) {
                        return 1;
                    }
                    if (i == 0) {
                        return 2;
                    }
                }
                return 0;
            case 11:
                ch5 ch5Var = (ch5) obj;
                if ((i < ch5Var.I || i >= ch5Var.J) && i != ch5Var.N) {
                    if (i == ch5Var.H || i == ch5Var.L) {
                        return 4;
                    }
                    if (i == ch5Var.y || i == ch5Var.O) {
                        return 1;
                    }
                    if (i == ch5Var.M) {
                        return 5;
                    }
                }
                return 0;
            case 12:
                return 0;
            case 13:
                wl6 wl6Var = (wl6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == wl6Var.c || i == wl6Var.d || i == wl6Var.e || i == wl6Var.f || i == wl6Var.h) {
                    return 1;
                }
                if (i == wl6Var.n) {
                    return 2;
                }
                if (i == wl6Var.r) {
                    return 3;
                }
                return 4;
            case 14:
                zn6 zn6Var = (zn6) obj;
                if (i == zn6Var.r) {
                    return 0;
                }
                if (i != zn6Var.s && i != zn6Var.P && i != zn6Var.W && i != zn6Var.T) {
                    if (i == zn6Var.w) {
                        return 2;
                    }
                    if (i == zn6Var.y) {
                        return 3;
                    }
                    if (i == zn6Var.x || i == zn6Var.N || i == zn6Var.Q || i == zn6Var.V || i == zn6Var.X) {
                        return 4;
                    }
                    if ((i >= zn6Var.H && i < zn6Var.I) || (i >= zn6Var.L && i < zn6Var.M)) {
                        return 5;
                    }
                    if (i == zn6Var.J) {
                        return 6;
                    }
                    if (i == zn6Var.O) {
                        return 7;
                    }
                    if (i == zn6Var.R) {
                        return 8;
                    }
                    if (i == zn6Var.S) {
                        return 9;
                    }
                    if (i == zn6Var.U) {
                        return 10;
                    }
                    if (i >= zn6Var.Y && i < zn6Var.Z) {
                        return 10;
                    }
                    if (i == zn6Var.K) {
                        return 11;
                    }
                }
                return 1;
            case 15:
                da7 da7Var = (da7) obj;
                if (da7Var.V.contains(Integer.valueOf(i))) {
                    return 1;
                }
                if (i == da7Var.L || i == da7Var.S) {
                    return 2;
                }
                if (i == da7Var.O) {
                    return 3;
                }
                if (i == da7Var.P) {
                    return 4;
                }
                if (i == da7Var.R) {
                    return 5;
                }
                if (i == da7Var.T) {
                    return 6;
                }
                if (i == da7Var.Q) {
                    return 7;
                }
                return 0;
            case 16:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (i != notificationsSettingsActivity.O && i != notificationsSettingsActivity.Q && i != notificationsSettingsActivity.W && i != notificationsSettingsActivity.K && i != notificationsSettingsActivity.R && i != notificationsSettingsActivity.I && i != notificationsSettingsActivity.y && i != notificationsSettingsActivity.r) {
                    i2 = notificationsSettingsActivity.inappSoundRow;
                    if (i != i2) {
                        i3 = notificationsSettingsActivity.inappVibrateRow;
                        if (i != i3 && i != notificationsSettingsActivity.x) {
                            i4 = notificationsSettingsActivity.inappPreviewRow;
                            if (i != i4) {
                                i5 = notificationsSettingsActivity.contactJoinedRow;
                                if (i != i5) {
                                    i6 = notificationsSettingsActivity.pinnedMessageRow;
                                    if (i != i6 && i != notificationsSettingsActivity.w) {
                                        i7 = notificationsSettingsActivity.badgeNumberMutedRow;
                                        if (i != i7) {
                                            i8 = notificationsSettingsActivity.badgeNumberMessagesRow;
                                            if (i != i8) {
                                                i9 = notificationsSettingsActivity.badgeNumberShowRow;
                                                if (i != i9) {
                                                    i10 = notificationsSettingsActivity.inappPriorityRow;
                                                    if (i != i10) {
                                                        i11 = notificationsSettingsActivity.inchatSoundRow;
                                                        if (i != i11 && i != notificationsSettingsActivity.T) {
                                                            i12 = notificationsSettingsActivity.accountsAllRow;
                                                            if (i != i12) {
                                                                i13 = notificationsSettingsActivity.resetNotificationsRow;
                                                                if (i != i13) {
                                                                    i14 = notificationsSettingsActivity.privateRow;
                                                                    if (i != i14) {
                                                                        i15 = notificationsSettingsActivity.groupRow;
                                                                        if (i != i15) {
                                                                            i16 = notificationsSettingsActivity.channelsRow;
                                                                            if (i != i16) {
                                                                                i17 = notificationsSettingsActivity.storiesRow;
                                                                                if (i != i17) {
                                                                                    i18 = notificationsSettingsActivity.reactionsRow;
                                                                                    if (i != i18) {
                                                                                        if (i == notificationsSettingsActivity.N || i == notificationsSettingsActivity.H || i == notificationsSettingsActivity.P || i == notificationsSettingsActivity.V || i == notificationsSettingsActivity.J || i == notificationsSettingsActivity.S || i == notificationsSettingsActivity.X) {
                                                                                            return 4;
                                                                                        }
                                                                                        if (i == notificationsSettingsActivity.s) {
                                                                                            return 6;
                                                                                        }
                                                                                        return 5;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    return 3;
                                                                }
                                                                return 2;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return 1;
                }
                return 0;
            case 17:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i != PasscodeActivity.j0(passcodeActivity) && i != passcodeActivity.R && i != passcodeActivity.O && i != passcodeActivity.N) {
                    if (i == PasscodeActivity.f0(passcodeActivity) || i == PasscodeActivity.e0(passcodeActivity) || i == PasscodeActivity.i0(passcodeActivity)) {
                        return 1;
                    }
                    if (i == passcodeActivity.L || i == passcodeActivity.S || i == passcodeActivity.K || i == passcodeActivity.P) {
                        return 2;
                    }
                    if (i == passcodeActivity.Q || i == passcodeActivity.M) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                }
                return 0;
            case 18:
                return 0;
            case 19:
                ge8 ge8Var = (ge8) obj;
                if (i == ge8Var.H || i == ge8Var.I) {
                    return 1;
                }
                return 0;
            case 20:
                pe8 pe8Var = (pe8) obj;
                ArrayList arrayList = pe8Var.f;
                if (pe8Var.c0) {
                    return 2;
                }
                if (pe8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        if (i != pe8Var.n.size()) {
                            return 3;
                        }
                        return 4;
                    } else if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 21:
                return 0;
            case 22:
                fn8 fn8Var = (fn8) obj;
                if (i == fn8Var.l0 || i == fn8Var.q0 || i == fn8Var.u0) {
                    return 0;
                }
                if (i == fn8Var.p0) {
                    return 1;
                }
                if (i == fn8Var.t0 || i == fn8Var.A0 || i == fn8Var.o0) {
                    return 2;
                }
                if (i == fn8Var.s0) {
                    return 3;
                }
                if (i == fn8Var.m0) {
                    return 4;
                }
                if (i == fn8Var.n0) {
                    return 7;
                }
                if (i == fn8Var.v0 || i == fn8Var.w0 || i == fn8Var.x0 || i == fn8Var.y0 || i == fn8Var.z0) {
                    return 6;
                }
                return 5;
            case 24:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (i != privacySettingsActivity.K) {
                    i19 = privacySettingsActivity.lastSeenRow;
                    if (i != i19) {
                        i20 = privacySettingsActivity.phoneNumberRow;
                        if (i != i20) {
                            i21 = privacySettingsActivity.deleteAccountRow;
                            if (i != i21) {
                                i22 = privacySettingsActivity.webSessionsRow;
                                if (i != i22 && i != privacySettingsActivity.n) {
                                    i23 = privacySettingsActivity.paymentsClearRow;
                                    if (i != i23) {
                                        i24 = privacySettingsActivity.secretMapRow;
                                        if (i != i24) {
                                            i25 = privacySettingsActivity.contactsDeleteRow;
                                            if (i != i25 && i != privacySettingsActivity.L) {
                                                if (i == privacySettingsActivity.h || i == privacySettingsActivity.I || i == privacySettingsActivity.r || i == privacySettingsActivity.w || i == privacySettingsActivity.R || i == privacySettingsActivity.M || i == privacySettingsActivity.P || i == privacySettingsActivity.y) {
                                                    return 1;
                                                }
                                                if (i != 0 && i != privacySettingsActivity.H && i != privacySettingsActivity.f && i != privacySettingsActivity.Q && i != privacySettingsActivity.J && i != privacySettingsActivity.O && i != privacySettingsActivity.x) {
                                                    i26 = privacySettingsActivity.secretWebpageRow;
                                                    if (i != i26) {
                                                        i27 = privacySettingsActivity.contactsSyncRow;
                                                        if (i != i27) {
                                                            i28 = privacySettingsActivity.contactsSuggestRow;
                                                            if (i != i28) {
                                                                i29 = privacySettingsActivity.newChatsRow;
                                                                if (i != i29) {
                                                                    if (i != privacySettingsActivity.N) {
                                                                        i30 = privacySettingsActivity.autoDeleteMesages;
                                                                        if (i != i30 && i != privacySettingsActivity.s) {
                                                                            i31 = privacySettingsActivity.emailLoginRow;
                                                                            if (i != i31) {
                                                                                i32 = privacySettingsActivity.passwordRow;
                                                                                if (i != i32) {
                                                                                    i33 = privacySettingsActivity.passkeysRow;
                                                                                    if (i != i33) {
                                                                                        i34 = privacySettingsActivity.passcodeRow;
                                                                                        if (i != i34) {
                                                                                            i35 = privacySettingsActivity.blockedRow;
                                                                                            if (i == i35) {
                                                                                                return 5;
                                                                                            }
                                                                                        } else {
                                                                                            return 5;
                                                                                        }
                                                                                    } else {
                                                                                        return 5;
                                                                                    }
                                                                                } else {
                                                                                    return 5;
                                                                                }
                                                                            } else {
                                                                                return 5;
                                                                            }
                                                                        } else {
                                                                            return 5;
                                                                        }
                                                                    } else {
                                                                        return 4;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    return 3;
                                                }
                                                return 2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return 0;
            case 25:
                xs8 xs8Var = (xs8) obj;
                if (i == xs8Var.x) {
                    return 4;
                }
                if (i == xs8Var.n) {
                    return 3;
                }
                if (i == xs8Var.f) {
                    return 2;
                }
                if (i == xs8Var.h || i == xs8Var.w) {
                    return 1;
                }
                return 0;
            case 26:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f || i == proxyListActivity.s) {
                    return 0;
                }
                if (i == ProxyListActivity.e0(proxyListActivity) || i == proxyListActivity.H) {
                    return 1;
                }
                if (i == ProxyListActivity.f0(proxyListActivity) || i == proxyListActivity.w) {
                    return 3;
                }
                if (i == proxyListActivity.h) {
                    return 2;
                }
                if (i == proxyListActivity.x) {
                    return 6;
                }
                if (i >= proxyListActivity.n && i < proxyListActivity.r) {
                    return 5;
                }
                return 4;
            case 27:
                g99 g99Var = (g99) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == g99Var.c) {
                    return 2;
                }
                if (i == g99Var.e) {
                    return 3;
                }
                if (i == b() - 1) {
                    return 4;
                }
                return 1;
            case 28:
                return ((o7a) ((ArrayList) this.d).get(i)).a;
            case 29:
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                i36 = sessionsActivity.terminateAllSessionsRow;
                if (i != i36) {
                    if (i == sessionsActivity.H || i == sessionsActivity.R || i == sessionsActivity.L || i == sessionsActivity.U || i == sessionsActivity.X || i == sessionsActivity.S) {
                        return 1;
                    }
                    if (i == sessionsActivity.x || i == sessionsActivity.M || i == sessionsActivity.I || i == sessionsActivity.W) {
                        return 2;
                    }
                    if (i == sessionsActivity.y || ((i >= sessionsActivity.N && i < sessionsActivity.O) || ((i >= sessionsActivity.P && i < sessionsActivity.Q) || (i >= sessionsActivity.J && i < sessionsActivity.K)))) {
                        return 4;
                    }
                    if (i != sessionsActivity.T) {
                        i37 = sessionsActivity.ttlRow;
                        if (i == i37) {
                            return 6;
                        }
                    } else {
                        return 5;
                    }
                }
                return 0;
        }
    }

    public final void i0(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        int i2 = proxyListActivity.n;
        if (i >= i2 && i < proxyListActivity.r) {
            nia niaVar = (nia) proxyListActivity.J.get(i - i2);
            if (arrayList.contains(niaVar)) {
                arrayList.remove(niaVar);
            } else {
                arrayList.add(niaVar);
            }
            h(i, 1);
            E();
        }
    }

    public final void j0() {
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        u7a u7aVar = (u7a) this.e;
        t7a t7aVar = u7aVar.I;
        int i = 0;
        if (u7aVar.U) {
            arrayList.add(new o7a(0));
            arrayList.add(new o7a(6));
        } else {
            arrayList.add(new o7a(0));
            if (t7aVar != null) {
                j7a j7aVar = t7aVar.s;
                boolean z = t7aVar.j;
                if (t7aVar.b() <= 0 && (z || (!t7aVar.e && !t7aVar.m))) {
                    if (!TextUtils.isEmpty(j7aVar.c)) {
                        arrayList.add(new o7a(7));
                    } else if (z) {
                        arrayList.add(new o7a(5));
                    } else if (t7aVar.a > 0) {
                        if (j7aVar.b) {
                            arrayList.add(new o7a(8));
                        } else {
                            arrayList.add(new o7a(10));
                        }
                    } else {
                        arrayList.add(new o7a(5));
                    }
                }
            }
            if (t7aVar != null) {
                ArrayList arrayList2 = t7aVar.g;
                ArrayList arrayList3 = t7aVar.i;
                if (t7aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new o7a((o0d) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new o7a((s0d) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (t7aVar != null) {
                if (!t7aVar.e && !t7aVar.m) {
                    if (t7aVar.k) {
                        arrayList.add(new o7a(11));
                    } else {
                        j7a j7aVar2 = t7aVar.s;
                        if (t7aVar.b() < t7aVar.a && TextUtils.isEmpty(j7aVar2.c) && !j7aVar2.b) {
                            arrayList.add(new o7a(12));
                        }
                    }
                } else if (t7aVar.b() <= 0) {
                    arrayList.add(new o7a(6));
                } else {
                    arrayList.add(new o7a(4));
                }
            }
        }
        arrayList.add(new o7a(9));
        f();
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        String str;
        int i2;
        boolean z;
        int i3;
        int i4;
        boolean z2;
        int i5;
        int i6;
        boolean z3;
        String G;
        boolean z4;
        boolean z5;
        String i7;
        int i8;
        int i9;
        String M0;
        ks3 o;
        int i10;
        StringBuilder sb;
        StringBuilder sb2;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i11;
        int i12;
        int i13;
        boolean z10;
        boolean z11;
        int i14;
        String G2;
        float f = 1.0f;
        int i15 = 3;
        int i16 = -1;
        boolean z12 = true;
        int i17 = 0;
        switch (this.c) {
            case 0:
                View view = rc9Var.a;
                tt ttVar = (tt) this.e;
                ArrayList arrayList = ttVar.h;
                if (d(i) == 0) {
                    int i18 = i - ttVar.y;
                    rt rtVar = (rt) view;
                    szc szcVar = (szc) arrayList.get(i18);
                    if (i18 != arrayList.size() - 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    rtVar.b(szcVar, z);
                    w09 w09Var = rtVar.f;
                    boolean E0 = cw6.e0(tt.e0(ttVar)).E0(szcVar.set.id, true);
                    rtVar.a(E0, false, false);
                    bm6 bm6Var = ttVar.a;
                    if (E0) {
                        bm6Var.l(szcVar.set.id);
                        if (w09Var != null) {
                            w09Var.a(false, false);
                        }
                    } else {
                        if (bm6Var.h(szcVar.set.id) < 0) {
                            z12 = false;
                        }
                        if (w09Var != null) {
                            w09Var.a(z12, false);
                        }
                    }
                    rtVar.setOnCheckedChangeListener(new n(this, szcVar, (byte) 13));
                    return;
                } else if (d(i) == 2) {
                    hse hseVar = (hse) view;
                    if (i == ttVar.x) {
                        hseVar.setTopPadding(17);
                        hseVar.setBottomPadding(10);
                        if (ttVar.L == 5) {
                            i2 = 2131754088;
                            str = null;
                        } else {
                            str = null;
                            i2 = 2131754077;
                        }
                        hseVar.setText(rf6.M0(i2, str));
                        return;
                    }
                    hseVar.setTopPadding(10);
                    hseVar.setBottomPadding(17);
                    hseVar.setText(null);
                    return;
                } else {
                    return;
                }
            case 1:
                Context context = (Context) this.d;
                i72 i72Var = (i72) this.e;
                boolean z13 = i72Var.t0;
                lkf lkfVar = i72Var.b1;
                lkf lkfVar2 = i72Var.c1;
                wue wueVar = i72Var.c;
                boolean z14 = i72Var.M;
                int i19 = rc9Var.f;
                View view2 = rc9Var.a;
                if (i19 != 0) {
                    if (i19 != 6) {
                        if (i19 != 2) {
                            if (i19 != 3) {
                                if (i19 != 9) {
                                    if (i19 == 10) {
                                        gn8 gn8Var = (gn8) view2;
                                        gn8Var.setDivider(false);
                                        if (i == i72Var.Q0) {
                                            gn8Var.a(rf6.M0(2131746655, null), rf6.M0(2131746654, null), xo5.c, 2131231148, !i72Var.p0);
                                        } else {
                                            if (i == i72Var.U0) {
                                                gn8Var.a(rf6.M0(2131746680, null), rf6.M0(2131746679, null), xo5.f, 2131231145, i72Var.q0);
                                            } else if (i == i72Var.S0) {
                                                gn8Var.a(rf6.M0(2131746678, null), rf6.M0(2131746677, null), xo5.w, 2131231146, i72Var.j0);
                                            } else if (i == i72Var.R0) {
                                                gn8Var.a(rf6.M0(2131746682, null), rf6.M0(2131746681, null), xo5.s, 2131231142, i72Var.l0);
                                            } else if (i == i72Var.T0) {
                                                gn8Var.a(rf6.M0(2131746653, null), rf6.M0(2131746652, null), xo5.h, 2131231147, i72Var.k0);
                                            } else if (i == i72Var.V0) {
                                                gn8Var.a(rf6.M0(2131746657, null), rf6.M0(2131746656, null), xo5.n, 2131231143, i72Var.r0);
                                            } else if (i == lkfVar2.b) {
                                                gn8Var.a(rf6.M0(2131746668, null), rf6.M0(2131746667, null), xo5.e, 2131231135, lkfVar2.a);
                                            } else if (i == lkfVar.b) {
                                                gn8Var.a(rf6.M0(2131746660, null), rf6.M0(2131746659, null), xo5.d, 2131232175, lkfVar.a);
                                            } else if (i == i72Var.W0) {
                                                String M02 = rf6.M0(2131746666, null);
                                                String M03 = rf6.M0(2131746665, null);
                                                xo5 xo5Var = xo5.r;
                                                if (i72Var.m0 == 0 && i72Var.n0 == 0) {
                                                    z4 = false;
                                                } else {
                                                    z4 = true;
                                                }
                                                gn8Var.a(M02, M03, xo5Var, 2131231144, z4);
                                                gn8Var = gn8Var;
                                                if (i72Var.m0 == 0 && i72Var.n0 == 0) {
                                                    z5 = false;
                                                } else {
                                                    z5 = true;
                                                }
                                                gn8Var.setDivider(z5);
                                            }
                                            gn8Var = gn8Var;
                                        }
                                        if (i == i72Var.V0) {
                                            gn8Var.getCheckBox().a.a(z13, false);
                                            return;
                                        } else if (i == i72Var.R0) {
                                            Switch checkBox = gn8Var.getCheckBox();
                                            if (!i72Var.r0 && !i72Var.p0) {
                                                z12 = false;
                                            }
                                            checkBox.a.a(z12, false);
                                            return;
                                        } else {
                                            gn8Var.getCheckBox().a.a(false, false);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                view2.requestLayout();
                                return;
                            }
                            rre rreVar = (rre) view2;
                            if (i == i72Var.a1) {
                                String M04 = rf6.M0(2131746676, null);
                                ArrayList arrayList2 = i72Var.e1;
                                if (arrayList2.isEmpty()) {
                                    G = rf6.M0(2131745340, null);
                                    z3 = false;
                                } else {
                                    z3 = false;
                                    if (arrayList2.size() == 1) {
                                        G = rf6.i0(2131750439, (String) arrayList2.get(0));
                                    } else {
                                        G = rf6.G(arrayList2.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                }
                                rreVar.q(M04, G, z3, true);
                                return;
                            } else if (i == i72Var.X0) {
                                i72Var.i0(rreVar, false);
                                return;
                            } else {
                                rreVar.g(-1, ave.Rl);
                                Drawable drawable = context.getResources().getDrawable(2131232590);
                                Drawable drawable2 = context.getResources().getDrawable(2131232591);
                                int u0 = ave.u0(ave.H6, wueVar);
                                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                                drawable2.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.e7, wueVar), mode));
                                i72Var.D1 = drawable;
                                i72Var.E1 = drawable2;
                                in2 in2Var = new in2(drawable, drawable2);
                                if (z14) {
                                    i6 = 2131743479;
                                } else {
                                    i6 = 2131754464;
                                }
                                rreVar.p(rf6.M0(i6, null), in2Var, false);
                                rreVar.y = 20;
                                rreVar.s = 58;
                                return;
                            }
                        }
                        hse hseVar2 = (hse) view2;
                        hseVar2.setFixedSize(0);
                        new in2(new ColorDrawable(ave.u0(ave.U6, wueVar)), ave.Y0(context, 2131231239, ave.V6)).x = true;
                        if (i == i72Var.F0) {
                            hseVar2.setText(rf6.M0(2131754465, null));
                            return;
                        } else if (i == i72Var.M0) {
                            hseVar2.setFixedSize(12);
                            hseVar2.setText(null);
                            return;
                        } else {
                            int i20 = i72Var.b0 - i72Var.e0;
                            if (i20 <= 0) {
                                if (z14) {
                                    i5 = 2131743519;
                                } else {
                                    i5 = 2131754462;
                                }
                                hseVar2.setText(rf6.M0(i5, null));
                                return;
                            } else if (z14) {
                                hseVar2.setText(rf6.H(',', "TodoNewTaskInfo", i20));
                                return;
                            } else if (i == i72Var.Z0) {
                                hseVar2.setText(rf6.M0(2131746669, null));
                                return;
                            } else {
                                hseVar2.setText(rf6.a0(null, null, 2131754463, rf6.G(i20, "Option", new Object[0])));
                                return;
                            }
                        }
                    }
                    vre vreVar = (vre) view2;
                    if (i == i72Var.N0) {
                        String M05 = rf6.M0(2131743504, null);
                        boolean z15 = i72Var.u0;
                        if (i72Var.O0 != -1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        vreVar.f(M05, z15, z2);
                        vreVar.e(null, true);
                        return;
                    } else if (i == i72Var.O0) {
                        vreVar.f(rf6.M0(2131743503, null), i72Var.v0, false);
                        vreVar.e(null, true);
                        return;
                    } else if (i == i72Var.Y0) {
                        vreVar.f(rf6.M0(2131746670, null), i72Var.o0, false);
                        vreVar.e(null, true);
                        return;
                    } else {
                        return;
                    }
                }
                xi5 xi5Var = (xi5) view2;
                if (i == i72Var.A0) {
                    xi5Var.getTextView().setGravity(19);
                    if (z14) {
                        i4 = 2131743465;
                    } else {
                        i4 = 2131746696;
                    }
                    xi5Var.setText(rf6.M0(i4, null));
                    return;
                } else if (i == i72Var.D0) {
                    xi5Var.getTextView().setGravity(19);
                    xi5Var.setText(rf6.M0(2131754466, null));
                    return;
                } else {
                    TextView textView = xi5Var.getTextView();
                    if (rf6.a0) {
                        i15 = 5;
                    }
                    textView.setGravity(i15 | 16);
                    if (i == i72Var.H0) {
                        if (z13) {
                            xi5Var.setText(rf6.M0(2131745978, null));
                            return;
                        }
                        if (z14) {
                            i3 = 2131743483;
                        } else {
                            i3 = 2131754199;
                        }
                        xi5Var.setText(rf6.M0(i3, null));
                        return;
                    } else if (i == i72Var.L0) {
                        xi5Var.setText(rf6.M0(2131745018, null));
                        return;
                    } else {
                        return;
                    }
                }
            case 2:
                wa2 wa2Var = (wa2) this.e;
                boolean z16 = wa2Var.s;
                int i21 = rc9Var.f;
                View view3 = rc9Var.a;
                if (i21 != 0) {
                    if (i21 != 1) {
                        if (i21 == 2) {
                            kn6 kn6Var = (kn6) view3;
                            if (z16) {
                                if (wa2Var.h.linked_chat_id != 0) {
                                    int i22 = ave.j7;
                                    kn6Var.a(i22, i22);
                                    kn6Var.b(2131232343, 5, rf6.M0(2131751294, null), false);
                                    return;
                                }
                                kn6Var.a(ave.p6, ave.o6);
                                kn6Var.b(2131232190, 5, rf6.M0(2131751308, null), true);
                                return;
                            }
                            int i23 = ave.j7;
                            kn6Var.a(i23, i23);
                            kn6Var.b(2131232343, 5, rf6.M0(2131751296, null), false);
                            return;
                        }
                        return;
                    }
                    hse hseVar3 = (hse) view3;
                    if (i == wa2Var.P) {
                        hseVar3.setText(rf6.M0(2131752228, null));
                        return;
                    } else if (i == wa2Var.N) {
                        if (z16) {
                            hseVar3.setText(rf6.M0(2131751310, null));
                            return;
                        } else {
                            hseVar3.setText(rf6.M0(2131751306, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                nn6 nn6Var = (nn6) view3;
                nn6Var.setTag(Integer.valueOf(i));
                iqb iqbVar = (iqb) wa2Var.w.get(i - wa2Var.K);
                String K = gd2.K(false, iqbVar);
                if (TextUtils.isEmpty(K)) {
                    i7 = null;
                } else {
                    i7 = c50.i("@", K);
                }
                if (i == wa2Var.L - 1 && wa2Var.h.linked_chat_id == 0) {
                    z12 = false;
                }
                nn6Var.c(iqbVar, null, i7, z12);
                return;
            case 3:
                yw2 yw2Var = (yw2) rc9Var.a;
                szc szcVar2 = (szc) ((ArrayList) this.d).get(i);
                wf0 wf0Var = yw2Var.a;
                yw2Var.d = szcVar2;
                boolean z17 = szcVar2 instanceof xzc;
                kpa kpaVar = yw2Var.b;
                if (z17) {
                    kpaVar.l(rf6.M0(2131747863, null), false);
                    wf0Var.setImageResource(2131232059);
                    return;
                }
                kpaVar.l(szcVar2.set.title, false);
                TLRPC.Document document = szcVar2.cover;
                if (document != null) {
                    TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
                    ijb f2 = lr3.f(szcVar2.cover, ave.U6, 1.0f, yw2Var.c);
                    TLRPC.Document document2 = szcVar2.cover;
                    if (f2 != null) {
                        if (y != null) {
                            wf0Var.o(tq5.d(y, document2), null, "webp", f2, szcVar2);
                            return;
                        } else {
                            wf0Var.o(tq5.c(document2), null, "webp", f2, szcVar2);
                            return;
                        }
                    }
                    wf0Var.o(tq5.d(y, document2), null, "webp", null, szcVar2);
                    return;
                }
                wf0Var.k(null, null, null, null, null, 0);
                return;
            case 4:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) this.e;
                int i24 = dataAutoDownloadActivity.f;
                ks3 ks3Var = dataAutoDownloadActivity.K;
                int i25 = rc9Var.f;
                View view4 = rc9Var.a;
                if (i25 != 0) {
                    if (i25 != 2) {
                        if (i25 != 3) {
                            if (i25 != 4) {
                                if (i25 == 5) {
                                    hse hseVar4 = (hse) view4;
                                    if (i == dataAutoDownloadActivity.x) {
                                        hseVar4.setText(rf6.M0(2131753797, null));
                                        hseVar4.setFixedSize(0);
                                        hseVar4.setImportantForAccessibility(1);
                                        return;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i24 == 0) {
                                                hseVar4.setText(rf6.M0(2131753777, null));
                                            } else if (i24 == 1) {
                                                hseVar4.setText(rf6.M0(2131753772, null));
                                            } else if (i24 == 2) {
                                                hseVar4.setText(rf6.M0(2131753775, null));
                                            }
                                            hseVar4.setImportantForAccessibility(1);
                                            return;
                                        }
                                        hseVar4.setText(null);
                                        hseVar4.setFixedSize(12);
                                        hseVar4.setImportantForAccessibility(4);
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            }
                            iu7 iu7Var = (iu7) view4;
                            iu7Var.setDrawLine(true);
                            if (i == DataAutoDownloadActivity.i0(dataAutoDownloadActivity)) {
                                M0 = rf6.M0(2131753771, null);
                                i16 = 1;
                            } else if (i == DataAutoDownloadActivity.l0(dataAutoDownloadActivity)) {
                                M0 = rf6.M0(2131753760, null);
                                i16 = 4;
                            } else if (i == DataAutoDownloadActivity.j0(dataAutoDownloadActivity)) {
                                M0 = rf6.M0(2131753763, null);
                                iu7Var.setDrawLine(false);
                            } else {
                                M0 = rf6.M0(2131753792, null);
                                i16 = 8;
                            }
                            if (i24 == 0) {
                                o = ls3.q(DataAutoDownloadActivity.m0(dataAutoDownloadActivity)).n();
                            } else if (i24 == 1) {
                                o = ls3.q(DataAutoDownloadActivity.n0(dataAutoDownloadActivity)).p();
                            } else {
                                o = ls3.q(DataAutoDownloadActivity.o0(dataAutoDownloadActivity)).o();
                            }
                            long j = o.b[ls3.x(i16)];
                            StringBuilder sb3 = new StringBuilder();
                            if (i == DataAutoDownloadActivity.j0(dataAutoDownloadActivity)) {
                                if (o.e) {
                                    sb2 = new StringBuilder(rf6.a0("AutoDownloadOn", null, 2131753781, sb3.toString()));
                                    i10 = 1;
                                } else {
                                    sb2 = new StringBuilder(rf6.a0("AutoDownloadOff", null, 2131753782, sb3.toString()));
                                    i10 = 0;
                                }
                            } else {
                                int i26 = 0;
                                i10 = 0;
                                while (true) {
                                    int[] iArr = o.a;
                                    if (i26 < iArr.length) {
                                        if ((iArr[i26] & i16) != 0) {
                                            if (sb3.length() != 0) {
                                                sb3.append(", ");
                                            }
                                            if (i26 != 0) {
                                                if (i26 != 1) {
                                                    if (i26 != 2) {
                                                        if (i26 == 3) {
                                                            sb3.append(rf6.M0(2131753796, null));
                                                        }
                                                    } else {
                                                        sb3.append(rf6.M0(2131753789, null));
                                                    }
                                                } else {
                                                    sb3.append(rf6.M0(2131753768, null));
                                                }
                                            } else {
                                                sb3.append(rf6.M0(2131753795, null));
                                            }
                                            i10++;
                                        }
                                        i26++;
                                    } else {
                                        if (i10 == 4) {
                                            sb3.setLength(0);
                                            if (i == DataAutoDownloadActivity.i0(dataAutoDownloadActivity)) {
                                                sb3.append(rf6.M0(2131753780, null));
                                            } else {
                                                sb3.append(rf6.a0("AutoDownloadUpToOnAllChats", null, 2131753761, pm.j0(j, false, false)));
                                            }
                                        } else if (i10 == 0) {
                                            sb3.append(rf6.M0(2131753782, null));
                                        } else {
                                            if (i == DataAutoDownloadActivity.i0(dataAutoDownloadActivity)) {
                                                sb = new StringBuilder(rf6.a0("AutoDownloadOnFor", null, 2131753779, sb3.toString()));
                                            } else {
                                                sb = new StringBuilder(rf6.a0("AutoDownloadOnUpToFor", null, 2131753774, pm.j0(j, false, false), sb3.toString()));
                                            }
                                            sb2 = sb;
                                        }
                                        sb2 = sb3;
                                    }
                                }
                            }
                            if (dataAutoDownloadActivity.h) {
                                if (i10 != 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                iu7Var.setChecked(z8);
                            }
                            if (i10 != 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (i != DataAutoDownloadActivity.j0(dataAutoDownloadActivity)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            iu7Var.b(M0, sb2, 0, z6, 0, true, z7, false);
                            return;
                        }
                        dataAutoDownloadActivity.y0((fqa) view4);
                        return;
                    }
                    xi5 xi5Var2 = (xi5) view4;
                    if (i == dataAutoDownloadActivity.r) {
                        xi5Var2.setText(rf6.M0(2131753793, null));
                        return;
                    } else if (i == dataAutoDownloadActivity.w) {
                        xi5Var2.setText(rf6.M0(2131753762, null));
                        return;
                    } else {
                        return;
                    }
                }
                vre vreVar2 = (vre) view4;
                if (i == DataAutoDownloadActivity.e0(dataAutoDownloadActivity)) {
                    vreVar2.setDrawCheckRipple(true);
                    vreVar2.f(rf6.M0(2131753784, null), ks3Var.g, false);
                    if (ks3Var.g) {
                        i8 = ave.Z5;
                    } else {
                        i8 = ave.Y5;
                    }
                    vreVar2.setTag(Integer.valueOf(i8));
                    if (ks3Var.g) {
                        i9 = ave.Z5;
                    } else {
                        i9 = ave.Y5;
                    }
                    bwe.h(i9, null, vreVar2);
                    return;
                }
                return;
            case 5:
                G(rc9Var, i);
                return;
            case 6:
                oi4 oi4Var = (oi4) rc9Var.a;
                if (oi4Var.b != null) {
                    i16 = oi4Var.getId();
                }
                mi4 mi4Var = (mi4) ((qi4) this.e).h.get(i);
                oi4Var.b = mi4Var;
                oi4Var.e = i;
                oi4Var.setContentDescription(mi4Var.b);
                oi4Var.requestLayout();
                boolean z18 = oi4Var.n;
                mi4 mi4Var2 = oi4Var.b;
                if (mi4Var2 != null && mi4Var2.g) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z18 != z9) {
                    pn.release(oi4Var, oi4Var.r);
                    pn.release(oi4Var, oi4Var.S);
                    pn.release(oi4Var, oi4Var.U);
                    pn.release(oi4Var, oi4Var.W);
                    if (oi4Var.p0) {
                        int i27 = 26;
                        if (oi4Var.b.g) {
                            i11 = 26;
                        } else {
                            i11 = 0;
                        }
                        oi4Var.r = pn.update(i11, oi4Var, oi4Var.r, oi4Var.s);
                        if (oi4Var.b.g) {
                            i12 = 26;
                        } else {
                            i12 = 0;
                        }
                        oi4Var.S = pn.update(i12, oi4Var, oi4Var.S, oi4Var.T);
                        if (oi4Var.b.g) {
                            i13 = 26;
                        } else {
                            i13 = 0;
                        }
                        oi4Var.U = pn.update(i13, oi4Var, oi4Var.U, oi4Var.V);
                        if (!oi4Var.b.g) {
                            i27 = 0;
                        }
                        oi4Var.W = pn.update(i27, oi4Var, oi4Var.W, oi4Var.a0);
                    }
                    oi4Var.n = oi4Var.b.g;
                }
                if (i16 != oi4Var.getId()) {
                    if (!oi4Var.b.f) {
                        f = 0.0f;
                    }
                    oi4Var.o0 = f;
                    return;
                }
                return;
            case 7:
                hj4 hj4Var = (hj4) this.e;
                bj4 bj4Var = hj4Var.W;
                ArrayList arrayList3 = hj4Var.f;
                int i28 = rc9Var.f;
                View view5 = rc9Var.a;
                if (i28 == 0) {
                    xla xlaVar = (xla) view5;
                    xlaVar.setItemsCount(hj4Var.s);
                    if (i == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    xlaVar.setIsFirst(z11);
                    int i29 = 0;
                    while (true) {
                        byte b = hj4Var.s;
                        if (i29 < b) {
                            int i30 = (b * i) + i29;
                            if (i30 < arrayList3.size()) {
                                z77 z77Var = (z77) arrayList3.get(i30);
                                xlaVar.c(i29, arrayList3.indexOf(z77Var), z77Var);
                                if (hj4Var.s0.R()) {
                                    int j1 = z77Var.j1();
                                    bj4Var.a = z77.E0(z77Var.k);
                                    bj4Var.b = j1;
                                    xlaVar.b(i29, hj4Var.s0.g(bj4Var), true);
                                } else {
                                    xlaVar.b(i29, false, true);
                                }
                            } else {
                                xlaVar.c(i29, i30, null);
                            }
                            i29++;
                        } else {
                            xlaVar.requestLayout();
                            return;
                        }
                    }
                } else if (i28 == 3) {
                    hh3 hh3Var = (hh3) view5;
                    if (i != b() - 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    hh3Var.w2 = z10;
                    z77 z77Var2 = (z77) arrayList3.get(i);
                    if (hh3Var.getMessage() == null || hh3Var.getMessage().j1() != z77Var2.j1()) {
                        z12 = false;
                    }
                    hh3Var.R = hj4Var.t0;
                    hh3Var.b0(z77.E0(z77Var2.k), z77Var2, z77Var2.k.date, false, false);
                    if (hj4Var.s0.R()) {
                        int j12 = z77Var2.j1();
                        bj4Var.a = z77.E0(z77Var2.k);
                        bj4Var.b = j12;
                        hh3Var.a0(hj4Var.s0.g(bj4Var), z12);
                        return;
                    }
                    hh3Var.a0(false, z12);
                    return;
                } else if (i28 == 1) {
                    byte b2 = hj4Var.s;
                    ((zm4) view5).w = b2 - ((((int) Math.ceil(arrayList3.size() / hj4Var.s)) * b2) - arrayList3.size());
                    return;
                } else {
                    return;
                }
                break;
            case 8:
                H(rc9Var, i);
                return;
            case 9:
                View view6 = rc9Var.a;
                jn4 jn4Var = (jn4) ((rn4) this.e).I.get(i);
                int i31 = jn4Var.b;
                gp gpVar = jn4Var.f;
                String str2 = jn4Var.a;
                int F = qp8.F(i31);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            qn4 qn4Var = (qn4) view6;
                            qn4Var.f = str2.toString();
                            qn4Var.d = ((Float) gpVar.get(null)).floatValue();
                            qn4Var.b = jn4Var.d;
                            qn4Var.c = jn4Var.e;
                            qn4Var.e = gpVar;
                            qn4Var.invalidate();
                            return;
                        }
                        return;
                    }
                    xi5 xi5Var3 = (xi5) view6;
                    xi5Var3.setTextColor(ave.v0(null, ave.F6, false));
                    xi5Var3.setText(str2);
                    return;
                }
                me meVar = (me) view6;
                meVar.setTextColor(ave.v0(null, ave.d5, false));
                meVar.a(0, str2);
                return;
            case 10:
                I(rc9Var, i);
                return;
            case 11:
                J(rc9Var, i);
                return;
            case 12:
                K(rc9Var, i);
                return;
            case 13:
                L(rc9Var, i);
                return;
            case 14:
                M(rc9Var, i);
                return;
            case 15:
                N(rc9Var, i);
                return;
            case 16:
                O(rc9Var, i);
                return;
            case 17:
                P(rc9Var, i);
                return;
            case 18:
                se8 se8Var = (se8) rc9Var.a;
                ad8 ad8Var = (ad8) this.e;
                se8Var.setAlbumsCount(ad8Var.n);
                while (true) {
                    byte b3 = ad8Var.n;
                    if (i17 < b3) {
                        int i32 = (b3 * i) + i17;
                        if (i32 < ad8Var.d.size()) {
                            se8Var.a(i17, (ur6) ad8Var.d.get(i32));
                        } else {
                            se8Var.a(i17, null);
                        }
                        i17++;
                    } else {
                        se8Var.requestLayout();
                        return;
                    }
                }
            case 19:
                Q(rc9Var, i);
                return;
            case 20:
                R(rc9Var, i);
                return;
            case 21:
                S(rc9Var, i);
                return;
            case 22:
                T(rc9Var, i);
                return;
            case 23:
                U(rc9Var, i);
                return;
            case 24:
                V(rc9Var, i);
                return;
            case 25:
                W(rc9Var, i);
                return;
            case 26:
                X(rc9Var, i);
                return;
            case 27:
                Y(rc9Var, i);
                return;
            case 28:
                Z(rc9Var, i);
                return;
            default:
                int i33 = rc9Var.f;
                if (i33 != 0) {
                    if (i33 != 1) {
                        if (i33 != 2) {
                            if (i33 != 5) {
                                View view7 = rc9Var.a;
                                if (i33 != 6) {
                                    yca ycaVar = (yca) view7;
                                    SessionsActivity sessionsActivity = (SessionsActivity) this.e;
                                    if (i == sessionsActivity.y) {
                                        ykb ykbVar = sessionsActivity.h;
                                        if (ykbVar == null) {
                                            ?? tLObject = new TLObject();
                                            tLObject.flags = 1;
                                            tLObject.current = true;
                                            tLObject.platform = "Android";
                                            tLObject.device_model = Build.MANUFACTURER + " " + Build.MODEL;
                                            StringBuilder sb4 = new StringBuilder("SDK ");
                                            sb4.append(Build.VERSION.SDK_INT);
                                            tLObject.system_version = sb4.toString();
                                            tLObject.app_name = "Telegram Android";
                                            tLObject.app_version = "";
                                            try {
                                                PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                                                tLObject.app_version = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                                                boolean z19 = n21.a;
                                                StringBuilder sb5 = new StringBuilder();
                                                sb5.append(tLObject.app_version);
                                                sb5.append(" beta");
                                                tLObject.app_version = sb5.toString();
                                            } catch (Exception e) {
                                                qe4.g(e, true);
                                            }
                                            tLObject.country = "";
                                            tLObject.region = "";
                                            tLObject.ip = "";
                                            ykbVar = tLObject;
                                        }
                                        if (((SessionsActivity) this.e).d.isEmpty() && ((SessionsActivity) this.e).e.isEmpty() && ((SessionsActivity) this.e).T == -1) {
                                            z12 = false;
                                        }
                                        ycaVar.c(ykbVar, z12);
                                        return;
                                    }
                                    int i34 = sessionsActivity.N;
                                    if (i >= i34 && i < sessionsActivity.O) {
                                        TLObject tLObject2 = (TLObject) sessionsActivity.d.get(i - i34);
                                        if (i == ((SessionsActivity) this.e).O - 1) {
                                            z12 = false;
                                        }
                                        ycaVar.c(tLObject2, z12);
                                        return;
                                    }
                                    int i35 = sessionsActivity.P;
                                    if (i >= i35 && i < sessionsActivity.Q) {
                                        int i36 = i - i35;
                                        ArrayList arrayList4 = sessionsActivity.f;
                                        if (arrayList4 != null && i36 >= 0 && i36 < arrayList4.size()) {
                                            hub hubVar = (hub) ((SessionsActivity) this.e).f.get(i36);
                                            SessionsActivity sessionsActivity2 = (SessionsActivity) this.e;
                                            if (i == sessionsActivity2.Q - 1 || i == sessionsActivity2.O - 1) {
                                                z12 = false;
                                            }
                                            ycaVar.c(hubVar, z12);
                                            return;
                                        }
                                        return;
                                    }
                                    int i37 = sessionsActivity.J;
                                    if (i >= i37 && i < sessionsActivity.K) {
                                        TLObject tLObject3 = (TLObject) sessionsActivity.e.get(i - i37);
                                        if (i == ((SessionsActivity) this.e).K - 1) {
                                            z12 = false;
                                        }
                                        ycaVar.c(tLObject3, z12);
                                        return;
                                    }
                                    return;
                                }
                                pte pteVar = (pte) view7;
                                int i38 = ((SessionsActivity) this.e).s;
                                if (i38 > 30 && i38 <= 183) {
                                    G2 = rf6.G(i38 / 30, "Months", new Object[0]);
                                } else if (i38 == 365) {
                                    G2 = rf6.G(i38 / 365, "Years", new Object[0]);
                                } else {
                                    G2 = rf6.G(i38 / 7, "Weeks", new Object[0]);
                                }
                                pteVar.c(rf6.M0(2131748914, null), G2, true, false);
                                return;
                            }
                            return;
                        }
                        xi5 xi5Var4 = (xi5) rc9Var.a;
                        SessionsActivity sessionsActivity3 = (SessionsActivity) this.e;
                        if (i == sessionsActivity3.x) {
                            xi5Var4.setText(rf6.M0(2131751616, null));
                            return;
                        } else if (i == sessionsActivity3.M) {
                            if (!sessionsActivity3.w) {
                                xi5Var4.setText(rf6.M0(2131747298, null));
                                return;
                            } else {
                                xi5Var4.setText(rf6.M0(2131747295, null));
                                return;
                            }
                        } else if (i == sessionsActivity3.I) {
                            xi5Var4.setText(rf6.M0(2131748345, null));
                            return;
                        } else if (i == sessionsActivity3.W) {
                            xi5Var4.setText(rf6.M0(2131743619, null));
                            return;
                        } else {
                            return;
                        }
                    }
                    hse hseVar5 = (hse) rc9Var.a;
                    hseVar5.setFixedSize(0);
                    SessionsActivity sessionsActivity4 = (SessionsActivity) this.e;
                    if (i == sessionsActivity4.H) {
                        if (!sessionsActivity4.w) {
                            hseVar5.setText(rf6.M0(2131751997, null));
                            return;
                        } else {
                            hseVar5.setText(rf6.M0(2131751996, null));
                            return;
                        }
                    } else if (i == sessionsActivity4.R) {
                        if (!sessionsActivity4.w) {
                            if (sessionsActivity4.d.isEmpty()) {
                                hseVar5.setText("");
                                return;
                            } else {
                                hseVar5.setText(rf6.M0(2131745077, null));
                                return;
                            }
                        }
                        hseVar5.setText(rf6.M0(2131743616, null));
                        return;
                    } else if (i == sessionsActivity4.L) {
                        hseVar5.setText(rf6.M0(2131748344, null));
                        return;
                    } else if (i == sessionsActivity4.U || i == sessionsActivity4.X || i == sessionsActivity4.S) {
                        hseVar5.setText("");
                        hseVar5.setFixedSize(12);
                        return;
                    } else {
                        return;
                    }
                }
                rre rreVar2 = (rre) rc9Var.a;
                i14 = ((SessionsActivity) this.e).terminateAllSessionsRow;
                if (i == i14) {
                    int i39 = ave.j7;
                    rreVar2.g(i39, i39);
                    rreVar2.setTag(Integer.valueOf(i39));
                    if (!((SessionsActivity) this.e).w) {
                        rreVar2.o(2131232083, rf6.M0(2131743621, null), false);
                        return;
                    } else {
                        rreVar2.o(2131232083, rf6.M0(2131743620, null), false);
                        return;
                    }
                } else if (i == ((SessionsActivity) this.e).T) {
                    int i40 = ave.k6;
                    rreVar2.g(i40, i40);
                    rreVar2.setTag(Integer.valueOf(i40));
                    rreVar2.o(2131232335, rf6.M0(2131753848, null), !((SessionsActivity) this.e).d.isEmpty());
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void w(rc9 rc9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 26:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i2 = rc9Var.f;
                View view = rc9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    g29 g29Var = (g29) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != g29Var.h) {
                        g29Var.h = contains;
                        g29Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        g29Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (rc9Var.f == 3 && list.contains(0)) {
                    vre vreVar = (vre) view;
                    if (i == ProxyListActivity.f0(proxyListActivity)) {
                        vreVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        vreVar.setChecked(oia.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(rc9Var, i);
                    return;
                }
            default:
                super.w(rc9Var, i, list);
                return;
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        g72 xi5Var;
        FrameLayout nn6Var;
        iqb iqbVar;
        fqa fqaVar;
        View igaVar;
        qa5 qa5Var;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        int i2;
        FrameLayout frameLayout3;
        boolean z;
        View tg5Var;
        View view;
        pte pteVar;
        int i3;
        xi5 xi5Var2;
        int i4;
        View xi5Var3;
        wue wueVar;
        wue wueVar2;
        wue wueVar3;
        wue wueVar4;
        wue wueVar5;
        View vreVar;
        View pteVar2;
        FrameLayout frameLayout4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f;
        int i13;
        float f2;
        int i14;
        float f3;
        int i15;
        int i16;
        float f4;
        float f5;
        int i17;
        float f6;
        int i18;
        int i19;
        int i20;
        int i21;
        byte b = this.c;
        int i22 = 21;
        int i23 = 5;
        Object obj = this.e;
        int i24 = 0;
        View view2 = null;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            view2 = new hse(context);
                        }
                    } else {
                        view2 = new fe6(context);
                    }
                } else {
                    rt rtVar = new rt(context, true);
                    bwe.h(ave.X5, null, rtVar);
                    view2 = rtVar;
                }
                view2.setLayoutParams(new dc9(-1, -2));
                return new rc9(view2);
            case 1:
                Context context2 = (Context) obj2;
                i72 i72Var = (i72) obj;
                boolean z2 = i72Var.M;
                wue wueVar6 = i72Var.c;
                switch (i) {
                    case 0:
                        xi5Var = new xi5((Context) obj2, ave.F6, 21, 15, false, i72Var.c);
                        break;
                    case 1:
                        View igaVar2 = new iga(context2, (dd8) null);
                        new in2(new ColorDrawable(ave.u0(ave.U6, wueVar6)), ave.Y0(context2, 2131231238, ave.V6)).x = true;
                        xi5Var = igaVar2;
                        break;
                    case 2:
                        xi5Var = new hse(context2, wueVar6);
                        break;
                    case 3:
                        xi5Var = new rre(context2, wueVar6);
                        break;
                    case 4:
                    case 11:
                        d72 d72Var = new d72(this, (Context) obj2, i72Var.a0 ? 1 : 0, i72Var.c, i);
                        if (i == 11 && !z2) {
                            d72Var.setTextRight(98);
                            d72Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final st b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view3) {
                                    byte b2 = r2;
                                    st stVar = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((i72) stVar.e).s0(-2);
                                            return;
                                        case 1:
                                            ((i72) stVar.e).s0(-3);
                                            return;
                                        default:
                                            ((i72) stVar.e).l0(view3, (in8) view3.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        d72Var.e();
                        d72Var.setIconsColor(ave.i7);
                        d72Var.d(new e72(this, d72Var, i));
                        xi5Var = d72Var;
                        break;
                    case 5:
                    default:
                        g72 g72Var = new g72(this, (Context) obj2, i72Var.a0 ? 1 : 0, new View.OnClickListener(this) {
                            public final st b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view3) {
                                byte b2 = r2;
                                st stVar = this.b;
                                switch (b2) {
                                    case 0:
                                        ((i72) stVar.e).s0(-2);
                                        return;
                                    case 1:
                                        ((i72) stVar.e).s0(-3);
                                        return;
                                    default:
                                        ((i72) stVar.e).l0(view3, (in8) view3.getParent(), true);
                                        return;
                                }
                            }
                        }, i72Var.c);
                        if (!z2) {
                            g72Var.setTextRight(140);
                            g72Var.b().setOnClickListener(new sc1(this, g72Var, (byte) 11));
                        }
                        int i25 = ave.i7;
                        g72Var.setIconsColor(i25);
                        xg2 xg2Var = g72Var.r;
                        if (xg2Var != null) {
                            xg2Var.getCheckBoxBase().i(pm.M(6.0f));
                            CheckBoxBase checkBoxBase = xg2Var.getCheckBoxBase();
                            float f7 = g72Var.a.e;
                            if (checkBoxBase.w != f7) {
                                checkBoxBase.w = f7;
                                checkBoxBase.b();
                            }
                        }
                        g72Var.getCheckBox().b(-1, i25, ave.e7);
                        g72Var.d(new m00(this, g72Var, (byte) 2));
                        g72Var.setShowNextButton(true);
                        EditTextBoldCursor textView = g72Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new bh(this, g72Var, (byte) 2));
                        textView.setOnKeyListener(new z6(g72Var, (byte) 2));
                        xi5Var = g72Var;
                        break;
                    case 6:
                        xi5Var = new vre(context2, wueVar6);
                        break;
                    case 7:
                        f72 f72Var = new f72(this, context2, i72Var.a0 ? 1 : 0);
                        f72Var.e();
                        if (!z2) {
                            f72Var.setTextRight(98);
                            f72Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final st b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view3) {
                                    byte b2 = r2;
                                    st stVar = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((i72) stVar.e).s0(-2);
                                            return;
                                        case 1:
                                            ((i72) stVar.e).s0(-3);
                                            return;
                                        default:
                                            ((i72) stVar.e).l0(view3, (in8) view3.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        f72Var.setIconsColor(ave.i7);
                        f72Var.d(new m00(this, f72Var, (byte) 1));
                        xi5Var = f72Var;
                        break;
                    case 8:
                        View b72Var = new b72(context2, (byte) 0);
                        b72Var.setTag(-33024);
                        xi5Var = b72Var;
                        break;
                    case 9:
                        View wbVar = new wb((byte) 7, context2, this);
                        wbVar.setTag(-33024);
                        xi5Var = wbVar;
                        break;
                    case 10:
                        gn8 gn8Var = new gn8(context2, wueVar6);
                        gn8Var.getCheckBox().setIcon(2131232544);
                        xi5Var = gn8Var;
                        break;
                }
                return zo6.j(xi5Var, xi5Var, -1, -2);
            case 2:
                wa2 wa2Var = (wa2) obj;
                boolean z3 = wa2Var.s;
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                FrameLayout c6Var = new c6(context3, (byte) 7);
                                ?? linearLayout = new LinearLayout(context3);
                                linearLayout.c = zhf.w0;
                                linearLayout.setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
                                linearLayout.setOrientation(1);
                                wf0 wf0Var = new wf0(context3);
                                linearLayout.a = wf0Var;
                                ke6 ke6Var = new ke6(wf0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", pm.M(104.0f), pm.M(104.0f));
                                linearLayout.b = ke6Var;
                                wf0Var.setImageDrawable(ke6Var);
                                linearLayout.addView(wf0Var, g2i.t(104, 104, 49, 0, 2, 0, 0));
                                c6Var.addView((View) linearLayout, g2i.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                                TextView textView2 = new TextView(context3);
                                bwe.X(textView2, ave.a9, null);
                                textView2.setTextSize(1, 14.0f);
                                textView2.setGravity(17);
                                if (z3) {
                                    lqb lqbVar = wa2Var.h;
                                    if (lqbVar != null && lqbVar.linked_chat_id != 0) {
                                        iqb O0 = wa2Var.getMessagesController().O0(Long.valueOf(wa2Var.h.linked_chat_id));
                                        if (O0 != null) {
                                            dd8.p("DiscussionChannelGroupSetHelp2", null, 2131751311, new Object[]{O0.title}, textView2);
                                        }
                                    } else {
                                        textView2.setText(rf6.M0(2131751309, null));
                                    }
                                } else {
                                    iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(wa2Var.h.linked_chat_id));
                                    if (O02 != null) {
                                        dd8.p("DiscussionGroupHelp", null, 2131751307, new Object[]{O02.title}, textView2);
                                    }
                                }
                                c6Var.addView(textView2, g2i.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                                c6Var.setTag(-33024);
                                nn6Var = c6Var;
                            } else {
                                if (z3) {
                                    iqbVar = (iqb) wa2Var.w.get(0);
                                } else {
                                    iqbVar = wa2Var.f;
                                }
                                iqb iqbVar2 = iqbVar;
                                ?? ea2Var = new ea2(this, context3, iqbVar2, iqbVar2, (byte) 1);
                                wa2Var.H = ea2Var;
                                nn6Var = ea2Var;
                            }
                        } else {
                            nn6Var = new kn6(context3, null);
                        }
                    } else {
                        nn6Var = new hse(context3);
                    }
                } else {
                    nn6Var = new nn6(6, 2, null, (Context) obj2, false);
                }
                return new rc9(nn6Var);
            case 3:
                yw2 yw2Var = new yw2(viewGroup.getContext(), ((zw2) obj).c0);
                yw2Var.setLayoutParams(new dc9(-2, pm.M(48.0f)));
                return new rc9(yw2Var);
            case 4:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    fqaVar = new hse(context4);
                                } else {
                                    fqaVar = new iu7(context4);
                                }
                            } else {
                                fqa fqaVar2 = new fqa(context4, null);
                                fqaVar2.setCallback(new mm2(this, (byte) 15));
                                fqaVar = fqaVar2;
                            }
                        } else {
                            fqaVar = new xi5(context4);
                        }
                    } else {
                        fqaVar = new iga(context4, (dd8) null);
                    }
                } else {
                    vre vreVar2 = new vre(context4);
                    vreVar2.d(ave.a6, ave.I6, ave.J6, ave.K6, ave.L6);
                    vreVar2.setTypeface(pm.o());
                    vreVar2.setHeight(56);
                    fqaVar = vreVar2;
                }
                return zo6.j(fqaVar, fqaVar, -1, -2);
            case 5:
                Context context5 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        igaVar = new rre(context5);
                                    } else {
                                        igaVar = new iu7(context5);
                                    }
                                } else {
                                    igaVar = new hse(context5);
                                }
                            } else {
                                igaVar = new vre(context5);
                            }
                        } else {
                            igaVar = new xi5(context5, 22);
                        }
                    } else {
                        igaVar = new pte(context5);
                    }
                } else {
                    igaVar = new iga(context5, (dd8) null);
                }
                return zo6.j(igaVar, igaVar, -1, -2);
            case 6:
                return new rc9(new oi4((qi4) obj, (Context) obj2));
            case 7:
                Context context6 = (Context) obj2;
                if (i != 0) {
                    if (i != 2) {
                        ?? xi4Var = new xi4((byte) 1, context6, this);
                        xi4Var.setIsSingleCell(true);
                        xi4Var.setViewType(2);
                        qa5Var = xi4Var;
                    } else {
                        qa5 qa5Var2 = new qa5(context6, null);
                        qa5Var2.setBackgroundColor(ave.v0(null, ave.Y6, false) & (-218103809));
                        qa5Var = qa5Var2;
                    }
                } else {
                    ?? frameLayout5 = new FrameLayout(context6);
                    Paint paint = new Paint();
                    frameLayout5.n = paint;
                    frameLayout5.s = zhf.w0;
                    frameLayout5.r = true;
                    paint.setColor(ave.v0(null, ave.ui, false));
                    frameLayout5.b = new z77[6];
                    frameLayout5.a = new ula[6];
                    frameLayout5.c = new int[6];
                    while (i24 < 6) {
                        frameLayout5.a[i24] = new ula(frameLayout5, context6);
                        frameLayout5.addView(frameLayout5.a[i24]);
                        frameLayout5.a[i24].setVisibility(4);
                        frameLayout5.a[i24].setTag(Integer.valueOf(i24));
                        frameLayout5.a[i24].setOnClickListener(new nea(frameLayout5, (byte) 4));
                        frameLayout5.a[i24].setOnLongClickListener(new lu(frameLayout5, (byte) 18));
                        i24++;
                    }
                    frameLayout5.setDelegate(new bn3(this, (byte) 4));
                    qa5Var = frameLayout5;
                }
                return zo6.j(qa5Var, qa5Var, -1, -2);
            case 8:
                my0 my0Var = new my0(0, null, (Activity) obj2);
                my0Var.setBackground(null);
                my0Var.setLayoutParams(new dc9(-1, -2));
                return new rc9(my0Var);
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = qp8.F(qp8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new me(launchActivity, null);
                    } else {
                        ?? frameLayout6 = new FrameLayout(launchActivity);
                        frameLayout6.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout6.h = textPaint;
                        textPaint.setTextSize(pm.M(16.0f));
                        v2a v2aVar = new v2a(launchActivity);
                        frameLayout6.a = v2aVar;
                        v2aVar.setReportChanges(true);
                        v2aVar.setDelegate(new b93((Object) frameLayout6));
                        v2aVar.setImportantForAccessibility(2);
                        frameLayout6.addView(v2aVar, g2i.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout6;
                    }
                } else {
                    frameLayout = new xi5(launchActivity);
                }
                frameLayout.setLayoutParams(new dc9(-1, -2));
                return new rc9(frameLayout);
            case 10:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        ?? frameLayout7 = new FrameLayout(context7);
                        TextView textView3 = new TextView(context7);
                        frameLayout7.a = textView3;
                        bwe.X(textView3, ave.A6, null);
                        textView3.setTextSize(1, 16.0f);
                        if (rf6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        textView3.setGravity(i2 | 16);
                        if (!rf6.a0) {
                            i23 = 3;
                        }
                        frameLayout7.addView(textView3, g2i.d(-1, -2.0f, i23 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                        bwe.h(ave.X5, null, frameLayout7);
                        frameLayout2 = frameLayout7;
                    } else {
                        frameLayout2 = new hse(context7);
                    }
                } else {
                    FrameLayout pteVar3 = new pte(context7);
                    bwe.h(ave.X5, null, pteVar3);
                    frameLayout2 = pteVar3;
                }
                return new rc9(frameLayout2);
            case 11:
                ch5 ch5Var = (ch5) obj;
                Context context8 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 5) {
                            FrameLayout xi5Var4 = new xi5(context8);
                            bwe.h(ave.X5, null, xi5Var4);
                            frameLayout3 = xi5Var4;
                        } else {
                            ?? ah5Var = new ah5(ch5Var, context8);
                            ch5Var.S = ah5Var;
                            frameLayout3 = ah5Var;
                        }
                    } else {
                        frameLayout3 = new hse(context8);
                    }
                } else {
                    FrameLayout j6bVar = new j6b(context8, 3);
                    bwe.h(ave.X5, null, j6bVar);
                    frameLayout3 = j6bVar;
                }
                frameLayout3.setLayoutParams(new dc9(-1, -2));
                return new rc9(frameLayout3);
            case 12:
                int i26 = ((oz5) obj).u1;
                if (i26 == 0) {
                    tg5Var = new eia(2, null, (Context) obj2);
                    tg5Var.setLayoutParams(new dc9(pm.M(80.0f), pm.M(100.0f)));
                } else {
                    Context context9 = (Context) obj2;
                    if (i26 == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tg5Var = new tg5(2, 0, null, context9, false, z);
                }
                return new rc9(tg5Var);
            case 13:
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                view = new hse(context10);
                            } else {
                                View pteVar4 = new pte(context10);
                                bwe.h(ave.X5, null, pteVar4);
                                view = pteVar4;
                            }
                        } else {
                            view = new iga(context10, (dd8) null);
                        }
                    } else {
                        ?? cseVar = new cse(context10);
                        cseVar.setMultilineDetail(true);
                        bwe.h(ave.X5, null, cseVar);
                        view = cseVar;
                    }
                } else {
                    View xi5Var5 = new xi5(context10);
                    bwe.h(ave.X5, null, xi5Var5);
                    view = xi5Var5;
                }
                return zo6.j(view, view, -1, -2);
            case 14:
                zn6 zn6Var = (zn6) obj;
                Context context11 = (Context) obj2;
                switch (i) {
                    case 1:
                        pteVar = new xi5(context11, 23);
                        break;
                    case 2:
                        ?? w86Var = new w86((Context) obj2, zn6Var, null, true, zn6Var.h);
                        w86Var.setPermanent(true);
                        w86Var.setDelegate(new nw3(this, w86Var, false, (byte) 15));
                        pteVar = w86Var;
                        break;
                    case 3:
                        pteVar = new n23(64, zn6.e0(zn6Var), context11);
                        break;
                    case 4:
                        pteVar = new iga(context11, (dd8) null);
                        break;
                    case 5:
                        pteVar = new yn6(zn6Var, context11);
                        break;
                    case 6:
                        zm4 zm4Var = new zm4(context11, null);
                        zm4Var.setIsSingleCell(true);
                        zm4Var.setViewType(9);
                        zm4Var.x = false;
                        pteVar = zm4Var;
                        break;
                    case 7:
                        pteVar = new iga(context11, (dd8) null);
                        break;
                    case 8:
                        pte pteVar5 = new pte(context11);
                        pteVar5.b(rf6.M0(2131751498, null), false);
                        bwe.X(pteVar5.getTextView(), ave.j7, null);
                        pteVar = pteVar5;
                        break;
                    case 9:
                        pteVar = new hse(context11);
                        break;
                    case 10:
                        pteVar = new nn6(8, 6, null, (Context) obj2, false);
                        break;
                    case 11:
                        pteVar = new hse(context11, zn6.f0(zn6Var));
                        break;
                    default:
                        FrameLayout c6Var2 = new c6(context11, (byte) 24);
                        c6Var2.addView(new vn6(context11), g2i.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView4 = new TextView(context11);
                        bwe.X(textView4, ave.a9, null);
                        textView4.setTextSize(1, 14.0f);
                        textView4.setGravity(17);
                        if (zn6Var.h) {
                            i3 = 2131746403;
                        } else {
                            i3 = 2131746404;
                        }
                        textView4.setText(rf6.M0(i3, null));
                        c6Var2.addView(textView4, g2i.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        c6Var2.setTag(-33024);
                        pteVar = c6Var2;
                        break;
                }
                return zo6.j(pteVar, pteVar, -1, -2);
            case 15:
                Context context12 = (Context) obj2;
                da7 da7Var = (da7) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            xi5Var2 = new fe6(context12, pm.M(40.0f), pm.M(120.0f));
                                        }
                                    } else {
                                        View b44Var = new b44(context12, 16);
                                        b44Var.setLayoutParams(new dc9(-1, 16));
                                        xi5Var2 = b44Var;
                                    }
                                } else {
                                    View ca7Var = new ca7(da7Var, context12);
                                    ca7Var.setLayoutParams(new dc9(-1, -2));
                                    xi5Var2 = ca7Var;
                                }
                            }
                            Context context13 = (Context) obj2;
                            if (i == 4) {
                                i4 = 1;
                            } else {
                                i4 = 2;
                            }
                            gh0 gh0Var = new gh0(da7Var.getResourceProvider());
                            da7Var.g0 = gh0Var;
                            xi5Var2 = new ba7(this, context13, i4, gh0Var, da7Var.getResourceProvider());
                        } else {
                            xi5 xi5Var6 = new xi5((Context) obj2, ave.A6, 16, 11, false, da7Var.getResourceProvider());
                            xi5Var6.setHeight(43);
                            xi5Var2 = xi5Var6;
                        }
                    } else {
                        da7Var.getResourceProvider();
                        xi5Var2 = new iga(context12, (dd8) null);
                    }
                } else {
                    nn6 nn6Var2 = new nn6(6, 2, da7Var.getResourceProvider(), (Context) obj2, false);
                    nn6Var2.setDividerColor(ave.X6);
                    xi5Var2 = nn6Var2;
                }
                return new rc9(xi5Var2);
            case 16:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context14 = (Context) obj2;
                if (i == 0) {
                    wueVar = ((e) notificationsSettingsActivity).resourceProvider;
                    xi5Var3 = new xi5(context14, wueVar);
                } else if (i == 1) {
                    wueVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    xi5Var3 = new vre(context14, wueVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        wueVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        xi5Var3 = new iu7(21, 64, wueVar3, (Context) obj2, true);
                    } else if (i != 4) {
                        if (i != 5) {
                            wueVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            xi5Var3 = new hse(context14, wueVar5);
                        } else {
                            wueVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            xi5Var3 = new pte(0, wueVar4, context14);
                        }
                    } else {
                        xi5Var3 = new iga(context14, (dd8) null);
                    }
                } else {
                    xi5Var3 = new cse(context14);
                }
                return new rc9(xi5Var3);
            case 17:
                Context context15 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                vreVar = new hse(context15);
                            } else {
                                vreVar = new t48(context15);
                                vreVar.setTag(-33024);
                            }
                        } else {
                            vreVar = new xi5(context15);
                        }
                    } else {
                        vreVar = new pte(context15);
                    }
                } else {
                    vreVar = new vre(context15);
                }
                return new rc9(vreVar);
            case 18:
                Context context16 = (Context) obj2;
                ?? frameLayout8 = new FrameLayout(context16);
                frameLayout8.e = new Paint();
                frameLayout8.b = new ur6[4];
                frameLayout8.a = new qe8[4];
                while (i24 < 4) {
                    frameLayout8.a[i24] = new qe8((se8) frameLayout8, context16);
                    frameLayout8.addView(frameLayout8.a[i24]);
                    frameLayout8.a[i24].setVisibility(4);
                    frameLayout8.a[i24].setTag(Integer.valueOf(i24));
                    frameLayout8.a[i24].setOnClickListener(new ln6(frameLayout8, (byte) 21));
                    i24++;
                }
                frameLayout8.setDelegate(new kv7(this, (byte) 13));
                return new rc9(frameLayout8);
            case 19:
                return a0(viewGroup, i);
            case 20:
                return b0(viewGroup, i);
            case 21:
                return c0(viewGroup, i);
            case 22:
                return d0(viewGroup, i);
            case 23:
                yq8 yq8Var = new yq8(this, (Context) obj2);
                yq8Var.setCirclePaintProvider(new ga8(this, yq8Var, (byte) 13));
                return new rc9(yq8Var);
            case 24:
                Context context17 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                if (i != 5) {
                                    pteVar2 = new vre(context17);
                                } else {
                                    pteVar2 = new rre(context17);
                                }
                            } else {
                                pteVar2 = new iga(context17, (dd8) null);
                            }
                        } else {
                            pteVar2 = new xi5(context17);
                        }
                    } else {
                        pteVar2 = new hse(context17);
                    }
                } else {
                    pteVar2 = new pte(context17);
                }
                return new rc9(pteVar2);
            case 25:
                return e0(viewGroup, i);
            case 26:
                return f0(viewGroup, i);
            case 27:
                return g0(viewGroup, i);
            case 28:
                return h0(viewGroup, i);
            default:
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                Context context18 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 5) {
                                if (i != 6) {
                                    boolean z4 = sessionsActivity.w;
                                    ?? frameLayout9 = new FrameLayout(context18);
                                    frameLayout9.s = new un((View) frameLayout9);
                                    frameLayout9.x = zhf.w0;
                                    LinearLayout linearLayout2 = new LinearLayout(context18);
                                    frameLayout9.w = linearLayout2;
                                    linearLayout2.setOrientation(0);
                                    linearLayout2.setWeightSum(1.0f);
                                    frameLayout9.a = z4;
                                    int i27 = 72;
                                    if (z4) {
                                        boolean z5 = rf6.a0;
                                        if (z5) {
                                            i18 = 5;
                                        } else {
                                            i18 = 3;
                                        }
                                        int i28 = i18 | 48;
                                        int i29 = 49;
                                        if (z5) {
                                            i19 = 15;
                                        } else {
                                            i19 = 49;
                                        }
                                        float f8 = i19;
                                        if (!z5) {
                                            i29 = 15;
                                        }
                                        frameLayout9.addView(linearLayout2, g2i.d(-1, 30.0f, i28, f8, 11.0f, i29, 0.0f));
                                        nd0 nd0Var = new nd0((wue) null);
                                        frameLayout9.n = nd0Var;
                                        nd0Var.s(pm.M(10.0f));
                                        wf0 wf0Var2 = new wf0(context18);
                                        frameLayout9.h = wf0Var2;
                                        wf0Var2.setRoundRadius(pm.M(10.0f));
                                        boolean z6 = rf6.a0;
                                        if (z6) {
                                            i20 = 5;
                                        } else {
                                            i20 = 3;
                                        }
                                        int i30 = i20 | 48;
                                        if (z6) {
                                            i21 = 0;
                                        } else {
                                            i21 = 21;
                                        }
                                        float f9 = i21;
                                        if (z6) {
                                            i24 = 21;
                                        }
                                        frameLayout9.addView(wf0Var2, g2i.d(20, 20.0f, i30, f9, 13.0f, i24, 0.0f));
                                    } else {
                                        wf0 wf0Var3 = new wf0(context18);
                                        frameLayout9.f = wf0Var3;
                                        wf0Var3.setRoundRadius(pm.M(10.0f));
                                        boolean z7 = rf6.a0;
                                        if (z7) {
                                            i5 = 5;
                                        } else {
                                            i5 = 3;
                                        }
                                        int i31 = i5 | 48;
                                        if (z7) {
                                            i6 = 0;
                                        } else {
                                            i6 = 16;
                                        }
                                        float f10 = i6;
                                        if (z7) {
                                            i7 = 16;
                                        } else {
                                            i7 = 0;
                                        }
                                        frameLayout9.addView(wf0Var3, g2i.d(42, 42.0f, i31, f10, 9.0f, i7, 0.0f));
                                        frameLayout9.n = new nd0((wue) null);
                                        wf0 wf0Var4 = new wf0(context18);
                                        frameLayout9.h = wf0Var4;
                                        wf0Var4.setRoundRadius(pm.M(10.0f));
                                        boolean z8 = rf6.a0;
                                        if (z8) {
                                            i8 = 5;
                                        } else {
                                            i8 = 3;
                                        }
                                        int i32 = i8 | 48;
                                        if (z8) {
                                            i9 = 0;
                                        } else {
                                            i9 = 16;
                                        }
                                        float f11 = i9;
                                        if (z8) {
                                            i24 = 16;
                                        }
                                        frameLayout9.addView(wf0Var4, g2i.d(42, 42.0f, i32, f11, 9.0f, i24, 0.0f));
                                        boolean z9 = rf6.a0;
                                        if (z9) {
                                            i10 = 5;
                                        } else {
                                            i10 = 3;
                                        }
                                        int i33 = i10 | 48;
                                        if (z9) {
                                            i11 = 15;
                                        } else {
                                            i11 = 72;
                                        }
                                        float f12 = i11;
                                        if (z9) {
                                            i12 = 72;
                                        } else {
                                            i12 = 15;
                                        }
                                        frameLayout9.addView(linearLayout2, g2i.d(-1, 30.0f, i33, f12, 6.333f, i12, 0.0f));
                                    }
                                    TextView textView5 = new TextView(context18);
                                    frameLayout9.b = textView5;
                                    int i34 = ave.A6;
                                    bwe.X(textView5, i34, null);
                                    if (!z4) {
                                        f = 15.0f;
                                    } else {
                                        f = 16.0f;
                                    }
                                    textView5.setTextSize(1, f);
                                    textView5.setLines(1);
                                    textView5.setTypeface(pm.o());
                                    textView5.setMaxLines(1);
                                    textView5.setSingleLine(true);
                                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                    textView5.setEllipsize(truncateAt);
                                    if (rf6.a0) {
                                        i13 = 5;
                                    } else {
                                        i13 = 3;
                                    }
                                    textView5.setGravity(i13 | 48);
                                    TextView textView6 = new TextView(context18);
                                    frameLayout9.c = textView6;
                                    if (!z4) {
                                        f2 = 12.0f;
                                    } else {
                                        f2 = 13.0f;
                                    }
                                    textView6.setTextSize(1, f2);
                                    if (rf6.a0) {
                                        i14 = 3;
                                    } else {
                                        i14 = 5;
                                    }
                                    textView6.setGravity(i14 | 48);
                                    if (rf6.a0) {
                                        linearLayout2.addView(textView6, g2i.t(-2, -1, 51, 0, 2, 0, 0));
                                        linearLayout2.addView(textView5, g2i.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
                                    } else {
                                        linearLayout2.addView(textView5, g2i.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                                        linearLayout2.addView(textView6, g2i.t(-2, -1, 53, 0, 2, 0, 0));
                                    }
                                    if (rf6.a0) {
                                        if (z4) {
                                            i27 = 21;
                                        }
                                    } else {
                                        if (z4) {
                                            i27 = 21;
                                        }
                                        i22 = i27;
                                        i27 = 21;
                                    }
                                    TextView textView7 = new TextView(context18);
                                    frameLayout9.d = textView7;
                                    bwe.X(textView7, i34, null);
                                    if (!z4) {
                                        f3 = 13.0f;
                                    } else {
                                        f3 = 14.0f;
                                    }
                                    qp8.x(textView7, 1, f3, 1, 1);
                                    textView7.setSingleLine(true);
                                    textView7.setEllipsize(truncateAt);
                                    if (rf6.a0) {
                                        i15 = 5;
                                    } else {
                                        i15 = 3;
                                    }
                                    textView7.setGravity(i15 | 48);
                                    if (rf6.a0) {
                                        i16 = 5;
                                    } else {
                                        i16 = 3;
                                    }
                                    int i35 = i16 | 48;
                                    float f13 = i22;
                                    if (!z4) {
                                        f4 = 28.0f;
                                    } else {
                                        f4 = 36.0f;
                                    }
                                    float f14 = i27;
                                    frameLayout9.addView(textView7, g2i.d(-1, -2.0f, i35, f13, f4, f14, 0.0f));
                                    TextView textView8 = new TextView(context18);
                                    frameLayout9.e = textView8;
                                    bwe.X(textView8, ave.u6, null);
                                    if (!z4) {
                                        f5 = 13.0f;
                                    } else {
                                        f5 = 14.0f;
                                    }
                                    qp8.x(textView8, 1, f5, 1, 1);
                                    textView8.setSingleLine(true);
                                    textView8.setEllipsize(truncateAt);
                                    if (rf6.a0) {
                                        i17 = 5;
                                    } else {
                                        i17 = 3;
                                    }
                                    textView8.setGravity(i17 | 48);
                                    if (!rf6.a0) {
                                        i23 = 3;
                                    }
                                    int i36 = i23 | 48;
                                    if (!z4) {
                                        f6 = 46.0f;
                                    } else {
                                        f6 = 59.0f;
                                    }
                                    frameLayout9.addView(textView8, g2i.d(-1, -2.0f, i36, f13, f6, f14, 0.0f));
                                    frameLayout4 = frameLayout9;
                                } else {
                                    frameLayout4 = new pte(context18);
                                }
                            } else {
                                frameLayout4 = new oea(sessionsActivity, context18);
                            }
                        } else {
                            frameLayout4 = new xi5(context18);
                        }
                    } else {
                        frameLayout4 = new hse(context18);
                    }
                } else {
                    frameLayout4 = new rre(context18);
                }
                return new rc9(frameLayout4);
        }
    }

    @Override
    public final void y(rc9 rc9Var) {
        int i;
        int i2;
        long j;
        boolean z;
        float f;
        int i3;
        int i4;
        int i5;
        float f2;
        byte b = this.c;
        CharSequence charSequence = "";
        boolean z2 = true;
        Object obj = this.e;
        switch (b) {
            case 1:
                i72 i72Var = (i72) obj;
                sm8 sm8Var = i72Var.C1;
                boolean z3 = i72Var.M;
                int i6 = rc9Var.f;
                View view = rc9Var.a;
                if (i6 == 4) {
                    in8 in8Var = (in8) view;
                    in8Var.setTag(1);
                    CharSequence charSequence2 = i72Var.f0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z3) {
                        i2 = 2131743464;
                    } else {
                        i2 = 2131745979;
                    }
                    in8Var.o(charSequence, rf6.M0(i2, null), true);
                    in8Var.setTag(null);
                    i72Var.w0(rc9Var.b(), view);
                    return;
                } else if (i6 == 11) {
                    in8 in8Var2 = (in8) view;
                    in8Var2.setTag(1);
                    CharSequence charSequence3 = i72Var.g0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    in8Var2.o(charSequence, rf6.M0(2131745980, null), false);
                    in8Var2.setTag(null);
                    in8Var2.e.a(sm8Var.b(-2), false);
                    i72Var.w0(rc9Var.b(), view);
                    return;
                } else if (i6 == 5) {
                    int b2 = rc9Var.b();
                    in8 in8Var3 = (in8) view;
                    in8Var3.setTag(1);
                    in8Var3.a.a(i72Var.q0, false);
                    int i7 = b2 - i72Var.I0;
                    CharSequence charSequence4 = i72Var.c0[i7];
                    if (z3) {
                        i = 2131743466;
                    } else {
                        i = 2131747306;
                    }
                    in8Var3.o(charSequence4, rf6.M0(i, null), true);
                    in8Var3.setTag(null);
                    if (i72Var.z0 == b2) {
                        EditTextBoldCursor textView = in8Var3.getTextView();
                        textView.requestFocus();
                        i72Var.d.v(textView);
                        i72Var.z0 = -1;
                    }
                    if (!z3) {
                        in8Var3.e.a(sm8Var.b(i7), false);
                    }
                    i72Var.w0(b2, view);
                    return;
                } else if (i6 == 7) {
                    in8 in8Var4 = (in8) view;
                    in8Var4.setTag(1);
                    CharSequence charSequence5 = i72Var.h0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    in8Var4.o(charSequence, rf6.M0(2131754467, null), false);
                    in8Var4.setTag(null);
                    if (!z3) {
                        in8Var4.e.a(sm8Var.b(-3), false);
                    }
                    i72Var.w0(rc9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 5:
                if (rc9Var.f == 3) {
                    vre vreVar = (vre) rc9Var.a;
                    int b3 = rc9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.I) {
                        vreVar.setChecked(oia.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        vreVar.setChecked(oia.v0);
                        return;
                    } else if (b3 == dataSettingsActivity.J) {
                        vreVar.setChecked(oia.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        vreVar.setChecked(oia.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.N) {
                        boolean z4 = oia.a;
                        vreVar.setChecked(a3i.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.O) {
                        boolean z5 = oia.a;
                        vreVar.setChecked(a3i.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 12:
                rc9Var.b();
                long G1 = z77.G1(((oz5) obj).v1);
                View view2 = rc9Var.a;
                if (view2 instanceof tg5) {
                    tg5 tg5Var = (tg5) view2;
                    Object object = tg5Var.getObject();
                    if (object != null) {
                        if (object instanceof iqb) {
                            j = -((iqb) object).id;
                        } else {
                            j = ((s8d) object).id;
                        }
                    } else {
                        j = 0;
                    }
                    if (G1 != j) {
                        z2 = false;
                    }
                    tg5Var.c(z2, false);
                    return;
                }
                eia eiaVar = (eia) view2;
                if (G1 != eiaVar.getCurrentDialog()) {
                    z2 = false;
                }
                eiaVar.b(z2, false);
                return;
            case 22:
                fn8 fn8Var = (fn8) obj;
                boolean z6 = fn8Var.h0;
                int i8 = rc9Var.f;
                View view3 = rc9Var.a;
                float f3 = 1.0f;
                if (i8 == 4) {
                    in8 in8Var5 = (in8) view3;
                    in8Var5.setTag(1);
                    l00 l00Var = in8Var5.d;
                    CharSequence charSequence6 = fn8Var.I;
                    if (charSequence6 != null) {
                        charSequence = charSequence6;
                    }
                    if (z6) {
                        i5 = 2131743464;
                    } else {
                        i5 = 2131745979;
                    }
                    in8Var5.o(charSequence, rf6.M0(i5, null), false);
                    in8Var5.setTag(null);
                    in8Var5.setEnabled(!fn8Var.M);
                    l00Var.setEnabled(!fn8Var.M);
                    int i9 = ave.A6;
                    if (!fn8Var.M) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.6f;
                    }
                    bwe.Y(l00Var, bwe.K(f2, i9), fn8Var.getResourceProvider());
                    fn8Var.A0(rc9Var.b(), view3);
                    return;
                } else if (i8 == 5) {
                    int b4 = rc9Var.b();
                    in8 in8Var6 = (in8) view3;
                    in8Var6.setTag(1);
                    l00 l00Var2 = in8Var6.d;
                    int i10 = b4 - fn8Var.r0;
                    if (fn8Var.M && i10 < fn8Var.y) {
                        z = false;
                    } else {
                        z = true;
                    }
                    l00Var2.setEnabled(z);
                    int i11 = ave.A6;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.6f;
                    }
                    bwe.Y(l00Var2, bwe.K(f, i11), fn8Var.getResourceProvider());
                    CharSequence charSequence7 = fn8Var.w[i10];
                    if (z6) {
                        i3 = 2131743466;
                    } else {
                        i3 = 2131747306;
                    }
                    in8Var6.o(charSequence7, rf6.M0(i3, null), true);
                    in8Var6.setTag(null);
                    ImageView imageView = in8Var6.f;
                    if (imageView != null) {
                        if (z) {
                            i4 = 0;
                        } else {
                            i4 = 8;
                        }
                        imageView.setVisibility(i4);
                    }
                    ImageView imageView2 = in8Var6.h;
                    if (imageView2 != null) {
                        if (!z) {
                            f3 = 0.45f;
                        }
                        imageView2.setAlpha(f3);
                    }
                    if (!fn8Var.j0 && fn8Var.k0 == b4) {
                        EditTextBoldCursor textView2 = in8Var6.getTextView();
                        textView2.requestFocus();
                        pm.J3(textView2);
                        fn8Var.j0 = false;
                        fn8Var.k0 = -1;
                    }
                    fn8Var.A0(b4, view3);
                    return;
                } else if (i8 == 7) {
                    in8 in8Var7 = (in8) view3;
                    in8Var7.setTag(1);
                    CharSequence charSequence8 = fn8Var.J;
                    if (charSequence8 != null) {
                        charSequence = charSequence8;
                    }
                    in8Var7.o(charSequence, rf6.M0(2131754467, null), false);
                    in8Var7.setTag(null);
                    fn8Var.A0(rc9Var.b(), view3);
                    return;
                } else {
                    return;
                }
            case 26:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (rc9Var.f == 3) {
                    vre vreVar2 = (vre) rc9Var.a;
                    int b5 = rc9Var.b();
                    if (b5 == ProxyListActivity.f0(proxyListActivity)) {
                        vreVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b5 == proxyListActivity.w) {
                        vreVar2.setChecked(oia.W0);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(rc9 rc9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                i72 i72Var = (i72) obj;
                int i = rc9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((in8) rc9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (i72Var.a0) {
                            a72 a72Var = i72Var.R;
                            if (a72Var != null) {
                                a72Var.f();
                            }
                            i72Var.n0(true);
                        }
                        i72Var.v1 = null;
                        textView.clearFocus();
                        i72Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                fn8 fn8Var = (fn8) obj;
                int i2 = rc9Var.f;
                if (i2 == 4 || i2 == 5) {
                    EditTextBoldCursor textView2 = ((in8) rc9Var.a).getTextView();
                    if (textView2.isFocused()) {
                        if (fn8Var.g0) {
                            bib bibVar = fn8Var.U;
                            if (bibVar != null) {
                                bibVar.f();
                            }
                            fn8Var.t0(true);
                        }
                        fn8Var.f0 = null;
                        textView2.clearFocus();
                        pm.x1(textView2);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public st(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public st(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 26;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }

    public st(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    public st(SessionsActivity sessionsActivity, Context context) {
        this.c = (byte) 29;
        this.e = sessionsActivity;
        this.d = context;
        C(true);
    }
}
