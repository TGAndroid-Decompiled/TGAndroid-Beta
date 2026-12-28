package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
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
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
public final class m82 extends jf9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public m82(Context context) {
        this.c = (byte) 27;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        si3 si3Var = new si3();
        si3Var.a = ki6.M0(2131743620, null);
        si3Var.b = ki6.M0(2131743612, null);
        si3Var.c = (byte) 0;
        si3Var.d = (byte) 0;
        si3Var.e = true;
        si3Var.f = false;
        si3Var.g = (byte) 0;
        si3Var.h = currentTimeMillis;
        si3Var.i = false;
        si3Var.j = false;
        si3Var.k = 2;
        arrayList.add(si3Var);
        si3 si3Var2 = new si3();
        si3Var2.a = ki6.M0(2131743619, null);
        si3Var2.b = ki6.M0(2131743611, null);
        si3Var2.c = (byte) 1;
        si3Var2.d = (byte) 2;
        si3Var2.e = false;
        si3Var2.f = false;
        si3Var2.g = (byte) 0;
        si3Var2.h = currentTimeMillis - 3600;
        si3Var2.i = false;
        si3Var2.j = false;
        si3Var2.k = -1;
        arrayList.add(si3Var2);
        si3 si3Var3 = new si3();
        si3Var3.a = ki6.M0(2131743618, null);
        si3Var3.b = ki6.M0(2131743610, null);
        si3Var3.c = (byte) 2;
        si3Var3.d = (byte) 3;
        si3Var3.e = false;
        si3Var3.f = true;
        si3Var3.g = (byte) 0;
        si3Var3.h = currentTimeMillis - 7200;
        si3Var3.i = false;
        si3Var3.j = true;
        si3Var3.k = -1;
        arrayList.add(si3Var3);
        si3 si3Var4 = new si3();
        si3Var4.a = ki6.M0(2131743617, null);
        si3Var4.b = ki6.M0(2131743609, null);
        si3Var4.c = (byte) 3;
        si3Var4.d = (byte) 0;
        si3Var4.e = false;
        si3Var4.f = false;
        si3Var4.g = (byte) 2;
        si3Var4.h = currentTimeMillis - 10800;
        si3Var4.i = false;
        si3Var4.j = false;
        si3Var4.k = -1;
        arrayList.add(si3Var4);
        si3 si3Var5 = new si3();
        si3Var5.a = ki6.M0(2131743616, null);
        si3Var5.b = ki6.M0(2131743608, null);
        si3Var5.c = (byte) 4;
        si3Var5.d = (byte) 0;
        si3Var5.e = false;
        si3Var5.f = false;
        si3Var5.g = (byte) 1;
        si3Var5.h = currentTimeMillis - 14400;
        si3Var5.i = false;
        si3Var5.j = false;
        si3Var5.k = 2;
        arrayList.add(si3Var5);
        si3 si3Var6 = new si3();
        si3Var6.a = ki6.M0(2131743615, null);
        si3Var6.b = ki6.M0(2131743607, null);
        si3Var6.c = (byte) 5;
        si3Var6.d = (byte) 0;
        si3Var6.e = false;
        si3Var6.f = false;
        si3Var6.g = (byte) 0;
        si3Var6.h = currentTimeMillis - 18000;
        si3Var6.i = false;
        si3Var6.j = false;
        si3Var6.k = -1;
        arrayList.add(si3Var6);
        si3 si3Var7 = new si3();
        si3Var7.a = ki6.M0(2131743614, null);
        si3Var7.b = ki6.M0(2131743606, null);
        si3Var7.c = (byte) 6;
        si3Var7.d = (byte) 0;
        si3Var7.e = false;
        si3Var7.f = false;
        si3Var7.g = (byte) 0;
        si3Var7.h = currentTimeMillis - 21600;
        si3Var7.i = true;
        si3Var7.j = false;
        si3Var7.k = -1;
        arrayList.add(si3Var7);
        si3 si3Var8 = new si3();
        si3Var8.a = ki6.M0(2131743613, null);
        si3Var8.b = ki6.M0(2131743605, null);
        si3Var8.c = (byte) 0;
        si3Var8.d = (byte) 0;
        si3Var8.e = false;
        si3Var8.f = false;
        si3Var8.g = (byte) 0;
        si3Var8.h = currentTimeMillis - 25200;
        si3Var8.i = true;
        si3Var8.j = false;
        si3Var8.k = -1;
        arrayList.add(si3Var8);
    }

    private final void G(kg9 kg9Var, int i) {
        int i2;
        Activity activity = (Activity) this.d;
        xy0 xy0Var = (xy0) kg9Var.a;
        wl4 wl4Var = (wl4) this.e;
        ArrayList arrayList = wl4Var.u1;
        ArrayList arrayList2 = wl4Var.t1;
        if (i < arrayList2.size()) {
            cke.s(xy0Var.getImageView(), aje.D5, null, PorterDuff.Mode.MULTIPLY);
            ni7 ni7Var = (ni7) arrayList2.get(i);
            cke.X(xy0Var.getTextView(), aje.d5, null);
            int i3 = ni7Var.g;
            int i4 = gj7.B5;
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
            xy0Var.a(xa7.P5(nz3.m(ni7Var.b, xy0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), ni7Var.c, xy0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new js4(wl4Var.getContext(), i2, ni7Var.m), false);
            xy0Var.getTextView().setEmojiColor(aje.u0(aje.xi, wl4Var.K0));
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                if (!ni7Var.a(j5.a(wl4Var.a), ((Long) arrayList.get(i6)).longValue())) {
                    z = false;
                }
            }
            xy0Var.setChecked(z);
            return;
        }
        xy0Var.getImageView().setColorFilter((ColorFilter) null);
        Drawable drawable = activity.getResources().getDrawable(2131232590);
        Drawable drawable2 = activity.getResources().getDrawable(2131232591);
        ImageView imageView = xy0Var.getImageView();
        int i7 = aje.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.x(imageView, drawable, i7, null, mode);
        cke.x(xy0Var.getImageView(), drawable2, aje.e7, null, mode);
        vo2 vo2Var = new vo2(drawable, drawable2);
        cke.X(xy0Var.getTextView(), aje.k6, null);
        xy0Var.a(ki6.M0(2131751639, null), 0, vo2Var, false);
    }

    private final void H(kg9 kg9Var, int i) {
        String str;
        rj5 rj5Var = (rj5) this.e;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    sfe sfeVar = (sfe) view;
                    xzb xzbVar = rj5Var.f;
                    if (xzbVar != null) {
                        str = xzbVar.link;
                    } else {
                        str = "error";
                    }
                    sfeVar.a.setText(str);
                    sfeVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            jge jgeVar = (jge) view;
            if (i == rj5Var.w) {
                jgeVar.setText("");
                return;
            } else if (i == rj5Var.h) {
                tub O0 = rj5Var.getMessagesController().O0(Long.valueOf(rj5Var.d));
                if (pe2.T(O0) && !O0.megagroup) {
                    jgeVar.setText(ki6.M0(2131752317, null));
                    return;
                } else {
                    jgeVar.setText(ki6.M0(2131748550, null));
                    return;
                }
            } else {
                return;
            }
        }
        rhe rheVar = (rhe) view;
        if (i == rj5Var.n) {
            rheVar.b(ki6.M0(2131751685, null), true);
        } else if (i == rj5Var.s) {
            rheVar.b(ki6.M0(2131745014, null), false);
        } else if (i == rj5Var.r) {
            rheVar.b(ki6.M0(2131745584, null), true);
        }
    }

    private final void I(kg9 kg9Var, int i) {
        TLObject O0;
        String str;
        y26 y26Var = (y26) this.e;
        long G1 = xa7.G1((cic) y26Var.r1.get(i));
        int i2 = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
        int i3 = y26Var.a;
        if (i2 > 0) {
            O0 = gj7.w1(i3).b2(Long.valueOf(G1));
            str = ki6.M0(2131742794, null);
        } else {
            O0 = gj7.w1(i3).O0(Long.valueOf(-G1));
            str = null;
        }
        int i4 = y26Var.u1;
        View view = kg9Var.a;
        boolean z = false;
        if (i4 == 0) {
            uma umaVar = (uma) view;
            if (G1 == xa7.G1(y26Var.v1)) {
                z = true;
            }
            umaVar.c(G1, z, null);
            return;
        }
        qj5 qj5Var = (qj5) view;
        if (i != b() - 1) {
            z = true;
        }
        qj5Var.e(O0, null, str, z);
    }

    private final void J(kg9 kg9Var, int i) {
        so6 so6Var = (so6) this.e;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        jge jgeVar = (jge) view;
                        if (i == so6Var.s) {
                            jgeVar.setText(ki6.M0(2131748381, null));
                            return;
                        }
                        return;
                    }
                    return;
                }
                rhe rheVar = (rhe) view;
                if (i == so6Var.r) {
                    cke.X(rheVar.getTextView(), aje.j7, null);
                    rheVar.b(ki6.M0(2131748380, null), false);
                    return;
                }
                return;
            }
            ege egeVar = (ege) view;
            if (i == so6Var.c) {
                egeVar.b(2131232114, ki6.M0(2131754461, null), ki6.M0(2131754460, null), true);
                return;
            } else if (i == so6Var.d) {
                egeVar.b(2131232291, ki6.M0(2131745077, null), ki6.M0(2131745076, null), true);
                return;
            } else if (i == so6Var.e) {
                egeVar.b(2131232110, ki6.M0(2131752021, null), ki6.M0(2131752017, null), true);
                return;
            } else if (i == so6Var.f) {
                egeVar.b(2131232274, ki6.M0(2131752480, null), ki6.M0(2131752479, null), true);
                return;
            } else if (i == so6Var.h) {
                egeVar.b(2131232197, ki6.M0(2131751706, null), ki6.M0(2131751705, null), false);
                return;
            } else {
                return;
            }
        }
        zl5 zl5Var = (zl5) view;
        if (i == 0) {
            zl5Var.setText(ki6.M0(2131754223, null));
        }
    }

    private final void K(defpackage.kg9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m82.K(kg9, int):void");
    }

    private final void L(defpackage.kg9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m82.L(kg9, int):void");
    }

    private final void M(kg9 kg9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            m78 m78Var = (m78) view;
                            m78Var.a.f(2131624337, 100, 100, null);
                            m78Var.a.d();
                            return;
                        }
                        return;
                    }
                    zl5 zl5Var = (zl5) view;
                    zl5Var.setHeight(46);
                    if (i == passcodeActivity.Q) {
                        zl5Var.setText(ki6.M0(2131745405, null));
                        return;
                    } else if (i == passcodeActivity.M) {
                        zl5Var.setText(ki6.M0(2131742521, null));
                        return;
                    } else {
                        return;
                    }
                }
                jge jgeVar = (jge) view;
                if (i == passcodeActivity.K) {
                    jgeVar.setText(ki6.M0(2131747220, null));
                    jgeVar.setBackground(null);
                    jgeVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.L) {
                    jgeVar.setText(ki6.M0(2131753751, null));
                    kd6 textView = jgeVar.getTextView();
                    if (ki6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    jgeVar.setText(ki6.M0(2131742520, null));
                    kd6 textView2 = jgeVar.getTextView();
                    if (ki6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.S) {
                    jgeVar.setText(ki6.M0(2131745404, null));
                    kd6 textView3 = jgeVar.getTextView();
                    if (ki6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            rhe rheVar = (rhe) view;
            if (i == PasscodeActivity.i0(passcodeActivity)) {
                rheVar.b(ki6.M0(2131752487, null), true);
                if (fna.q.isEmpty()) {
                    int i4 = aje.y6;
                    rheVar.setTag(Integer.valueOf(i4));
                    cke.X(rheVar.getTextView(), i4, null);
                    return;
                }
                int i5 = aje.A6;
                rheVar.setTag(Integer.valueOf(i5));
                cke.X(rheVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.h0(passcodeActivity)) {
                int i6 = fna.w;
                if (i6 == 0) {
                    a0 = ki6.a0("AutoLockDisabled", null, 2131753753, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = ki6.a0("AutoLockInTime", null, 2131753752, ki6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = ki6.a0("AutoLockInTime", null, 2131753752, ki6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = ki6.a0("AutoLockInTime", null, 2131753752, ki6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                rheVar.c(ki6.M0(2131753754, null), a0, false, true);
                int i7 = aje.A6;
                rheVar.setTag(Integer.valueOf(i7));
                cke.X(rheVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.j0(passcodeActivity)) {
                rheVar.b(ki6.M0(2131751356, null), false);
                int i8 = aje.k7;
                rheVar.setTag(Integer.valueOf(i8));
                cke.X(rheVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        xfe xfeVar = (xfe) view;
        if (i == PasscodeActivity.k0(passcodeActivity)) {
            xfeVar.f(ki6.M0(2131743322, null), fna.B, false);
        } else if (i == passcodeActivity.R) {
            xfeVar.f(ki6.M0(2131745403, null), fna.y, false);
        } else if (i == passcodeActivity.O) {
            String M0 = ki6.M0(2131742609, null);
            if (!c.F(PasscodeActivity.r0(passcodeActivity)).e() || !c.F(PasscodeActivity.s0(passcodeActivity)).X()) {
                z = false;
            }
            xfeVar.f(M0, z, false);
        } else if (i == passcodeActivity.N) {
            xfeVar.f(ki6.M0(2131742608, null), c.F(PasscodeActivity.t0(passcodeActivity)).Y(), false);
        }
    }

    private final void N(kg9 kg9Var, int i) {
        kh8 kh8Var = (kh8) this.e;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                tg8 tg8Var = (tg8) view;
                tg8Var.setTag(Integer.valueOf(i));
                if (i == kh8Var.H) {
                    tg8Var.a(kh8Var.R, ki6.M0(2131743561, null));
                    return;
                } else if (i == kh8Var.I) {
                    tg8Var.a(kh8Var.S, ki6.M0(2131743562, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        ug8 ug8Var = (ug8) view;
        ug8Var.setTag(Integer.valueOf(i));
        if (i == kh8Var.b) {
            ug8Var.a(ki6.M0(2131751049, null), 0, kh8Var.K);
        } else if (i == kh8Var.r) {
            ug8Var.a(ki6.M0(2131748944, null), -100, kh8Var.T);
        } else if (i == kh8Var.d) {
            ug8Var.a(ki6.M0(2131751692, null), -100, kh8Var.M);
        } else if (i == kh8Var.c) {
            ug8Var.a(ki6.M0(2131750780, null), -100, kh8Var.L);
        } else if (i == kh8Var.f) {
            ug8Var.a(ki6.M0(2131742295, null), -100, kh8Var.N);
        } else if (i == kh8Var.e) {
            ug8Var.a(ki6.M0(2131745509, null), -100, kh8Var.O);
        } else if (i == kh8Var.w) {
            ug8Var.a(ki6.M0(2131742970, null), 0, kh8Var.V);
        } else if (i == kh8Var.s) {
            ug8Var.a(ki6.M0(2131745021, null), -100, kh8Var.U);
        } else if (i == kh8Var.x) {
            ug8Var.a(ki6.M0(2131749183, null), 0, kh8Var.W);
        } else if (i == kh8Var.y) {
            ug8Var.a(ki6.M0(2131744923, null), 0, kh8Var.b0);
        } else if (i == kh8Var.h) {
            ug8Var.a(ki6.M0(2131750769, null), 0, kh8Var.P);
        } else if (i == kh8Var.n) {
            ug8Var.a(ki6.M0(2131744820, null), 0, kh8Var.Q);
        }
    }

    private final void O(kg9 kg9Var, int i) {
        boolean S0;
        boolean z;
        sh8 sh8Var = (sh8) this.e;
        lu6 lu6Var = sh8Var.N;
        ArrayList arrayList = sh8Var.n;
        ArrayList arrayList2 = sh8Var.c;
        HashMap hashMap = sh8Var.b;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        tfe tfeVar = (tfe) view;
                        if (i < arrayList.size()) {
                            tfeVar.o(2131232342, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            tfeVar.o(2131232109, ki6.M0(2131751990, null), false);
                            return;
                        }
                    }
                    return;
                }
                uu6 uu6Var = (uu6) lu6Var.e.get(i);
                hna hnaVar = (hna) view;
                hnaVar.setPhotoEntry(uu6Var);
                hnaVar.b(hashMap.containsKey(Integer.valueOf(uu6Var.C)), false);
                hnaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = sh8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        lg8 lg8Var = (lg8) view;
        lg8Var.setItemSize(sh8Var.V);
        lg8Var.setUnderColor(aje.v0(null, sh8Var.y0, false));
        cg0 imageView = lg8Var.getImageView();
        lg8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (lu6Var != null) {
            uu6 uu6Var2 = (uu6) lu6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            lg8Var.h(uu6Var2, z, true, false, false);
            int i5 = uu6Var2.C;
            if (sh8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            lg8Var.e(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            S0 = PhotoViewer.S0(uu6Var2.I);
        } else {
            yu6 yu6Var = (yu6) sh8Var.f.get(i);
            lg8Var.i(yu6Var);
            lg8Var.getVideoInfoContainer().setVisibility(4);
            if (sh8Var.e) {
                i3 = arrayList2.indexOf(yu6Var.B);
            }
            lg8Var.e(i3, hashMap.containsKey(yu6Var.B), false);
            S0 = PhotoViewer.S0(yu6Var.g());
        }
        imageView.getImageReceiver().t0(!S0, true);
        lg8Var.getCheckBox().setVisibility((sh8Var.X != 0 || S0) ? 8 : 8);
    }

    private final void P(kg9 kg9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        xh8 xh8Var = (xh8) kg9Var.a;
        int M = nm.M(85.0f);
        if (i != 0) {
            i2 = nm.M(6.0f);
        } else {
            i2 = 0;
        }
        xh8Var.f = M;
        ji2 ji2Var = xh8Var.c;
        cg0 cg0Var = xh8Var.a;
        wh8 wh8Var = xh8Var.e;
        xh8Var.h = i2;
        ((FrameLayout.LayoutParams) xh8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) cg0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) wh8Var.getLayoutParams()).rightMargin = i2;
        cg0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof uu6) {
            uu6 uu6Var = (uu6) obj;
            int i3 = uu6Var.C;
            xh8Var.setTag(uu6Var);
            wh8Var.setVisibility(4);
            String str = uu6Var.c;
            if (str != null) {
                cg0Var.p(str, null, context.getResources().getDrawable(2131232481));
            } else if (uu6Var.I != null) {
                cg0Var.s(uu6Var.J, uu6Var.K, true);
                if (uu6Var.b && !uu6Var.d()) {
                    wh8Var.setVisibility(0);
                    xh8Var.d.setText(nm.h0(uu6Var.E, false, false));
                    cg0Var.p("vthumb://" + i3 + ":" + uu6Var.I, null, context.getResources().getDrawable(2131232481));
                } else {
                    StringBuilder m = emb.m(i3, "thumb://", ":");
                    m.append(uu6Var.I);
                    cg0Var.p(m.toString(), null, context.getResources().getDrawable(2131232481));
                }
            } else {
                cg0Var.setImageResource(2131232481);
            }
            ji2Var.a.f(-1, true, false);
            ji2Var.setVisibility(0);
        } else if (obj instanceof yu6) {
            yu6 yu6Var = (yu6) obj;
            xh8Var.setTag(yu6Var);
            xh8Var.setImage(yu6Var);
            wh8Var.setVisibility(4);
            ji2Var.a.f(-1, true, false);
            ji2Var.setVisibility(0);
        }
    }

    private final void Q(kg9 kg9Var, int i) {
        boolean z;
        ru8 ru8Var = (ru8) kg9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = ((fu8) this.e).n;
        hu8 hu8Var = (hu8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        ru8Var.a(hu8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        ru8Var.c(z2, false);
    }

    private final void R(kg9 kg9Var, int i) {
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
        int i31 = kg9Var.f;
        byte b = 16;
        String str8 = null;
        boolean z9 = false;
        boolean z10 = true;
        if (i31 != 0) {
            if (i31 != 1) {
                if (i31 != 2) {
                    if (i31 != 3) {
                        if (i31 == 5) {
                            View view = kg9Var.a;
                            tfe tfeVar = (tfe) view;
                            if (view.getTag() != null && ((Integer) kg9Var.a.getTag()).intValue() == i) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            kg9Var.a.setTag(Integer.valueOf(i));
                            tfeVar.setPrioritizeTitleOverValue(false);
                            i24 = ((PrivacySettingsActivity) this.e).autoDeleteMesages;
                            PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.e;
                            if (i == i24) {
                                int i32 = privacySettingsActivity.getUserConfig().t0;
                                if (i32 == -1) {
                                    str7 = null;
                                    z9 = true;
                                } else {
                                    if (i32 > 0) {
                                        M03 = ki6.c0(i32 * 60);
                                    } else {
                                        M03 = ki6.M0(2131747004, "PasswordOff");
                                    }
                                    str7 = M03;
                                }
                                tfeVar.u(ki6.M0(2131753804, "AutoDeleteMessages"), str7, true, 2131232032, true);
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
                                                            str = ki6.M0(2131753636, "BlockedEmpty");
                                                        } else if (i33 > 0) {
                                                            str = String.format(ki6.D0().y, "%d", Integer.valueOf(i33));
                                                        } else {
                                                            z9 = true;
                                                            str = str9;
                                                        }
                                                        tfeVar.u(ki6.M0(2131753635, "BlockedUsers"), str, true, 2131232034, true);
                                                    }
                                                } else {
                                                    if (fna.q.length() != 0) {
                                                        M02 = ki6.M0(2131747003, null);
                                                    } else {
                                                        M02 = ki6.M0(2131747004, null);
                                                    }
                                                    tfeVar.u(ki6.M0(2131747222, null), M02, true, 2131232050, true);
                                                }
                                            } else {
                                                ArrayList arrayList = privacySettingsActivity4.e;
                                                if (arrayList == null) {
                                                    z9 = true;
                                                    str2 = str9;
                                                } else if (arrayList.size() == 1 && tfeVar.c.getPaint().measureText(((uhc) ((PrivacySettingsActivity) this.e).e.get(0)).name) < nm.q.x / 3.0f) {
                                                    str2 = ((uhc) ((PrivacySettingsActivity) this.e).e.get(0)).name;
                                                } else if (((PrivacySettingsActivity) this.e).e.size() > 0) {
                                                    str2 = ((PrivacySettingsActivity) this.e).e.size() + "";
                                                } else {
                                                    str2 = ki6.M0(2131747004, null);
                                                }
                                                tfeVar.u(ki6.M0(2131747216, null), str2, true, 2131232047, true);
                                            }
                                        } else {
                                            p3d p3dVar = privacySettingsActivity3.d;
                                            int i34 = 2131231774;
                                            if (p3dVar == null) {
                                                i30 = 2131231774;
                                                z9 = true;
                                                str4 = str9;
                                            } else {
                                                if (p3dVar.has_password) {
                                                    i34 = 2131231775;
                                                    str3 = ki6.M0(2131747003, null);
                                                } else {
                                                    str3 = ki6.M0(2131747004, null);
                                                }
                                                i30 = i34;
                                                str4 = str3;
                                            }
                                            tfeVar.u(ki6.M0(2131743387, null), str4, true, i30, true);
                                        }
                                    } else {
                                        p3d p3dVar2 = privacySettingsActivity2.d;
                                        if (p3dVar2 == null) {
                                            z8 = true;
                                            str5 = str9;
                                        } else {
                                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(p3dVar2.login_email_pattern);
                                            int indexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.indexOf(42);
                                            int lastIndexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.lastIndexOf(42);
                                            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                                ?? obj = new Object();
                                                obj.a |= 256;
                                                obj.b = indexOf;
                                                int i35 = lastIndexOf + 1;
                                                obj.c = i35;
                                                valueOf.setSpan(new the(obj, 0), indexOf, i35, 0);
                                            }
                                            z8 = false;
                                            str5 = valueOf;
                                        }
                                        tfeVar.setPrioritizeTitleOverValue(true);
                                        String M04 = ki6.M0(2131751125, null);
                                        tfeVar.y = tfeVar.getDefaultImageLeft();
                                        tfeVar.s = tfeVar.c(false);
                                        hua huaVar = tfeVar.a;
                                        huaVar.l(M04, false);
                                        huaVar.i(null);
                                        hua huaVar2 = tfeVar.d;
                                        huaVar2.setVisibility(0);
                                        huaVar2.l(str5, false);
                                        tfeVar.c.setVisibility(8);
                                        tfeVar.h.setVisibility(8);
                                        sa9 sa9Var = tfeVar.e;
                                        sa9Var.setVisibility(0);
                                        sa9Var.setTranslationX(0.0f);
                                        sa9Var.setTranslationY(0.0f);
                                        sa9Var.setPadding(0, nm.M(7.0f), 0, 0);
                                        sa9Var.setImageResource(2131232040);
                                        tfeVar.r = true;
                                        tfeVar.setWillNotDraw(false);
                                        Switch r1 = tfeVar.f;
                                        if (r1 != null) {
                                            r1.setVisibility(8);
                                        }
                                        an anVar = tfeVar.P;
                                        if (anVar != null) {
                                            anVar.g(null, false);
                                        }
                                        z9 = z8;
                                    }
                                } else {
                                    if (privacySettingsActivity.e0.q0() == 0) {
                                        if (((PrivacySettingsActivity) this.e).getMessagesController().a == 0) {
                                            z9 = true;
                                            str6 = str9;
                                        } else {
                                            str6 = String.format(ki6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).getMessagesController().a));
                                        }
                                    } else {
                                        str6 = String.format(ki6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).e0.q0()));
                                    }
                                    ((PrivacySettingsActivity) this.e).getMessagesController().a = ((PrivacySettingsActivity) this.e).e0.q0();
                                    tfeVar.u(ki6.M0(2131745107, null), str6, true, 2131232038, false);
                                }
                            }
                            tfeVar.h(16, z9, z7);
                            return;
                        }
                        return;
                    }
                    xfe xfeVar = (xfe) kg9Var.a;
                    i20 = ((PrivacySettingsActivity) this.e).secretWebpageRow;
                    if (i != i20) {
                        i21 = ((PrivacySettingsActivity) this.e).contactsSyncRow;
                        if (i != i21) {
                            i22 = ((PrivacySettingsActivity) this.e).contactsSuggestRow;
                            if (i != i22) {
                                i23 = ((PrivacySettingsActivity) this.e).newChatsRow;
                                if (i == i23) {
                                    xfeVar.f(ki6.M0(2131754124, "ArchiveAndMute"), ((PrivacySettingsActivity) this.e).a0, false);
                                    return;
                                }
                                return;
                            }
                            xfeVar.f(ki6.M0(2131743861, "SuggestContacts"), ((PrivacySettingsActivity) this.e).Z, false);
                            return;
                        }
                        xfeVar.f(ki6.M0(2131743747, "SyncContacts"), ((PrivacySettingsActivity) this.e).X, true);
                        return;
                    }
                    String M05 = ki6.M0(2131745246, "SecretWebPage");
                    if (((PrivacySettingsActivity) this.e).getMessagesController().E2 != 1) {
                        z10 = false;
                    }
                    xfeVar.f(M05, z10, false);
                    return;
                }
                zl5 zl5Var = (zl5) kg9Var.a;
                PrivacySettingsActivity privacySettingsActivity5 = (PrivacySettingsActivity) this.e;
                if (i == privacySettingsActivity5.f) {
                    zl5Var.setText(ki6.M0(2131746335, "PrivacyTitle"));
                    return;
                } else if (i == 0) {
                    zl5Var.setText(ki6.M0(2131745238, "SecurityTitle"));
                    return;
                } else if (i == privacySettingsActivity5.H) {
                    zl5Var.setText(ki6.M0(2131751441, "DeleteMyAccount"));
                    return;
                } else if (i == privacySettingsActivity5.Q) {
                    zl5Var.setText(ki6.M0(2131745257, "SecretChat"));
                    return;
                } else if (i == privacySettingsActivity5.J) {
                    zl5Var.setText(ki6.M0(2131746416, "PrivacyBots"));
                    return;
                } else if (i == privacySettingsActivity5.O) {
                    zl5Var.setText(ki6.M0(2131751703, "Contacts"));
                    return;
                } else if (i == privacySettingsActivity5.x) {
                    zl5Var.setText(ki6.M0(2131747919, "NewChatsFromNonContacts"));
                    return;
                } else {
                    return;
                }
            }
            jge jgeVar = (jge) kg9Var.a;
            PrivacySettingsActivity privacySettingsActivity6 = (PrivacySettingsActivity) this.e;
            if (i == privacySettingsActivity6.I) {
                jgeVar.setText(ki6.M0(2131751520, "DeleteAccountHelp"));
                return;
            } else if (i == privacySettingsActivity6.r) {
                jgeVar.setText(ki6.M0(2131749023, "GroupsAndChannelsHelp"));
                return;
            } else if (i == privacySettingsActivity6.w) {
                jgeVar.setText(ki6.M0(2131745108, "SessionsSettingsInfo"));
                return;
            } else if (i == privacySettingsActivity6.R) {
                jgeVar.setText(ki6.M0(2131745245, "SecretWebPageInfo"));
                return;
            } else if (i == privacySettingsActivity6.M) {
                jgeVar.setText(ki6.M0(2131746415, "PrivacyBotsInfo"));
                return;
            } else if (i == privacySettingsActivity6.h) {
                jgeVar.setText(ki6.M0(2131746382, null));
                return;
            } else if (i == privacySettingsActivity6.P) {
                jgeVar.setText(ki6.M0(2131743859, "SuggestContactsInfo"));
                return;
            } else if (i == privacySettingsActivity6.y) {
                jgeVar.setText(ki6.M0(2131754123, "ArchiveAndMuteInfo"));
                return;
            } else {
                return;
            }
        }
        if (kg9Var.a.getTag() != null && ((Integer) kg9Var.a.getTag()).intValue() == i) {
            z = true;
        } else {
            z = false;
        }
        kg9Var.a.setTag(Integer.valueOf(i));
        rhe rheVar = (rhe) kg9Var.a;
        rheVar.setBetterLayout(true);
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
                    rheVar.c(ki6.M0(2131746381, "PrivacyLastSeen"), str8, false, true);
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
                                                    int i36 = 2131747318;
                                                    if (i != i12) {
                                                        i13 = privacySettingsActivity16.noncontactsRow;
                                                        PrivacySettingsActivity privacySettingsActivity17 = (PrivacySettingsActivity) this.e;
                                                        if (i == i13) {
                                                            if (privacySettingsActivity17.c0) {
                                                                i36 = 2131751702;
                                                            } else if (privacySettingsActivity17.b0) {
                                                                i36 = 2131751701;
                                                            }
                                                            String M06 = ki6.M0(i36, null);
                                                            if (((PrivacySettingsActivity) this.e).getMessagesController().r4.D2.f && !((PrivacySettingsActivity) this.e).getMessagesController().r4.a2.f) {
                                                                H0 = ki6.M0(2131746376, null);
                                                            } else {
                                                                H0 = ((PrivacySettingsActivity) this.e).H0(ki6.M0(2131746376, null));
                                                            }
                                                            i18 = ((PrivacySettingsActivity) this.e).musicRow;
                                                            if (i18 != -1) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            rheVar.c(H0, M06, false, z3);
                                                        } else if (i != privacySettingsActivity17.K) {
                                                            i14 = privacySettingsActivity17.deleteAccountRow;
                                                            PrivacySettingsActivity privacySettingsActivity18 = (PrivacySettingsActivity) this.e;
                                                            if (i != i14) {
                                                                i15 = privacySettingsActivity18.paymentsClearRow;
                                                                if (i == i15) {
                                                                    rheVar.b(ki6.M0(2131746363, "PrivacyPaymentsClear"), true);
                                                                } else {
                                                                    PrivacySettingsActivity privacySettingsActivity19 = (PrivacySettingsActivity) this.e;
                                                                    if (i != privacySettingsActivity19.L) {
                                                                        i16 = privacySettingsActivity19.secretMapRow;
                                                                        if (i != i16) {
                                                                            i17 = ((PrivacySettingsActivity) this.e).contactsDeleteRow;
                                                                            if (i == i17) {
                                                                                rheVar.b(ki6.M0(2131743745, "SyncContactsDelete"), true);
                                                                            }
                                                                        } else {
                                                                            int i37 = fna.j0;
                                                                            if (i37 != 0) {
                                                                                if (i37 != 1) {
                                                                                    if (i37 != 2) {
                                                                                        M0 = ki6.M0(2131748323, "MapPreviewProviderYandex");
                                                                                    } else {
                                                                                        M0 = ki6.M0(2131748326, "MapPreviewProviderNobody");
                                                                                    }
                                                                                } else {
                                                                                    M0 = ki6.M0(2131748327, "MapPreviewProviderGoogle");
                                                                                }
                                                                            } else {
                                                                                M0 = ki6.M0(2131748325, "MapPreviewProviderTelegram");
                                                                            }
                                                                            rheVar.c(ki6.M0(2131748328, "MapPreviewProvider"), M0, ((PrivacySettingsActivity) this.e).V, true);
                                                                            ((PrivacySettingsActivity) this.e).V = false;
                                                                        }
                                                                    } else {
                                                                        rheVar.b(ki6.M0(2131746428, null), true);
                                                                    }
                                                                }
                                                            } else {
                                                                if (privacySettingsActivity18.getContactsController().K != 2) {
                                                                    z2 = true;
                                                                } else {
                                                                    int i38 = ((PrivacySettingsActivity) this.e).getContactsController().L;
                                                                    if (i38 <= 182) {
                                                                        str8 = ki6.G(i38 / 30, "Months", new Object[0]);
                                                                    } else if (i38 == 365) {
                                                                        str8 = ki6.G(12, "Months", new Object[0]);
                                                                    } else if (i38 == 548) {
                                                                        str8 = ki6.G(18, "Months", new Object[0]);
                                                                    } else if (i38 == 730) {
                                                                        str8 = ki6.G(24, "Months", new Object[0]);
                                                                    } else if (i38 > 30) {
                                                                        str8 = ki6.G((int) Math.round(i38 / 30.0d), "Months", new Object[0]);
                                                                    } else {
                                                                        str8 = ki6.G(i38, "Days", new Object[0]);
                                                                    }
                                                                    z2 = false;
                                                                }
                                                                rheVar.c(ki6.M0(2131751518, "DeleteAccountIfAwayFor3"), str8, ((PrivacySettingsActivity) this.e).U, false);
                                                                ((PrivacySettingsActivity) this.e).U = false;
                                                            }
                                                        } else {
                                                            rheVar.b(ki6.M0(2131743686, "TelegramPassport"), true);
                                                        }
                                                    } else {
                                                        if (privacySettingsActivity16.getContactsController().t(8)) {
                                                            I0 = null;
                                                            z4 = true;
                                                            b = 30;
                                                        } else {
                                                            if (!((PrivacySettingsActivity) this.e).getUserConfig().p()) {
                                                                I0 = ki6.M0(2131747318, null);
                                                            } else {
                                                                I0 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 8);
                                                            }
                                                            z4 = false;
                                                        }
                                                        SpannableStringBuilder H02 = ((PrivacySettingsActivity) this.e).H0(ki6.M0(2131746324, null));
                                                        i19 = ((PrivacySettingsActivity) this.e).noncontactsRow;
                                                        if (i19 != -1) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        rheVar.c(H02, I0, false, z5);
                                                        cke.s(rheVar.getValueImageView(), aje.g6, null, PorterDuff.Mode.MULTIPLY);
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
                                                    rheVar.c(ki6.M0(2131746403, "PrivacyForwards"), str8, false, true);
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
                                                rheVar.c(ki6.M0(2131746395, null), I02, false, true);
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
                                            rheVar.c(ki6.M0(2131746426, null), I03, false, true);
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
                                        rheVar.c(ki6.M0(2131746370, null), I04, false, true);
                                    }
                                } else {
                                    if (privacySettingsActivity11.getContactsController().t(9)) {
                                        z6 = true;
                                        b = 30;
                                    } else {
                                        str8 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 9);
                                        z6 = false;
                                    }
                                    rheVar.c(ki6.M0(2131746433, "PrivacyBio"), str8, false, true);
                                }
                            } else {
                                if (privacySettingsActivity10.getContactsController().t(4)) {
                                    z6 = true;
                                    b = 30;
                                } else {
                                    str8 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 4);
                                    z6 = false;
                                }
                                rheVar.c(ki6.M0(2131746343, "PrivacyProfilePhoto"), str8, false, true);
                            }
                        } else {
                            if (privacySettingsActivity9.getContactsController().t(2)) {
                                z6 = true;
                                b = 30;
                            } else {
                                str8 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 2);
                                z6 = false;
                            }
                            rheVar.c(ki6.M0(2131752539, "Calls"), str8, false, true);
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
                        rheVar.c(ki6.M0(2131746383, null), I05, false, false);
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
                rheVar.c(ki6.M0(2131746356, "PrivacyPhone"), str8, false, true);
            }
            z9 = z6;
        } else {
            rheVar.b(ki6.M0(2131742257, "WebSessionsTitle"), false);
        }
        rheVar.r = z9;
        rheVar.H = b;
        if (!z) {
            if (z9) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            rheVar.y = f;
        } else {
            rheVar.I = true;
        }
        rheVar.invalidate();
    }

    private final void S(kg9 kg9Var, int i) {
        String M0;
        String M02;
        gw8 gw8Var = (gw8) this.e;
        boolean z = gw8Var.H;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        zl5 zl5Var = (zl5) view;
                        if (i == gw8Var.n) {
                            if (z) {
                                zl5Var.setText(ki6.G(gw8Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                zl5Var.setText(ki6.M0(2131746406, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                gq6 gq6Var = (gq6) view;
                gq6Var.a(aje.p6, aje.o6);
                if (z) {
                    gq6Var.b(2131232114, 5, ki6.M0(2131753646, null), false);
                    return;
                } else {
                    ki6.M0(2131746434, null);
                    throw null;
                }
            }
            jge jgeVar = (jge) view;
            if (i == gw8Var.h) {
                if (z) {
                    jgeVar.setFixedSize(0);
                    jgeVar.setText(ki6.M0(2131753631, null));
                    return;
                }
                jgeVar.setFixedSize(8);
                jgeVar.setText(null);
                return;
            } else if (i == gw8Var.w) {
                jgeVar.setFixedSize(12);
                jgeVar.setText("");
                return;
            } else {
                return;
            }
        }
        kq6 kq6Var = (kq6) view;
        if (z) {
            long keyAt = gw8Var.getMessagesController().C0.keyAt(i - gw8Var.r);
            kq6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                qzc b2 = gw8Var.getMessagesController().b2(Long.valueOf(keyAt));
                if (b2 != null) {
                    if (b2.bot) {
                        M02 = ki6.M0(2131753111, null).substring(0, 1).toUpperCase() + ki6.M0(2131753111, null).substring(1);
                    } else {
                        String str = b2.phone;
                        if (str != null && str.length() != 0) {
                            M02 = emb.l(new StringBuilder("+"), b2.phone, sf8.g());
                        } else {
                            M02 = ki6.M0(2131747397, null);
                        }
                    }
                    if (i != gw8Var.s - 1) {
                        z2 = true;
                    }
                    kq6Var.c(b2, null, M02, z2);
                    return;
                }
                return;
            }
            tub O0 = gw8Var.getMessagesController().O0(Long.valueOf(-keyAt));
            if (O0 != null) {
                int i3 = O0.participants_count;
                if (i3 != 0) {
                    M0 = ki6.G(i3, "Members", new Object[0]);
                } else if (O0.has_geo) {
                    M0 = ki6.M0(2131748281, null);
                } else if (!pe2.t0(O0)) {
                    M0 = ki6.M0(2131748280, null);
                } else {
                    M0 = ki6.M0(2131748277, null);
                }
                if (i != gw8Var.s - 1) {
                    z2 = true;
                }
                kq6Var.c(O0, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    private final void T(kg9 kg9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                rhe rheVar = (rhe) view;
                cke.X(rheVar.getTextView(), aje.A6, null);
                if (i == ProxyListActivity.h0(proxyListActivity)) {
                    String M0 = ki6.M0(2131754384, null);
                    if (proxyListActivity.H == -1) {
                        z2 = false;
                    }
                    rheVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.H) {
                    cke.X(rheVar.getTextView(), aje.j7, null);
                    rheVar.b(ki6.M0(2131751503, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                zl5 zl5Var = (zl5) view;
                if (i == proxyListActivity.h) {
                    zl5Var.setText(ki6.M0(2131746169, null));
                    return;
                }
                return;
            case 3:
                xfe xfeVar = (xfe) view;
                if (i == ProxyListActivity.i0(proxyListActivity)) {
                    String M02 = ki6.M0(2131743232, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    xfeVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    xfeVar.f(ki6.M0(2131743234, null), fna.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                jge jgeVar = (jge) view;
                if (i == proxyListActivity.y) {
                    jgeVar.setText(ki6.M0(2131746167, null));
                    return;
                }
                return;
            case 5:
                w59 w59Var = (w59) view;
                ena enaVar = (ena) arrayList2.get(i - proxyListActivity.n);
                w59Var.setProxy(enaVar);
                if (fna.x1 == enaVar) {
                    z = true;
                } else {
                    z = false;
                }
                w59Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                w59Var.h = contains;
                w59Var.f.a(contains, false);
                w59Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    cva cvaVar = (cva) view;
                    ArrayList arrayList3 = new ArrayList(x59.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = ki6.a0(null, null, 2131746166, arrayList3.get(i3));
                    }
                    cvaVar.setCallback(new q78((byte) 19));
                    cvaVar.b(fna.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void U(kg9 kg9Var, int i) {
        zc9 zc9Var = (zc9) this.e;
        if (d(i) != 1) {
            return;
        }
        dqb dqbVar = (dqb) zc9Var.getMediaDataController().h.get(i - zc9Var.d);
        ((zc0) kg9Var.a).a(dqbVar, dqbVar.reaction.contains(sy6.e0(zc9.i0(zc9Var)).T()), zc9.j0(zc9Var));
    }

    private final void V(kg9 kg9Var, int i) {
        int i2;
        String G;
        int i3 = kg9Var.f;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 5) {
                        View view = kg9Var.a;
                        if (i3 != 6) {
                            mha mhaVar = (mha) view;
                            SessionsActivity sessionsActivity = (SessionsActivity) this.e;
                            if (i == sessionsActivity.y) {
                                aqb aqbVar = sessionsActivity.h;
                                aqb aqbVar2 = aqbVar;
                                if (aqbVar == null) {
                                    ?? tLObject = new TLObject();
                                    tLObject.flags = 1;
                                    tLObject.current = true;
                                    tLObject.platform = "Android";
                                    tLObject.device_model = Build.MANUFACTURER + " " + Build.MODEL;
                                    StringBuilder sb = new StringBuilder("SDK ");
                                    sb.append(Build.VERSION.SDK_INT);
                                    tLObject.system_version = sb.toString();
                                    tLObject.app_name = "Telegram Android";
                                    tLObject.app_version = "";
                                    try {
                                        PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                                        tLObject.app_version = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                                        boolean z2 = y21.a;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(tLObject.app_version);
                                        sb2.append(" beta");
                                        tLObject.app_version = sb2.toString();
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    tLObject.country = "";
                                    tLObject.region = "";
                                    tLObject.ip = "";
                                    aqbVar2 = tLObject;
                                }
                                if (!((SessionsActivity) this.e).d.isEmpty() || !((SessionsActivity) this.e).e.isEmpty() || ((SessionsActivity) this.e).T != -1) {
                                    z = true;
                                }
                                mhaVar.c(aqbVar2, z);
                                return;
                            }
                            int i4 = sessionsActivity.N;
                            if (i >= i4 && i < sessionsActivity.O) {
                                TLObject tLObject2 = (TLObject) sessionsActivity.d.get(i - i4);
                                if (i != ((SessionsActivity) this.e).O - 1) {
                                    z = true;
                                }
                                mhaVar.c(tLObject2, z);
                                return;
                            }
                            int i5 = sessionsActivity.P;
                            if (i >= i5 && i < sessionsActivity.Q) {
                                int i6 = i - i5;
                                ArrayList arrayList = sessionsActivity.f;
                                if (arrayList != null && i6 >= 0 && i6 < arrayList.size()) {
                                    pxb pxbVar = (pxb) ((SessionsActivity) this.e).f.get(i6);
                                    SessionsActivity sessionsActivity2 = (SessionsActivity) this.e;
                                    if (i != sessionsActivity2.Q - 1 && i != sessionsActivity2.O - 1) {
                                        z = true;
                                    }
                                    mhaVar.c(pxbVar, z);
                                    return;
                                }
                                return;
                            }
                            int i7 = sessionsActivity.J;
                            if (i >= i7 && i < sessionsActivity.K) {
                                TLObject tLObject3 = (TLObject) sessionsActivity.e.get(i - i7);
                                if (i != ((SessionsActivity) this.e).K - 1) {
                                    z = true;
                                }
                                mhaVar.c(tLObject3, z);
                                return;
                            }
                            return;
                        }
                        rhe rheVar = (rhe) view;
                        int i8 = ((SessionsActivity) this.e).s;
                        if (i8 > 30 && i8 <= 183) {
                            G = ki6.G(i8 / 30, "Months", new Object[0]);
                        } else if (i8 == 365) {
                            G = ki6.G(i8 / 365, "Years", new Object[0]);
                        } else {
                            G = ki6.G(i8 / 7, "Weeks", new Object[0]);
                        }
                        rheVar.c(ki6.M0(2131748914, null), G, true, false);
                        return;
                    }
                    return;
                }
                zl5 zl5Var = (zl5) kg9Var.a;
                SessionsActivity sessionsActivity3 = (SessionsActivity) this.e;
                if (i == sessionsActivity3.x) {
                    zl5Var.setText(ki6.M0(2131751616, null));
                    return;
                } else if (i == sessionsActivity3.M) {
                    if (!sessionsActivity3.w) {
                        zl5Var.setText(ki6.M0(2131747331, null));
                        return;
                    } else {
                        zl5Var.setText(ki6.M0(2131747328, null));
                        return;
                    }
                } else if (i == sessionsActivity3.I) {
                    zl5Var.setText(ki6.M0(2131748378, null));
                    return;
                } else if (i == sessionsActivity3.W) {
                    zl5Var.setText(ki6.M0(2131743655, null));
                    return;
                } else {
                    return;
                }
            }
            jge jgeVar = (jge) kg9Var.a;
            jgeVar.setFixedSize(0);
            SessionsActivity sessionsActivity4 = (SessionsActivity) this.e;
            if (i == sessionsActivity4.H) {
                if (!sessionsActivity4.w) {
                    jgeVar.setText(ki6.M0(2131751997, null));
                    return;
                } else {
                    jgeVar.setText(ki6.M0(2131751996, null));
                    return;
                }
            } else if (i == sessionsActivity4.R) {
                if (!sessionsActivity4.w) {
                    if (sessionsActivity4.d.isEmpty()) {
                        jgeVar.setText("");
                        return;
                    } else {
                        jgeVar.setText(ki6.M0(2131745110, null));
                        return;
                    }
                }
                jgeVar.setText(ki6.M0(2131743652, null));
                return;
            } else if (i == sessionsActivity4.L) {
                jgeVar.setText(ki6.M0(2131748377, null));
                return;
            } else if (i == sessionsActivity4.U || i == sessionsActivity4.X || i == sessionsActivity4.S) {
                jgeVar.setText("");
                jgeVar.setFixedSize(12);
                return;
            } else {
                return;
            }
        }
        tfe tfeVar = (tfe) kg9Var.a;
        i2 = ((SessionsActivity) this.e).terminateAllSessionsRow;
        if (i == i2) {
            int i9 = aje.j7;
            tfeVar.g(i9, i9);
            tfeVar.setTag(Integer.valueOf(i9));
            if (!((SessionsActivity) this.e).w) {
                tfeVar.o(2131232083, ki6.M0(2131743657, null), false);
            } else {
                tfeVar.o(2131232083, ki6.M0(2131743656, null), false);
            }
        } else if (i == ((SessionsActivity) this.e).T) {
            int i10 = aje.k6;
            tfeVar.g(i10, i10);
            tfeVar.setTag(Integer.valueOf(i10));
            tfeVar.o(2131232335, ki6.M0(2131753848, null), !((SessionsActivity) this.e).d.isEmpty());
        }
    }

    private final void W(kg9 kg9Var, int i) {
        TextView textView;
        rra rraVar = (rra) this.e;
        int i2 = kg9Var.f;
        if (i2 != 0) {
            if (i2 == 1 && (textView = rraVar.n1) != null) {
                textView.setText(ki6.a0("SharingLiveLocationTitle", null, 2131744948, ki6.G(ek6.g(), "Chats", new Object[0])));
                return;
            }
            return;
        }
        ((ora) kg9Var.a).setDialog(rra.z0(i - 1));
    }

    private final void X(kg9 kg9Var, int i) {
        pt ptVar = (pt) kg9Var.a;
        ArrayList arrayList = ((ucb) this.e).c;
        rrc rrcVar = (rrc) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        ptVar.b(rrcVar, z);
    }

    private final void Y(kg9 kg9Var, int i) {
        String str;
        dnb dnbVar = (dnb) kg9Var.a;
        enb enbVar = (enb) this.d;
        ArrayList arrayList = enbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((oy6) arrayList.get(i)).a;
        }
        int direction = enbVar.getDirection();
        int i2 = dnb.h;
        dnbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = dnbVar.b;
                if (!(drawable instanceof cn) || ((cn) drawable).h() != parseLong) {
                    dnbVar.setImageDrawable(cn.m(b6f.w0, parseLong, null, dnbVar.f.d()));
                }
            } catch (Exception unused) {
                dnbVar.setImageDrawable(null);
            }
        } else {
            dnbVar.setImageDrawable(nz3.f(str));
        }
        if (dnbVar.d != direction) {
            dnbVar.d = direction;
            dnbVar.requestLayout();
        }
    }

    private final void Z(kg9 kg9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (kg9Var.f == 0) {
            xi3 xi3Var = (xi3) kg9Var.a;
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            xi3Var.w2 = z;
            xi3Var.setDialog((si3) arrayList.get(i));
        }
    }

    private final kg9 a0(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        float f;
        int i9;
        float f2;
        int i10;
        float f3;
        int i11;
        int i12;
        float f4;
        int i13;
        float f5;
        int i14;
        int i15;
        int i16;
        int i17;
        SessionsActivity sessionsActivity = (SessionsActivity) this.e;
        Context context = (Context) this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 5) {
                        if (i != 6) {
                            boolean z = sessionsActivity.w;
                            ?? frameLayout2 = new FrameLayout(context);
                            frameLayout2.s = new sn((View) frameLayout2);
                            frameLayout2.x = b6f.w0;
                            LinearLayout linearLayout = new LinearLayout(context);
                            frameLayout2.w = linearLayout;
                            int i18 = 0;
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            frameLayout2.a = z;
                            int i19 = 72;
                            int i20 = 15;
                            int i21 = 21;
                            int i22 = 3;
                            if (z) {
                                boolean z2 = ki6.a0;
                                if (z2) {
                                    i14 = 5;
                                } else {
                                    i14 = 3;
                                }
                                int i23 = i14 | 48;
                                if (z2) {
                                    i15 = 15;
                                } else {
                                    i15 = 49;
                                }
                                float f6 = i15;
                                if (z2) {
                                    i20 = 49;
                                }
                                frameLayout2.addView(linearLayout, nqh.d(-1, 30.0f, i23, f6, 11.0f, i20, 0.0f));
                                sd0 sd0Var = new sd0((wie) null);
                                frameLayout2.n = sd0Var;
                                sd0Var.s(nm.M(10.0f));
                                cg0 cg0Var = new cg0(context);
                                frameLayout2.h = cg0Var;
                                cg0Var.setRoundRadius(nm.M(10.0f));
                                boolean z3 = ki6.a0;
                                if (z3) {
                                    i16 = 5;
                                } else {
                                    i16 = 3;
                                }
                                int i24 = i16 | 48;
                                if (z3) {
                                    i17 = 0;
                                } else {
                                    i17 = 21;
                                }
                                float f7 = i17;
                                if (z3) {
                                    i18 = 21;
                                }
                                frameLayout2.addView(cg0Var, nqh.d(20, 20.0f, i24, f7, 13.0f, i18, 0.0f));
                            } else {
                                cg0 cg0Var2 = new cg0(context);
                                frameLayout2.f = cg0Var2;
                                cg0Var2.setRoundRadius(nm.M(10.0f));
                                boolean z4 = ki6.a0;
                                if (z4) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                int i25 = i2 | 48;
                                if (z4) {
                                    i3 = 0;
                                } else {
                                    i3 = 16;
                                }
                                float f8 = i3;
                                if (z4) {
                                    i4 = 16;
                                } else {
                                    i4 = 0;
                                }
                                frameLayout2.addView(cg0Var2, nqh.d(42, 42.0f, i25, f8, 9.0f, i4, 0.0f));
                                frameLayout2.n = new sd0((wie) null);
                                cg0 cg0Var3 = new cg0(context);
                                frameLayout2.h = cg0Var3;
                                cg0Var3.setRoundRadius(nm.M(10.0f));
                                boolean z5 = ki6.a0;
                                if (z5) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                int i26 = i5 | 48;
                                if (z5) {
                                    i6 = 0;
                                } else {
                                    i6 = 16;
                                }
                                float f9 = i6;
                                if (z5) {
                                    i18 = 16;
                                }
                                frameLayout2.addView(cg0Var3, nqh.d(42, 42.0f, i26, f9, 9.0f, i18, 0.0f));
                                boolean z6 = ki6.a0;
                                if (z6) {
                                    i7 = 5;
                                } else {
                                    i7 = 3;
                                }
                                int i27 = i7 | 48;
                                if (z6) {
                                    i8 = 15;
                                } else {
                                    i8 = 72;
                                }
                                float f10 = i8;
                                if (z6) {
                                    i20 = 72;
                                }
                                frameLayout2.addView(linearLayout, nqh.d(-1, 30.0f, i27, f10, 6.333f, i20, 0.0f));
                            }
                            TextView textView = new TextView(context);
                            frameLayout2.b = textView;
                            int i28 = aje.A6;
                            cke.X(textView, i28, null);
                            if (!z) {
                                f = 15.0f;
                            } else {
                                f = 16.0f;
                            }
                            textView.setTextSize(1, f);
                            textView.setLines(1);
                            textView.setTypeface(nm.o());
                            textView.setMaxLines(1);
                            textView.setSingleLine(true);
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView.setEllipsize(truncateAt);
                            if (ki6.a0) {
                                i9 = 5;
                            } else {
                                i9 = 3;
                            }
                            textView.setGravity(i9 | 48);
                            TextView textView2 = new TextView(context);
                            frameLayout2.c = textView2;
                            float f11 = 13.0f;
                            if (!z) {
                                f2 = 12.0f;
                            } else {
                                f2 = 13.0f;
                            }
                            textView2.setTextSize(1, f2);
                            if (ki6.a0) {
                                i10 = 3;
                            } else {
                                i10 = 5;
                            }
                            textView2.setGravity(i10 | 48);
                            if (ki6.a0) {
                                linearLayout.addView(textView2, nqh.t(-2, -1, 51, 0, 2, 0, 0));
                                linearLayout.addView(textView, nqh.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
                            } else {
                                linearLayout.addView(textView, nqh.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                                linearLayout.addView(textView2, nqh.t(-2, -1, 53, 0, 2, 0, 0));
                            }
                            if (ki6.a0) {
                                if (z) {
                                    i19 = 21;
                                }
                            } else {
                                if (z) {
                                    i19 = 21;
                                }
                                i21 = i19;
                                i19 = 21;
                            }
                            TextView textView3 = new TextView(context);
                            frameLayout2.d = textView3;
                            cke.X(textView3, i28, null);
                            if (!z) {
                                f3 = 13.0f;
                            } else {
                                f3 = 14.0f;
                            }
                            vs8.x(textView3, 1, f3, 1, 1);
                            textView3.setSingleLine(true);
                            textView3.setEllipsize(truncateAt);
                            if (ki6.a0) {
                                i11 = 5;
                            } else {
                                i11 = 3;
                            }
                            textView3.setGravity(i11 | 48);
                            if (ki6.a0) {
                                i12 = 5;
                            } else {
                                i12 = 3;
                            }
                            int i29 = i12 | 48;
                            float f12 = i21;
                            if (!z) {
                                f4 = 28.0f;
                            } else {
                                f4 = 36.0f;
                            }
                            float f13 = i19;
                            frameLayout2.addView(textView3, nqh.d(-1, -2.0f, i29, f12, f4, f13, 0.0f));
                            TextView textView4 = new TextView(context);
                            frameLayout2.e = textView4;
                            cke.X(textView4, aje.u6, null);
                            if (z) {
                                f11 = 14.0f;
                            }
                            vs8.x(textView4, 1, f11, 1, 1);
                            textView4.setSingleLine(true);
                            textView4.setEllipsize(truncateAt);
                            if (ki6.a0) {
                                i13 = 5;
                            } else {
                                i13 = 3;
                            }
                            textView4.setGravity(i13 | 48);
                            if (ki6.a0) {
                                i22 = 5;
                            }
                            int i30 = i22 | 48;
                            if (!z) {
                                f5 = 46.0f;
                            } else {
                                f5 = 59.0f;
                            }
                            frameLayout2.addView(textView4, nqh.d(-1, -2.0f, i30, f12, f5, f13, 0.0f));
                            frameLayout = frameLayout2;
                        } else {
                            frameLayout = new rhe(context);
                        }
                    } else {
                        frameLayout = new eja(sessionsActivity, context);
                    }
                } else {
                    frameLayout = new zl5(context);
                }
            } else {
                frameLayout = new jge(context);
            }
        } else {
            frameLayout = new tfe(context);
        }
        return new kg9(frameLayout);
    }

    @Override
    public final void A(kg9 kg9Var) {
        switch (this.c) {
            case 1:
                View view = kg9Var.a;
                if (view instanceof kq6) {
                    ((kq6) view).a();
                    return;
                }
                return;
            case 11:
                View view2 = kg9Var.a;
                if (view2 instanceof kq6) {
                    ((kq6) view2).a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean D(kg9 kg9Var) {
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
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = kg9Var.b();
                o82 o82Var = (o82) obj;
                if (b2 != o82Var.J0 && b2 != o82Var.V0 && b2 != o82Var.Q0 && b2 != o82Var.U0 && b2 != o82Var.R0 && b2 != o82Var.W0 && b2 != o82Var.S0 && b2 != o82Var.T0 && b2 != o82Var.X0 && b2 != o82Var.Y0 && b2 != o82Var.c1.b && b2 != o82Var.b1.b && b2 != o82Var.a1) {
                    return false;
                }
                return true;
            case 1:
                int i29 = kg9Var.f;
                if (i29 != 0 && i29 != 2) {
                    return false;
                }
                return true;
            case 2:
                return true;
            case 3:
                int b3 = kg9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b3 != DataAutoDownloadActivity.j0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.m0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.i0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.k0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 4:
                int b4 = kg9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s && b4 != DataSettingsActivity.n0(dataSettingsActivity) && b4 != dataSettingsActivity.w && b4 != DataSettingsActivity.i0(dataSettingsActivity) && b4 != DataSettingsActivity.h0(dataSettingsActivity) && b4 != dataSettingsActivity.I && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.J && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.O && b4 != dataSettingsActivity.N && b4 != dataSettingsActivity.n && b4 != DataSettingsActivity.l0(dataSettingsActivity) && b4 != DataSettingsActivity.m0(dataSettingsActivity) && b4 != DataSettingsActivity.k0(dataSettingsActivity) && b4 != DataSettingsActivity.j0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 5:
            case 6:
                return true;
            case 7:
                if (vs8.G(3)[kg9Var.f] != 1) {
                    return false;
                }
                return true;
            case 8:
                int b5 = kg9Var.b();
                rj5 rj5Var = (rj5) obj;
                if (b5 != rj5Var.r && b5 != rj5Var.n && b5 != rj5Var.s && b5 != 0) {
                    return false;
                }
                return true;
            case 9:
                return true;
            case 10:
                int b6 = kg9Var.b();
                so6 so6Var = (so6) obj;
                if (b6 != so6Var.c && b6 != so6Var.d && b6 != so6Var.e && b6 != so6Var.f && b6 != so6Var.h && b6 != so6Var.r) {
                    return false;
                }
                return true;
            case 11:
                int b7 = kg9Var.b();
                xq6 xq6Var = (xq6) obj;
                if (xq6Var.U != b7 && xq6Var.y != b7 && ((b7 < xq6Var.H || b7 >= xq6Var.I) && ((b7 < xq6Var.L || b7 >= xq6Var.M) && b7 != xq6Var.R && (b7 < xq6Var.Y || b7 >= xq6Var.Z)))) {
                    return false;
                }
                return true;
            case 12:
                int b8 = kg9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b8 == notificationsSettingsActivity.y || b8 == notificationsSettingsActivity.H || b8 == notificationsSettingsActivity.I || b8 == notificationsSettingsActivity.O || b8 == notificationsSettingsActivity.Q || b8 == notificationsSettingsActivity.W || b8 == notificationsSettingsActivity.R || b8 == notificationsSettingsActivity.P || b8 == notificationsSettingsActivity.V || b8 == notificationsSettingsActivity.J || b8 == notificationsSettingsActivity.K || b8 == notificationsSettingsActivity.S || b8 == notificationsSettingsActivity.r || b8 == notificationsSettingsActivity.s || b8 == notificationsSettingsActivity.X || b8 == notificationsSettingsActivity.N) {
                    return false;
                }
                return true;
            case 13:
                int b9 = kg9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (b9 != PasscodeActivity.k0(passcodeActivity) && b9 != PasscodeActivity.h0(passcodeActivity) && b9 != passcodeActivity.R && b9 != PasscodeActivity.i0(passcodeActivity) && b9 != PasscodeActivity.j0(passcodeActivity) && b9 != passcodeActivity.N && b9 != passcodeActivity.O) {
                    return false;
                }
                return true;
            case 14:
                return true;
            case 15:
                return false;
            case 16:
                sh8 sh8Var = (sh8) obj;
                if (sh8Var.N == null) {
                    if (TextUtils.isEmpty(sh8Var.w)) {
                        if (kg9Var.f != 3) {
                            return false;
                        }
                    } else if (kg9Var.b() >= sh8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 17:
                return false;
            case 18:
                return !((hu8) ((fu8) obj).n.d.get(kg9Var.b())).a.current;
            case 19:
                int b10 = kg9Var.b();
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                i = privacySettingsActivity.passcodeRow;
                if (b10 != i) {
                    i2 = privacySettingsActivity.passwordRow;
                    if (b10 != i2) {
                        i3 = privacySettingsActivity.passkeysRow;
                        if (b10 != i3) {
                            i4 = privacySettingsActivity.blockedRow;
                            if (b10 != i4 && b10 != privacySettingsActivity.s) {
                                i5 = privacySettingsActivity.secretWebpageRow;
                                if (b10 != i5) {
                                    i6 = privacySettingsActivity.webSessionsRow;
                                    if (b10 != i6 && (b10 != privacySettingsActivity.n || privacySettingsActivity.getContactsController().t(1))) {
                                        i7 = privacySettingsActivity.lastSeenRow;
                                        if (b10 != i7 || privacySettingsActivity.getContactsController().t(0)) {
                                            i8 = privacySettingsActivity.callsRow;
                                            if (b10 != i8 || privacySettingsActivity.getContactsController().t(2)) {
                                                i9 = privacySettingsActivity.profilePhotoRow;
                                                if (b10 != i9 || privacySettingsActivity.getContactsController().t(4)) {
                                                    i10 = privacySettingsActivity.bioRow;
                                                    if (b10 != i10 || privacySettingsActivity.getContactsController().t(9)) {
                                                        i11 = privacySettingsActivity.musicRow;
                                                        if (b10 != i11 || privacySettingsActivity.getContactsController().t(14)) {
                                                            i12 = privacySettingsActivity.birthdayRow;
                                                            if (b10 != i12 || privacySettingsActivity.getContactsController().t(11)) {
                                                                i13 = privacySettingsActivity.giftsRow;
                                                                if (b10 != i13 || privacySettingsActivity.getContactsController().t(12)) {
                                                                    i14 = privacySettingsActivity.forwardsRow;
                                                                    if (b10 != i14 || privacySettingsActivity.getContactsController().t(5)) {
                                                                        i15 = privacySettingsActivity.phoneNumberRow;
                                                                        if (b10 != i15 || privacySettingsActivity.getContactsController().t(6)) {
                                                                            i16 = privacySettingsActivity.voicesRow;
                                                                            if (b10 != i16 || privacySettingsActivity.getContactsController().t(8)) {
                                                                                i17 = privacySettingsActivity.noncontactsRow;
                                                                                if (b10 != i17) {
                                                                                    i18 = privacySettingsActivity.deleteAccountRow;
                                                                                    if (b10 != i18 || privacySettingsActivity.getContactsController().K != 2) {
                                                                                        i19 = privacySettingsActivity.newChatsRow;
                                                                                        if (b10 != i19 || privacySettingsActivity.getContactsController().J != 2) {
                                                                                            i20 = privacySettingsActivity.emailLoginRow;
                                                                                            if (b10 != i20) {
                                                                                                i21 = privacySettingsActivity.paymentsClearRow;
                                                                                                if (b10 != i21) {
                                                                                                    i22 = privacySettingsActivity.secretMapRow;
                                                                                                    if (b10 != i22) {
                                                                                                        i23 = privacySettingsActivity.contactsSyncRow;
                                                                                                        if (b10 != i23 && b10 != privacySettingsActivity.K) {
                                                                                                            i24 = privacySettingsActivity.contactsDeleteRow;
                                                                                                            if (b10 != i24) {
                                                                                                                i25 = privacySettingsActivity.contactsSuggestRow;
                                                                                                                if (b10 != i25) {
                                                                                                                    i26 = privacySettingsActivity.autoDeleteMesages;
                                                                                                                    if (b10 != i26 && b10 != privacySettingsActivity.L) {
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
            case 20:
                int i30 = kg9Var.f;
                if (i30 != 0 && i30 != 2 && i30 != 4) {
                    return false;
                }
                return true;
            case 21:
                int b11 = kg9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b11 != ProxyListActivity.i0(proxyListActivity) && b11 != proxyListActivity.w && b11 != ProxyListActivity.h0(proxyListActivity) && b11 != proxyListActivity.H && (b11 < proxyListActivity.n || b11 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 22:
                int i31 = kg9Var.f;
                if (i31 != 3 && i31 != 2) {
                    return false;
                }
                return true;
            case 23:
                int b12 = kg9Var.b();
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                i27 = sessionsActivity.terminateAllSessionsRow;
                if (b12 != i27 && ((b12 < sessionsActivity.N || b12 >= sessionsActivity.O) && ((b12 < sessionsActivity.P || b12 >= sessionsActivity.Q) && ((b12 < sessionsActivity.J || b12 >= sessionsActivity.K) && b12 != sessionsActivity.y)))) {
                    i28 = sessionsActivity.ttlRow;
                    if (b12 != i28) {
                        return false;
                    }
                }
                return true;
            case 24:
                if (kg9Var.f != 0) {
                    return false;
                }
                return true;
            case 25:
                return false;
            case 26:
                return true;
            case 27:
                if (kg9Var.f == 1) {
                    return false;
                }
                return true;
            default:
                if (kg9Var.f != 0) {
                    return false;
                }
                return true;
        }
    }

    public final void E() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        boolean N = ProxyListActivity.j0(proxyListActivity).N();
        if (size > 0) {
            ProxyListActivity.k0(proxyListActivity).Z(size, N);
            if (!N) {
                ProxyListActivity.l0(proxyListActivity).h0();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (N) {
            ProxyListActivity.m0(proxyListActivity).M();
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
                return ((o82) obj2).f1;
            case 1:
                dc2 dc2Var = (dc2) obj2;
                if (dc2Var.x && !dc2Var.y) {
                    return 0;
                }
                return dc2Var.Q;
            case 2:
                return ((ArrayList) obj).size();
            case 3:
                return ((DataAutoDownloadActivity) obj2).y;
            case 4:
                return ((DataSettingsActivity) obj2).X;
            case 5:
                return ((bl4) obj2).h.size();
            case 6:
                int size = ((wl4) obj2).t1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 7:
                return ((cq4) obj2).I.size();
            case 8:
                rj5 rj5Var = (rj5) obj2;
                if (rj5Var.e) {
                    return 0;
                }
                return rj5Var.x;
            case 9:
                return ((y26) obj2).r1.size();
            case 10:
                return ((so6) obj2).w;
            case 11:
                return ((xq6) obj2).b0;
            case 12:
                return ((NotificationsSettingsActivity) obj2).Y;
            case 13:
                return ((PasscodeActivity) obj2).T;
            case 14:
                eg8 eg8Var = (eg8) obj2;
                ArrayList arrayList = eg8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / eg8Var.n);
            case 15:
                return ((kh8) obj2).J;
            case 16:
                sh8 sh8Var = (sh8) obj2;
                ArrayList arrayList2 = sh8Var.n;
                ArrayList arrayList3 = sh8Var.f;
                lu6 lu6Var = sh8Var.N;
                if (lu6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(sh8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!sh8Var.s ? 1 : 0);
                }
                return lu6Var.e.size();
            case 17:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                nl8 nl8Var = photoViewer.d;
                if (nl8Var == null || nl8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 18:
                return ((fu8) obj2).n.d.size();
            case 19:
                return ((PrivacySettingsActivity) obj2).S;
            case 20:
                return ((gw8) obj2).e;
            case 21:
                return ((ProxyListActivity) obj2).e;
            case 22:
                zc9 zc9Var = (zc9) obj2;
                int i2 = zc9Var.f;
                if (zc9Var.e < 0) {
                    i = zc9Var.getMediaDataController().h.size();
                }
                return i2 + i + 1;
            case 23:
                return ((SessionsActivity) obj2).V;
            case 24:
                return ek6.g() + 1;
            case 25:
                return ((ucb) obj2).c.size();
            case 26:
                ArrayList arrayList4 = ((enb) obj).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 27:
                return ((ArrayList) obj2).size();
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                if (twoStepVerificationActivity.x || twoStepVerificationActivity.H == null) {
                    return 0;
                }
                return twoStepVerificationActivity.Z;
        }
    }

    public final void b0(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        int i2 = proxyListActivity.n;
        if (i >= i2 && i < proxyListActivity.r) {
            ena enaVar = (ena) proxyListActivity.J.get(i - i2);
            if (arrayList.contains(enaVar)) {
                arrayList.remove(enaVar);
            } else {
                arrayList.add(enaVar);
            }
            h(i, 1);
            E();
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
            case 5:
                return ((bl4) obj).p0.get(i);
            case 15:
            case 16:
                return i;
            case 21:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f) {
                    return -1L;
                }
                if (i == proxyListActivity.s) {
                    return -2L;
                }
                if (i == ProxyListActivity.h0(proxyListActivity)) {
                    return -3L;
                }
                if (i == ProxyListActivity.i0(proxyListActivity)) {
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
                    return ((ena) proxyListActivity.J.get(i - i4)).hashCode();
                }
                return -7L;
            case 23:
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
                        if (tLObject instanceof aqb) {
                            hash = Objects.hash(1, Long.valueOf(((aqb) tLObject).hash));
                        } else {
                            if (tLObject instanceof e2d) {
                                hash = Objects.hash(1, Long.valueOf(((e2d) tLObject).hash));
                            }
                            hash = Objects.hash(0, -1);
                        }
                    } else {
                        int i6 = sessionsActivity.P;
                        if (i >= i6 && i < sessionsActivity.Q) {
                            hash = Objects.hash(3, Long.valueOf(((pxb) sessionsActivity.f.get(i - i6)).bot_id));
                        } else {
                            int i7 = sessionsActivity.J;
                            if (i >= i7 && i < sessionsActivity.K) {
                                TLObject tLObject2 = (TLObject) sessionsActivity.e.get(i - i7);
                                if (tLObject2 instanceof aqb) {
                                    hash = Objects.hash(2, Long.valueOf(((aqb) tLObject2).hash));
                                } else {
                                    if (tLObject2 instanceof e2d) {
                                        hash = Objects.hash(2, Long.valueOf(((e2d) tLObject2).hash));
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
            case 26:
                ArrayList arrayList = ((enb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((oy6) arrayList.get(i)).a.hashCode();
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
                o82 o82Var = (o82) obj;
                if (i == o82Var.Q0 || i == o82Var.U0 || i == o82Var.V0 || i == o82Var.R0 || i == o82Var.S0 || i == o82Var.T0 || i == o82Var.W0 || i == o82Var.b1.b || i == o82Var.c1.b) {
                    return 10;
                }
                if (i == o82Var.A0 || i == o82Var.H0 || i == o82Var.L0 || i == o82Var.D0) {
                    return 0;
                }
                if (i == o82Var.G0) {
                    return 1;
                }
                if (i == o82Var.K0 || i == o82Var.M0 || i == o82Var.F0 || i == o82Var.Z0) {
                    return 2;
                }
                if (i == o82Var.J0 || i == o82Var.X0 || i == o82Var.a1) {
                    return 3;
                }
                if (i == o82Var.B0) {
                    return 4;
                }
                if (i == o82Var.C0) {
                    return 11;
                }
                if (i == o82Var.E0) {
                    return 7;
                }
                if (i == o82Var.N0 || i == o82Var.O0 || i == o82Var.Y0) {
                    return 6;
                }
                if (i == o82Var.P0) {
                    return 8;
                }
                if (i == 0) {
                    return 9;
                }
                return 5;
            case 1:
                dc2 dc2Var = (dc2) obj;
                if (i == 0) {
                    return 3;
                }
                if (i == dc2Var.J || i == dc2Var.M) {
                    return 2;
                }
                if (i >= dc2Var.K && i < dc2Var.L) {
                    return 0;
                }
                if (i == dc2Var.O) {
                    return 4;
                }
                return 1;
            case 2:
            case 18:
            case 25:
            case 26:
            default:
                return super.d(i);
            case 3:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (i == DataAutoDownloadActivity.h0(dataAutoDownloadActivity)) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                if (i == DataAutoDownloadActivity.l0(dataAutoDownloadActivity)) {
                    return 3;
                }
                if (i != DataAutoDownloadActivity.j0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.m0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.i0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.k0(dataAutoDownloadActivity)) {
                    return 5;
                }
                return 4;
            case 4:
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
                if (i == dataSettingsActivity.e || i == dataSettingsActivity.h || i == dataSettingsActivity.f || i == DataSettingsActivity.l0(dataSettingsActivity) || i == DataSettingsActivity.m0(dataSettingsActivity) || i == DataSettingsActivity.k0(dataSettingsActivity)) {
                    return 5;
                }
                if (i == dataSettingsActivity.s || i == dataSettingsActivity.w || i == dataSettingsActivity.n) {
                    return 6;
                }
                return 1;
            case 5:
            case 6:
                return 0;
            case 7:
                return vs8.F(((up4) ((cq4) obj).I.get(i)).b);
            case 8:
                rj5 rj5Var = (rj5) obj;
                if (i != rj5Var.n && i != rj5Var.s && i != rj5Var.r) {
                    if (i == rj5Var.w || i == rj5Var.h) {
                        return 1;
                    }
                    if (i == 0) {
                        return 2;
                    }
                }
                return 0;
            case 9:
                return 0;
            case 10:
                so6 so6Var = (so6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == so6Var.c || i == so6Var.d || i == so6Var.e || i == so6Var.f || i == so6Var.h) {
                    return 1;
                }
                if (i == so6Var.n) {
                    return 2;
                }
                if (i == so6Var.r) {
                    return 3;
                }
                return 4;
            case 11:
                xq6 xq6Var = (xq6) obj;
                if (i == xq6Var.r) {
                    return 0;
                }
                if (i != xq6Var.s && i != xq6Var.P && i != xq6Var.W && i != xq6Var.T) {
                    if (i == xq6Var.w) {
                        return 2;
                    }
                    if (i == xq6Var.y) {
                        return 3;
                    }
                    if (i == xq6Var.x || i == xq6Var.N || i == xq6Var.Q || i == xq6Var.V || i == xq6Var.X) {
                        return 4;
                    }
                    if ((i >= xq6Var.H && i < xq6Var.I) || (i >= xq6Var.L && i < xq6Var.M)) {
                        return 5;
                    }
                    if (i == xq6Var.J) {
                        return 6;
                    }
                    if (i == xq6Var.O) {
                        return 7;
                    }
                    if (i == xq6Var.R) {
                        return 8;
                    }
                    if (i == xq6Var.S) {
                        return 9;
                    }
                    if (i == xq6Var.U) {
                        return 10;
                    }
                    if (i >= xq6Var.Y && i < xq6Var.Z) {
                        return 10;
                    }
                    if (i == xq6Var.K) {
                        return 11;
                    }
                }
                return 1;
            case 12:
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
            case 13:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i != PasscodeActivity.k0(passcodeActivity) && i != passcodeActivity.R && i != passcodeActivity.O && i != passcodeActivity.N) {
                    if (i == PasscodeActivity.i0(passcodeActivity) || i == PasscodeActivity.h0(passcodeActivity) || i == PasscodeActivity.j0(passcodeActivity)) {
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
            case 14:
                return 0;
            case 15:
                kh8 kh8Var = (kh8) obj;
                if (i == kh8Var.H || i == kh8Var.I) {
                    return 1;
                }
                return 0;
            case 16:
                sh8 sh8Var = (sh8) obj;
                ArrayList arrayList = sh8Var.f;
                if (sh8Var.c0) {
                    return 2;
                }
                if (sh8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        if (i != sh8Var.n.size()) {
                            return 3;
                        }
                        return 4;
                    } else if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 17:
                return 0;
            case 19:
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
            case 20:
                gw8 gw8Var = (gw8) obj;
                if (i == gw8Var.x) {
                    return 4;
                }
                if (i == gw8Var.n) {
                    return 3;
                }
                if (i == gw8Var.f) {
                    return 2;
                }
                if (i == gw8Var.h || i == gw8Var.w) {
                    return 1;
                }
                return 0;
            case 21:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f || i == proxyListActivity.s) {
                    return 0;
                }
                if (i == ProxyListActivity.h0(proxyListActivity) || i == proxyListActivity.H) {
                    return 1;
                }
                if (i == ProxyListActivity.i0(proxyListActivity) || i == proxyListActivity.w) {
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
            case 22:
                zc9 zc9Var = (zc9) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == zc9Var.c) {
                    return 2;
                }
                if (i == zc9Var.e) {
                    return 3;
                }
                if (i == b() - 1) {
                    return 4;
                }
                return 1;
            case 23:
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
            case 24:
                if (i == 0) {
                    return 1;
                }
                return 0;
            case 27:
                if (i == ((ArrayList) obj).size()) {
                    return 1;
                }
                return 0;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i == twoStepVerificationActivity.O || i == twoStepVerificationActivity.R || i == twoStepVerificationActivity.Y) {
                    return 1;
                }
                if (i == twoStepVerificationActivity.S) {
                    return 2;
                }
                if (i == twoStepVerificationActivity.U) {
                    return 3;
                }
                if (i == twoStepVerificationActivity.V) {
                    return 4;
                }
                return 0;
        }
    }

    @Override
    public final void t(defpackage.kg9 r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m82.t(kg9, int):void");
    }

    @Override
    public final void w(kg9 kg9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 21:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i2 = kg9Var.f;
                View view = kg9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    w59 w59Var = (w59) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != w59Var.h) {
                        w59Var.h = contains;
                        w59Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        w59Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (kg9Var.f == 3 && list.contains(0)) {
                    xfe xfeVar = (xfe) view;
                    if (i == ProxyListActivity.i0(proxyListActivity)) {
                        xfeVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        xfeVar.setChecked(fna.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(kg9Var, i);
                    return;
                }
            default:
                super.w(kg9Var, i, list);
                return;
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        l82 zl5Var;
        FrameLayout kq6Var;
        tub tubVar;
        cva cvaVar;
        View ykaVar;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        int i2;
        int i3;
        boolean z;
        View qj5Var;
        ege egeVar;
        fc6 fc6Var;
        rhe rheVar;
        int i4;
        View zl5Var2;
        wie wieVar;
        wie wieVar2;
        wie wieVar3;
        wie wieVar4;
        wie wieVar5;
        View xfeVar;
        tg8 tg8Var;
        int i5;
        tfe tfeVar;
        View rheVar2;
        tfe tfeVar2;
        FrameLayout frameLayout3;
        View ykaVar2;
        yc9 yc9Var;
        FrameLayout frameLayout4;
        View ph6Var;
        View rheVar3;
        byte b = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                o82 o82Var = (o82) obj;
                boolean z2 = o82Var.M;
                wie wieVar6 = o82Var.c;
                switch (i) {
                    case 0:
                        zl5Var = new zl5((Context) obj2, aje.F6, 21, 15, false, o82Var.c);
                        break;
                    case 1:
                        View ykaVar3 = new yka(context, (g59) null);
                        new vo2(new ColorDrawable(aje.u0(aje.U6, wieVar6)), aje.Y0(context, 2131231238, aje.V6)).x = true;
                        zl5Var = ykaVar3;
                        break;
                    case 2:
                        zl5Var = new jge(context, wieVar6);
                        break;
                    case 3:
                        zl5Var = new tfe(context, wieVar6);
                        break;
                    case 4:
                    case 11:
                        i82 i82Var = new i82(this, (Context) obj2, o82Var.a0 ? 1 : 0, o82Var.c, i);
                        if (i == 11 && !z2) {
                            i82Var.setTextRight(98);
                            i82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final m82 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    m82 m82Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((o82) m82Var.e).t0(-2);
                                            return;
                                        case 1:
                                            ((o82) m82Var.e).t0(-3);
                                            return;
                                        default:
                                            ((o82) m82Var.e).m0(view, (lq8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        i82Var.e();
                        i82Var.setIconsColor(aje.i7);
                        i82Var.d(new j82(this, i82Var, i));
                        zl5Var = i82Var;
                        break;
                    case 5:
                    default:
                        l82 l82Var = new l82(this, (Context) obj2, o82Var.a0 ? 1 : 0, new View.OnClickListener(this) {
                            public final m82 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                m82 m82Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((o82) m82Var.e).t0(-2);
                                        return;
                                    case 1:
                                        ((o82) m82Var.e).t0(-3);
                                        return;
                                    default:
                                        ((o82) m82Var.e).m0(view, (lq8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, o82Var.c);
                        if (!z2) {
                            l82Var.setTextRight(140);
                            l82Var.b().setOnClickListener(new gd1(this, l82Var, (byte) 12));
                        }
                        int i6 = aje.i7;
                        l82Var.setIconsColor(i6);
                        ji2 ji2Var = l82Var.r;
                        if (ji2Var != null) {
                            ji2Var.getCheckBoxBase().i(nm.M(6.0f));
                            CheckBoxBase checkBoxBase = ji2Var.getCheckBoxBase();
                            float f = l82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        l82Var.getCheckBox().b(-1, i6, aje.e7);
                        l82Var.d(new q00(this, l82Var, (byte) 2));
                        l82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = l82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new zg(this, l82Var, (byte) 2));
                        textView.setOnKeyListener(new x6(l82Var, (byte) 2));
                        zl5Var = l82Var;
                        break;
                    case 6:
                        zl5Var = new xfe(context, wieVar6);
                        break;
                    case 7:
                        k82 k82Var = new k82(this, context, o82Var.a0 ? 1 : 0);
                        k82Var.e();
                        if (!z2) {
                            k82Var.setTextRight(98);
                            k82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final m82 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    m82 m82Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((o82) m82Var.e).t0(-2);
                                            return;
                                        case 1:
                                            ((o82) m82Var.e).t0(-3);
                                            return;
                                        default:
                                            ((o82) m82Var.e).m0(view, (lq8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        k82Var.setIconsColor(aje.i7);
                        k82Var.d(new q00(this, k82Var, (byte) 1));
                        zl5Var = k82Var;
                        break;
                    case 8:
                        View g82Var = new g82(context, (byte) 0);
                        g82Var.setTag(-33024);
                        zl5Var = g82Var;
                        break;
                    case 9:
                        View ubVar = new ub((byte) 6, context, this);
                        ubVar.setTag(-33024);
                        zl5Var = ubVar;
                        break;
                    case 10:
                        jq8 jq8Var = new jq8(context, wieVar6);
                        jq8Var.getCheckBox().setIcon(2131232544);
                        zl5Var = jq8Var;
                        break;
                }
                return ss6.i(zl5Var, zl5Var, -1, -2);
            case 1:
                dc2 dc2Var = (dc2) obj;
                boolean z3 = dc2Var.s;
                Context context2 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                FrameLayout a6Var = new a6(context2, (byte) 7);
                                ?? linearLayout = new LinearLayout(context2);
                                linearLayout.c = b6f.w0;
                                linearLayout.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
                                linearLayout.setOrientation(1);
                                cg0 cg0Var = new cg0(context2);
                                linearLayout.a = cg0Var;
                                uh6 uh6Var = new uh6(cg0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", nm.M(104.0f), nm.M(104.0f));
                                linearLayout.b = uh6Var;
                                cg0Var.setImageDrawable(uh6Var);
                                linearLayout.addView(cg0Var, nqh.t(104, 104, 49, 0, 2, 0, 0));
                                a6Var.addView((View) linearLayout, nqh.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                                TextView textView2 = new TextView(context2);
                                cke.X(textView2, aje.a9, null);
                                textView2.setTextSize(1, 14.0f);
                                textView2.setGravity(17);
                                if (z3) {
                                    vub vubVar = dc2Var.h;
                                    if (vubVar != null && vubVar.linked_chat_id != 0) {
                                        tub O0 = dc2Var.getMessagesController().O0(Long.valueOf(dc2Var.h.linked_chat_id));
                                        if (O0 != null) {
                                            g59.q("DiscussionChannelGroupSetHelp2", null, 2131751311, new Object[]{O0.title}, textView2);
                                        }
                                    } else {
                                        textView2.setText(ki6.M0(2131751309, null));
                                    }
                                } else {
                                    tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(dc2Var.h.linked_chat_id));
                                    if (O02 != null) {
                                        g59.q("DiscussionGroupHelp", null, 2131751307, new Object[]{O02.title}, textView2);
                                    }
                                }
                                a6Var.addView(textView2, nqh.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                                a6Var.setTag(-33024);
                                kq6Var = a6Var;
                            } else {
                                if (z3) {
                                    tubVar = (tub) dc2Var.w.get(0);
                                } else {
                                    tubVar = dc2Var.f;
                                }
                                tub tubVar2 = tubVar;
                                kb2 kb2Var = new kb2(this, context2, tubVar2, tubVar2, (byte) 1);
                                dc2Var.H = kb2Var;
                                kq6Var = kb2Var;
                            }
                        } else {
                            kq6Var = new gq6(context2, null);
                        }
                    } else {
                        kq6Var = new jge(context2);
                    }
                } else {
                    kq6Var = new kq6(6, 2, null, (Context) obj2, false);
                }
                return new kg9(kq6Var);
            case 2:
                ly2 ly2Var = new ly2(viewGroup.getContext(), ((my2) obj).c0);
                ly2Var.setLayoutParams(new wf9(-2, nm.M(48.0f)));
                return new kg9(ly2Var);
            case 3:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    cvaVar = new jge(context3);
                                } else {
                                    cvaVar = new kx7(context3);
                                }
                            } else {
                                cva cvaVar2 = new cva(context3, null);
                                cvaVar2.setCallback(new zn2(this, (byte) 15));
                                cvaVar = cvaVar2;
                            }
                        } else {
                            cvaVar = new zl5(context3);
                        }
                    } else {
                        cvaVar = new yka(context3, (g59) null);
                    }
                } else {
                    xfe xfeVar2 = new xfe(context3);
                    xfeVar2.d(aje.a6, aje.I6, aje.J6, aje.K6, aje.L6);
                    xfeVar2.setTypeface(nm.o());
                    xfeVar2.setHeight(56);
                    cvaVar = xfeVar2;
                }
                return ss6.i(cvaVar, cvaVar, -1, -2);
            case 4:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        ykaVar = new tfe(context4);
                                    } else {
                                        ykaVar = new kx7(context4);
                                    }
                                } else {
                                    ykaVar = new jge(context4);
                                }
                            } else {
                                ykaVar = new xfe(context4);
                            }
                        } else {
                            ykaVar = new zl5(context4, 22);
                        }
                    } else {
                        ykaVar = new rhe(context4);
                    }
                } else {
                    ykaVar = new yka(context4, (g59) null);
                }
                return ss6.i(ykaVar, ykaVar, -1, -2);
            case 5:
                return new kg9(new yk4((bl4) obj, (Context) obj2));
            case 6:
                xy0 xy0Var = new xy0(0, null, (Activity) obj2);
                xy0Var.setBackground(null);
                xy0Var.setLayoutParams(new wf9(-1, -2));
                return new kg9(xy0Var);
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = vs8.F(vs8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new ke(launchActivity, null);
                    } else {
                        ?? frameLayout5 = new FrameLayout(launchActivity);
                        frameLayout5.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout5.h = textPaint;
                        textPaint.setTextSize(nm.M(16.0f));
                        a7a a7aVar = new a7a(launchActivity);
                        frameLayout5.a = a7aVar;
                        a7aVar.setReportChanges(true);
                        a7aVar.setDelegate(new yd3((Object) frameLayout5, (byte) 8));
                        a7aVar.setImportantForAccessibility(2);
                        frameLayout5.addView(a7aVar, nqh.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout5;
                    }
                } else {
                    frameLayout = new zl5(launchActivity);
                }
                frameLayout.setLayoutParams(new wf9(-1, -2));
                return new kg9(frameLayout);
            case 8:
                Context context5 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        ?? frameLayout6 = new FrameLayout(context5);
                        TextView textView3 = new TextView(context5);
                        frameLayout6.a = textView3;
                        cke.X(textView3, aje.A6, null);
                        textView3.setTextSize(1, 16.0f);
                        if (ki6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        textView3.setGravity(i2 | 16);
                        if (ki6.a0) {
                            i3 = 5;
                        } else {
                            i3 = 3;
                        }
                        frameLayout6.addView(textView3, nqh.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                        cke.h(aje.X5, null, frameLayout6);
                        frameLayout2 = frameLayout6;
                    } else {
                        frameLayout2 = new jge(context5);
                    }
                } else {
                    FrameLayout rheVar4 = new rhe(context5);
                    cke.h(aje.X5, null, rheVar4);
                    frameLayout2 = rheVar4;
                }
                return new kg9(frameLayout2);
            case 9:
                int i7 = ((y26) obj).u1;
                if (i7 == 0) {
                    qj5Var = new uma(2, null, (Context) obj2);
                    qj5Var.setLayoutParams(new wf9(nm.M(80.0f), nm.M(100.0f)));
                } else {
                    Context context6 = (Context) obj2;
                    if (i7 == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qj5Var = new qj5(2, 0, null, context6, false, z);
                }
                return new kg9(qj5Var);
            case 10:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                egeVar = new jge(context7);
                            } else {
                                View rheVar5 = new rhe(context7);
                                cke.h(aje.X5, null, rheVar5);
                                egeVar = rheVar5;
                            }
                        } else {
                            egeVar = new yka(context7, (g59) null);
                        }
                    } else {
                        ege egeVar2 = new ege(context7);
                        egeVar2.setMultilineDetail(true);
                        cke.h(aje.X5, null, egeVar2);
                        egeVar = egeVar2;
                    }
                } else {
                    View zl5Var3 = new zl5(context7);
                    cke.h(aje.X5, null, zl5Var3);
                    egeVar = zl5Var3;
                }
                return ss6.i(egeVar, egeVar, -1, -2);
            case 11:
                xq6 xq6Var = (xq6) obj;
                Context context8 = (Context) obj2;
                switch (i) {
                    case 1:
                        rheVar = new zl5(context8, 23);
                        break;
                    case 2:
                        fc6 fc6Var2 = new fc6((Context) obj2, xq6Var, null, true, xq6Var.h);
                        fc6Var2.setPermanent(true);
                        fc6Var2.setDelegate(new jf4(this, fc6Var2, false, (byte) 12));
                        fc6Var = fc6Var2;
                        rheVar = fc6Var;
                        break;
                    case 3:
                        rheVar = new a43(64, xq6.h0(xq6Var), context8);
                        break;
                    case 4:
                        rheVar = new yka(context8, (g59) null);
                        break;
                    case 5:
                        rheVar = new wq6(xq6Var, context8);
                        break;
                    case 6:
                        kp4 kp4Var = new kp4(context8, null);
                        kp4Var.setIsSingleCell(true);
                        kp4Var.setViewType(9);
                        kp4Var.x = false;
                        rheVar = kp4Var;
                        break;
                    case 7:
                        rheVar = new yka(context8, (g59) null);
                        break;
                    case 8:
                        rhe rheVar6 = new rhe(context8);
                        rheVar6.b(ki6.M0(2131751498, null), false);
                        cke.X(rheVar6.getTextView(), aje.j7, null);
                        rheVar = rheVar6;
                        break;
                    case 9:
                        rheVar = new jge(context8);
                        break;
                    case 10:
                        fc6Var = new kq6(8, 6, null, (Context) obj2, false);
                        rheVar = fc6Var;
                        break;
                    case 11:
                        rheVar = new jge(context8, xq6.i0(xq6Var));
                        break;
                    default:
                        FrameLayout a6Var2 = new a6(context8, (byte) 24);
                        a6Var2.addView(new sq6(context8), nqh.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView4 = new TextView(context8);
                        cke.X(textView4, aje.a9, null);
                        textView4.setTextSize(1, 14.0f);
                        textView4.setGravity(17);
                        if (xq6Var.h) {
                            i4 = 2131746436;
                        } else {
                            i4 = 2131746437;
                        }
                        textView4.setText(ki6.M0(i4, null));
                        a6Var2.addView(textView4, nqh.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        a6Var2.setTag(-33024);
                        rheVar = a6Var2;
                        break;
                }
                return ss6.i(rheVar, rheVar, -1, -2);
            case 12:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context9 = (Context) obj2;
                if (i == 0) {
                    wieVar = ((e) notificationsSettingsActivity).resourceProvider;
                    zl5Var2 = new zl5(context9, wieVar);
                } else if (i == 1) {
                    wieVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    zl5Var2 = new xfe(context9, wieVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        wieVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        zl5Var2 = new kx7(21, 64, wieVar3, (Context) obj2, true);
                    } else if (i != 4) {
                        if (i != 5) {
                            wieVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            zl5Var2 = new jge(context9, wieVar5);
                        } else {
                            wieVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            zl5Var2 = new rhe(0, wieVar4, context9);
                        }
                    } else {
                        zl5Var2 = new yka(context9, (g59) null);
                    }
                } else {
                    zl5Var2 = new ege(context9);
                }
                return new kg9(zl5Var2);
            case 13:
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                xfeVar = new jge(context10);
                            } else {
                                xfeVar = new m78(context10);
                                xfeVar.setTag(-33024);
                            }
                        } else {
                            xfeVar = new zl5(context10);
                        }
                    } else {
                        xfeVar = new rhe(context10);
                    }
                } else {
                    xfeVar = new xfe(context10);
                }
                return new kg9(xfeVar);
            case 14:
                Context context11 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context11);
                frameLayout7.e = new Paint();
                frameLayout7.b = new lu6[4];
                frameLayout7.a = new th8[4];
                for (int i8 = 0; i8 < 4; i8++) {
                    frameLayout7.a[i8] = new th8((vh8) frameLayout7, context11);
                    frameLayout7.addView(frameLayout7.a[i8]);
                    frameLayout7.a[i8].setVisibility(4);
                    frameLayout7.a[i8].setTag(Integer.valueOf(i8));
                    frameLayout7.a[i8].setOnClickListener(new hq6(frameLayout7, (byte) 21));
                }
                frameLayout7.setDelegate(new e58(this, (byte) 7));
                return new kg9(frameLayout7);
            case 15:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    wie wieVar7 = ((kh8) obj).M0;
                    ?? frameLayout8 = new FrameLayout(context12);
                    frameLayout8.e = new bv6(frameLayout8, (byte) 12);
                    TextView textView5 = new TextView(context12);
                    frameLayout8.a = textView5;
                    textView5.setGravity(5);
                    textView5.setTextColor(-1);
                    textView5.setTextSize(1, 12.0f);
                    textView5.setMaxLines(1);
                    textView5.setSingleLine(true);
                    textView5.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout8.addView(textView5, nqh.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView6 = new TextView(context12);
                    frameLayout8.b = textView6;
                    cke.X(textView6, aje.ig, wieVar7);
                    textView6.setTextSize(1, 12.0f);
                    textView6.setGravity(5);
                    textView6.setSingleLine(true);
                    frameLayout8.addView(textView6, nqh.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context12);
                    Paint paint = new Paint();
                    view.a = paint;
                    Paint paint2 = new Paint(1);
                    view.b = paint2;
                    view.c = nm.M(16.0f);
                    view.d = 0;
                    view.e = 0.0f;
                    view.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    frameLayout8.c = view;
                    frameLayout8.addView(view, nqh.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout8.setSeekBarDelegate(new e58(this, (byte) 8));
                    tg8Var = frameLayout8;
                } else {
                    tg8 tg8Var2 = new tg8(context12);
                    tg8Var2.setOnClickListener(new hq6(this, (byte) 19));
                    tg8Var = tg8Var2;
                }
                return new kg9(tg8Var);
            case 16:
                sh8 sh8Var = (sh8) obj;
                boolean z4 = sh8Var.v0;
                Context context13 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                ws3 ws3Var = new ws3(context13, null);
                                ws3Var.setForceDarkTheme(z4);
                                tfeVar = ws3Var;
                            } else {
                                tfe tfeVar3 = new tfe(23, context13, true);
                                tfeVar3.setLayoutParams(new wf9(-1, -2));
                                tfeVar = tfeVar3;
                                if (z4) {
                                    cke.W(tfeVar3.a, sh8Var.z0, null);
                                    cke.s(tfeVar3.e, aje.ah, null, PorterDuff.Mode.MULTIPLY);
                                    tfeVar = tfeVar3;
                                }
                            }
                        } else {
                            tfeVar = new hna(1, null, context13);
                        }
                    } else {
                        ViewGroup frameLayout9 = new FrameLayout(context13);
                        frameLayout9.setLayoutParams(new wf9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context13, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout9.addView(radialProgressView, nqh.c(-1.0f, -1));
                        tfeVar = frameLayout9;
                    }
                } else {
                    lg8 lg8Var = new lg8(context13, null);
                    lg8Var.setDelegate(new ph8(this, (byte) 0));
                    FrameLayout checkFrame = lg8Var.getCheckFrame();
                    if (sh8Var.X != 0) {
                        i5 = 8;
                    } else {
                        i5 = 0;
                    }
                    checkFrame.setVisibility(i5);
                    tfeVar = lg8Var;
                }
                return new kg9(tfeVar);
            case 17:
                Context context14 = (Context) obj2;
                ?? frameLayout10 = new FrameLayout(context14);
                frameLayout10.setWillNotDraw(false);
                cg0 cg0Var2 = new cg0(context14);
                frameLayout10.a = cg0Var2;
                cg0Var2.setRoundRadius(nm.M(4.0f));
                frameLayout10.addView(cg0Var2, nqh.c(-1.0f, -1));
                FrameLayout frameLayout11 = new FrameLayout(context14);
                frameLayout10.b = frameLayout11;
                frameLayout10.addView(frameLayout11, nqh.e(42, 42, 53));
                wh8 wh8Var = new wh8(context14);
                frameLayout10.e = wh8Var;
                wh8Var.setWillNotDraw(false);
                wh8Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
                frameLayout10.addView(wh8Var, nqh.e(-1, 16, 83));
                wh8Var.addView(rh4.l(context14, 2131231472), nqh.e(-2, -2, 19));
                TextView textView7 = new TextView(context14);
                frameLayout10.d = textView7;
                textView7.setTextColor(-1);
                textView7.setTextSize(1, 12.0f);
                textView7.setImportantForAccessibility(2);
                wh8Var.addView(textView7, nqh.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                ji2 ji2Var2 = new ji2(24, null, context14);
                frameLayout10.c = ji2Var2;
                ji2Var2.setDrawBackgroundAsArc(11);
                ji2Var2.b(aje.Q9, aje.R9, aje.P9);
                frameLayout10.addView(ji2Var2, nqh.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                ji2Var2.setVisibility(0);
                frameLayout10.setFocusable(true);
                frameLayout11.setOnClickListener(new hq6(this, (byte) 23));
                return new kg9(frameLayout10);
            case 18:
                eu8 eu8Var = new eu8(this, (Context) obj2);
                eu8Var.setCirclePaintProvider(new ed8(this, eu8Var, (byte) 13));
                return new kg9(eu8Var);
            case 19:
                Context context15 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                if (i != 5) {
                                    rheVar2 = new xfe(context15);
                                } else {
                                    rheVar2 = new tfe(context15);
                                }
                            } else {
                                rheVar2 = new yka(context15, (g59) null);
                            }
                        } else {
                            rheVar2 = new zl5(context15);
                        }
                    } else {
                        rheVar2 = new jge(context15);
                    }
                } else {
                    rheVar2 = new rhe(context15);
                }
                return new kg9(rheVar2);
            case 20:
                Context context16 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                zl5 zl5Var4 = new zl5((Context) obj2, aje.F6, 21, 11, false, null);
                                zl5Var4.setHeight(43);
                                tfeVar2 = zl5Var4;
                            } else {
                                tfe tfeVar4 = new tfe(viewGroup.getContext());
                                tfeVar4.k(ki6.M0(2131747480, null), false);
                                tfeVar4.g(-1, aje.j7);
                                tfeVar2 = tfeVar4;
                            }
                        } else {
                            frameLayout3 = new gq6(context16, null);
                        }
                    } else {
                        frameLayout3 = new jge(context16);
                    }
                    tfeVar2 = frameLayout3;
                } else {
                    kq6 kq6Var2 = new kq6(7, 6, null, (Context) obj2, true);
                    kq6Var2.setDelegate(new e58(this, (byte) 20));
                    tfeVar2 = kq6Var2;
                }
                return new kg9(tfeVar2);
            case 21:
                Context context17 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        ykaVar2 = new w59((ProxyListActivity) obj, context17);
                                        cke.h(aje.X5, null, ykaVar2);
                                    } else {
                                        ykaVar2 = new cva(context17, null);
                                        cke.h(aje.X5, null, ykaVar2);
                                    }
                                } else {
                                    ykaVar2 = new jge(context17);
                                }
                            } else {
                                ykaVar2 = new xfe(context17);
                                cke.h(aje.X5, null, ykaVar2);
                            }
                        } else {
                            ykaVar2 = new zl5(context17);
                            cke.h(aje.X5, null, ykaVar2);
                        }
                    } else {
                        ykaVar2 = new rhe(context17);
                        cke.h(aje.X5, null, ykaVar2);
                    }
                } else {
                    ykaVar2 = new yka(context17, (g59) null);
                }
                return ss6.i(ykaVar2, ykaVar2, -1, -2);
            case 22:
                zc9 zc9Var = (zc9) obj;
                Context context18 = (Context) obj2;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                yc9Var = new zc0(context18, true, true);
                            } else {
                                View g82Var2 = new g82(context18, (byte) 23);
                                g82Var2.setTag(-33024);
                                yc9Var = g82Var2;
                            }
                        } else {
                            yc9 yc9Var2 = new yc9(zc9Var, context18);
                            yc9Var2.a(false);
                            yc9Var = yc9Var2;
                        }
                    } else {
                        jge jgeVar = new jge(context18);
                        jgeVar.setText(ki6.M0(2131751275, null));
                        yc9Var = jgeVar;
                    }
                } else {
                    ule uleVar = new ule(context18, zc9.h0(zc9Var), 2);
                    uleVar.setImportantForAccessibility(4);
                    uleVar.y = zc9Var;
                    yc9Var = uleVar;
                }
                return new kg9(yc9Var);
            case 23:
                return a0(viewGroup, i);
            case 24:
                Context context19 = (Context) obj2;
                rra rraVar = (rra) obj;
                if (i != 0) {
                    FrameLayout am8Var = new am8(context19, (byte) 13);
                    am8Var.setWillNotDraw(false);
                    TextView textView8 = new TextView(context19);
                    rraVar.n1 = textView8;
                    cke.X(textView8, aje.D5, rraVar.K0);
                    rraVar.n1.setTextSize(1, 14.0f);
                    rraVar.n1.setGravity(17);
                    rraVar.n1.setPadding(0, 0, 0, nm.M(8.0f));
                    am8Var.addView(rraVar.n1, nqh.c(40.0f, -1));
                    frameLayout4 = am8Var;
                } else {
                    frameLayout4 = new ora(54, rraVar.K0, context19, false);
                }
                return new kg9(frameLayout4);
            case 25:
                pt ptVar = new pt((Activity) obj2, false);
                ptVar.setLayoutParams(new wf9(-1, nm.M(82.0f)));
                return new kg9(ptVar);
            case 26:
                return new kg9(new dnb((enb) obj, ((enb) obj2).getContext()));
            case 27:
                Context context20 = (Context) obj2;
                if (i == 0) {
                    ph6Var = new xi3(context20, false);
                } else {
                    ph6Var = new ph6(context20);
                }
                ph6Var.setLayoutParams(new wf9(-1, -2));
                return new kg9(ph6Var);
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                Context context21 = (Context) obj2;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                rheVar3 = new jge(context21);
                            } else {
                                rheVar3 = new yka(context21, (g59) null);
                            }
                        } else {
                            rheVar3 = twoStepVerificationActivity.n;
                            nm.F2(rheVar3);
                        }
                    } else {
                        rheVar3 = twoStepVerificationActivity.d;
                        nm.F2(rheVar3);
                    }
                } else {
                    rheVar3 = new rhe(context21);
                }
                kg9 kg9Var = new kg9(rheVar3);
                if (i == 2 || i == 3) {
                    kg9Var.q(false);
                }
                return kg9Var;
        }
    }

    @Override
    public final void y(kg9 kg9Var) {
        int i;
        int i2;
        long j;
        byte b = this.c;
        boolean z = true;
        Object obj = this.e;
        switch (b) {
            case 0:
                o82 o82Var = (o82) obj;
                up8 up8Var = o82Var.C1;
                boolean z2 = o82Var.M;
                int i3 = kg9Var.f;
                View view = kg9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    lq8 lq8Var = (lq8) view;
                    lq8Var.setTag(1);
                    CharSequence charSequence2 = o82Var.f0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z2) {
                        i2 = 2131743500;
                    } else {
                        i2 = 2131746012;
                    }
                    lq8Var.o(charSequence, ki6.M0(i2, null), true);
                    lq8Var.setTag(null);
                    o82Var.x0(kg9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    lq8 lq8Var2 = (lq8) view;
                    lq8Var2.setTag(1);
                    CharSequence charSequence3 = o82Var.g0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    lq8Var2.o(charSequence, ki6.M0(2131746013, null), false);
                    lq8Var2.setTag(null);
                    lq8Var2.e.a(up8Var.b(-2), false);
                    o82Var.x0(kg9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = kg9Var.b();
                    lq8 lq8Var3 = (lq8) view;
                    lq8Var3.setTag(1);
                    lq8Var3.a.a(o82Var.q0, false);
                    int i4 = b2 - o82Var.I0;
                    CharSequence charSequence4 = o82Var.c0[i4];
                    if (z2) {
                        i = 2131743502;
                    } else {
                        i = 2131747339;
                    }
                    lq8Var3.o(charSequence4, ki6.M0(i, null), true);
                    lq8Var3.setTag(null);
                    if (o82Var.z0 == b2) {
                        EditTextBoldCursor textView = lq8Var3.getTextView();
                        textView.requestFocus();
                        o82Var.d.v(textView);
                        o82Var.z0 = -1;
                    }
                    if (!z2) {
                        lq8Var3.e.a(up8Var.b(i4), false);
                    }
                    o82Var.x0(b2, view);
                    return;
                } else if (i3 == 7) {
                    lq8 lq8Var4 = (lq8) view;
                    lq8Var4.setTag(1);
                    CharSequence charSequence5 = o82Var.h0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    lq8Var4.o(charSequence, ki6.M0(2131754467, null), false);
                    lq8Var4.setTag(null);
                    if (!z2) {
                        lq8Var4.e.a(up8Var.b(-3), false);
                    }
                    o82Var.x0(kg9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 4:
                if (kg9Var.f == 3) {
                    xfe xfeVar = (xfe) kg9Var.a;
                    int b3 = kg9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.I) {
                        xfeVar.setChecked(fna.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        xfeVar.setChecked(fna.v0);
                        return;
                    } else if (b3 == dataSettingsActivity.J) {
                        xfeVar.setChecked(fna.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        xfeVar.setChecked(fna.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.N) {
                        boolean z3 = fna.a;
                        xfeVar.setChecked(crh.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.O) {
                        boolean z4 = fna.a;
                        xfeVar.setChecked(crh.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                kg9Var.b();
                long G1 = xa7.G1(((y26) obj).v1);
                View view2 = kg9Var.a;
                if (view2 instanceof qj5) {
                    qj5 qj5Var = (qj5) view2;
                    Object object = qj5Var.getObject();
                    if (object != null) {
                        if (object instanceof tub) {
                            j = -((tub) object).id;
                        } else {
                            j = ((qzc) object).id;
                        }
                    } else {
                        j = 0;
                    }
                    if (G1 != j) {
                        z = false;
                    }
                    qj5Var.c(z, false);
                    return;
                }
                uma umaVar = (uma) view2;
                if (G1 != umaVar.getCurrentDialog()) {
                    z = false;
                }
                umaVar.b(z, false);
                return;
            case 21:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (kg9Var.f == 3) {
                    xfe xfeVar2 = (xfe) kg9Var.a;
                    int b4 = kg9Var.b();
                    if (b4 == ProxyListActivity.i0(proxyListActivity)) {
                        xfeVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        xfeVar2.setChecked(fna.W0);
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
    public final void z(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                o82 o82Var = (o82) this.e;
                int i = kg9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((lq8) kg9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (o82Var.a0) {
                            f82 f82Var = o82Var.R;
                            if (f82Var != null) {
                                f82Var.f();
                            }
                            o82Var.o0(true);
                        }
                        o82Var.v1 = null;
                        textView.clearFocus();
                        o82Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public m82(Object obj, Object obj2, boolean z, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public m82(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public m82(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 21;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }

    public m82(SessionsActivity sessionsActivity, Context context) {
        this.c = (byte) 23;
        this.e = sessionsActivity;
        this.d = context;
        C(true);
    }
}
