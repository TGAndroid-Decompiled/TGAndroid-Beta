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
public final class n82 extends bh9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public n82(Context context) {
        this.c = (byte) 27;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ti3 ti3Var = new ti3();
        ti3Var.a = fj6.M0(2131743586, null);
        ti3Var.b = fj6.M0(2131743578, null);
        ti3Var.c = (byte) 0;
        ti3Var.d = (byte) 0;
        ti3Var.e = true;
        ti3Var.f = false;
        ti3Var.g = (byte) 0;
        ti3Var.h = currentTimeMillis;
        ti3Var.i = false;
        ti3Var.j = false;
        ti3Var.k = 2;
        arrayList.add(ti3Var);
        ti3 ti3Var2 = new ti3();
        ti3Var2.a = fj6.M0(2131743585, null);
        ti3Var2.b = fj6.M0(2131743577, null);
        ti3Var2.c = (byte) 1;
        ti3Var2.d = (byte) 2;
        ti3Var2.e = false;
        ti3Var2.f = false;
        ti3Var2.g = (byte) 0;
        ti3Var2.h = currentTimeMillis - 3600;
        ti3Var2.i = false;
        ti3Var2.j = false;
        ti3Var2.k = -1;
        arrayList.add(ti3Var2);
        ti3 ti3Var3 = new ti3();
        ti3Var3.a = fj6.M0(2131743584, null);
        ti3Var3.b = fj6.M0(2131743576, null);
        ti3Var3.c = (byte) 2;
        ti3Var3.d = (byte) 3;
        ti3Var3.e = false;
        ti3Var3.f = true;
        ti3Var3.g = (byte) 0;
        ti3Var3.h = currentTimeMillis - 7200;
        ti3Var3.i = false;
        ti3Var3.j = true;
        ti3Var3.k = -1;
        arrayList.add(ti3Var3);
        ti3 ti3Var4 = new ti3();
        ti3Var4.a = fj6.M0(2131743583, null);
        ti3Var4.b = fj6.M0(2131743575, null);
        ti3Var4.c = (byte) 3;
        ti3Var4.d = (byte) 0;
        ti3Var4.e = false;
        ti3Var4.f = false;
        ti3Var4.g = (byte) 2;
        ti3Var4.h = currentTimeMillis - 10800;
        ti3Var4.i = false;
        ti3Var4.j = false;
        ti3Var4.k = -1;
        arrayList.add(ti3Var4);
        ti3 ti3Var5 = new ti3();
        ti3Var5.a = fj6.M0(2131743582, null);
        ti3Var5.b = fj6.M0(2131743574, null);
        ti3Var5.c = (byte) 4;
        ti3Var5.d = (byte) 0;
        ti3Var5.e = false;
        ti3Var5.f = false;
        ti3Var5.g = (byte) 1;
        ti3Var5.h = currentTimeMillis - 14400;
        ti3Var5.i = false;
        ti3Var5.j = false;
        ti3Var5.k = 2;
        arrayList.add(ti3Var5);
        ti3 ti3Var6 = new ti3();
        ti3Var6.a = fj6.M0(2131743581, null);
        ti3Var6.b = fj6.M0(2131743573, null);
        ti3Var6.c = (byte) 5;
        ti3Var6.d = (byte) 0;
        ti3Var6.e = false;
        ti3Var6.f = false;
        ti3Var6.g = (byte) 0;
        ti3Var6.h = currentTimeMillis - 18000;
        ti3Var6.i = false;
        ti3Var6.j = false;
        ti3Var6.k = -1;
        arrayList.add(ti3Var6);
        ti3 ti3Var7 = new ti3();
        ti3Var7.a = fj6.M0(2131743580, null);
        ti3Var7.b = fj6.M0(2131743572, null);
        ti3Var7.c = (byte) 6;
        ti3Var7.d = (byte) 0;
        ti3Var7.e = false;
        ti3Var7.f = false;
        ti3Var7.g = (byte) 0;
        ti3Var7.h = currentTimeMillis - 21600;
        ti3Var7.i = true;
        ti3Var7.j = false;
        ti3Var7.k = -1;
        arrayList.add(ti3Var7);
        ti3 ti3Var8 = new ti3();
        ti3Var8.a = fj6.M0(2131743579, null);
        ti3Var8.b = fj6.M0(2131743571, null);
        ti3Var8.c = (byte) 0;
        ti3Var8.d = (byte) 0;
        ti3Var8.e = false;
        ti3Var8.f = false;
        ti3Var8.g = (byte) 0;
        ti3Var8.h = currentTimeMillis - 25200;
        ti3Var8.i = true;
        ti3Var8.j = false;
        ti3Var8.k = -1;
        arrayList.add(ti3Var8);
    }

    private final void G(ci9 ci9Var, int i) {
        int i2;
        Activity activity = (Activity) this.d;
        xy0 xy0Var = (xy0) ci9Var.a;
        xl4 xl4Var = (xl4) this.e;
        ArrayList arrayList = xl4Var.u1;
        ArrayList arrayList2 = xl4Var.t1;
        if (i < arrayList2.size()) {
            ane.s(xy0Var.getImageView(), yle.D5, null, PorterDuff.Mode.MULTIPLY);
            sj7 sj7Var = (sj7) arrayList2.get(i);
            ane.X(xy0Var.getTextView(), yle.d5, null);
            int i3 = sj7Var.g;
            int i4 = mk7.B5;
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
            xy0Var.a(dc7.Q5(oz3.m(sj7Var.b, xy0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), sj7Var.c, xy0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new ks4(xl4Var.getContext(), i2, sj7Var.m), false);
            xy0Var.getTextView().setEmojiColor(yle.u0(yle.xi, xl4Var.K0));
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                if (!sj7Var.a(j5.a(xl4Var.a), ((Long) arrayList.get(i6)).longValue())) {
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
        int i7 = yle.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.x(imageView, drawable, i7, null, mode);
        ane.x(xy0Var.getImageView(), drawable2, yle.e7, null, mode);
        wo2 wo2Var = new wo2(drawable, drawable2);
        ane.X(xy0Var.getTextView(), yle.k6, null);
        xy0Var.a(fj6.M0(2131751639, null), 0, wo2Var, false);
    }

    private final void H(ci9 ci9Var, int i) {
        String str;
        tj5 tj5Var = (tj5) this.e;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    oie oieVar = (oie) view;
                    o2c o2cVar = tj5Var.f;
                    if (o2cVar != null) {
                        str = o2cVar.link;
                    } else {
                        str = "error";
                    }
                    oieVar.a.setText(str);
                    oieVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            fje fjeVar = (fje) view;
            if (i == tj5Var.w) {
                fjeVar.setText("");
                return;
            } else if (i == tj5Var.h) {
                bxb O0 = tj5Var.getMessagesController().O0(Long.valueOf(tj5Var.d));
                if (qe2.T(O0) && !O0.megagroup) {
                    fjeVar.setText(fj6.M0(2131752317, null));
                    return;
                } else {
                    fjeVar.setText(fj6.M0(2131748547, null));
                    return;
                }
            } else {
                return;
            }
        }
        nke nkeVar = (nke) view;
        if (i == tj5Var.n) {
            nkeVar.b(fj6.M0(2131751685, null), true);
        } else if (i == tj5Var.s) {
            nkeVar.b(fj6.M0(2131744981, null), false);
        } else if (i == tj5Var.r) {
            nkeVar.b(fj6.M0(2131745551, null), true);
        }
    }

    private final void I(ci9 ci9Var, int i) {
        TLObject O0;
        String str;
        z26 z26Var = (z26) this.e;
        long G1 = dc7.G1((ukc) z26Var.r1.get(i));
        int i2 = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
        int i3 = z26Var.a;
        if (i2 > 0) {
            O0 = mk7.w1(i3).b2(Long.valueOf(G1));
            str = fj6.M0(2131742759, null);
        } else {
            O0 = mk7.w1(i3).O0(Long.valueOf(-G1));
            str = null;
        }
        int i4 = z26Var.u1;
        View view = ci9Var.a;
        boolean z = false;
        if (i4 == 0) {
            qoa qoaVar = (qoa) view;
            if (G1 == dc7.G1(z26Var.v1)) {
                z = true;
            }
            qoaVar.c(G1, z, null);
            return;
        }
        sj5 sj5Var = (sj5) view;
        if (i != b() - 1) {
            z = true;
        }
        sj5Var.e(O0, null, str, z);
    }

    private final void J(ci9 ci9Var, int i) {
        np6 np6Var = (np6) this.e;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        fje fjeVar = (fje) view;
                        if (i == np6Var.s) {
                            fjeVar.setText(fj6.M0(2131748348, null));
                            return;
                        }
                        return;
                    }
                    return;
                }
                nke nkeVar = (nke) view;
                if (i == np6Var.r) {
                    ane.X(nkeVar.getTextView(), yle.j7, null);
                    nkeVar.b(fj6.M0(2131748347, null), false);
                    return;
                }
                return;
            }
            aje ajeVar = (aje) view;
            if (i == np6Var.c) {
                ajeVar.b(2131232114, fj6.M0(2131754461, null), fj6.M0(2131754460, null), true);
                return;
            } else if (i == np6Var.d) {
                ajeVar.b(2131232291, fj6.M0(2131745044, null), fj6.M0(2131745043, null), true);
                return;
            } else if (i == np6Var.e) {
                ajeVar.b(2131232110, fj6.M0(2131752021, null), fj6.M0(2131752017, null), true);
                return;
            } else if (i == np6Var.f) {
                ajeVar.b(2131232274, fj6.M0(2131752480, null), fj6.M0(2131752479, null), true);
                return;
            } else if (i == np6Var.h) {
                ajeVar.b(2131232197, fj6.M0(2131751706, null), fj6.M0(2131751705, null), false);
                return;
            } else {
                return;
            }
        }
        bm5 bm5Var = (bm5) view;
        if (i == 0) {
            bm5Var.setText(fj6.M0(2131754223, null));
        }
    }

    private final void K(defpackage.ci9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n82.K(ci9, int):void");
    }

    private final void L(defpackage.ci9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n82.L(ci9, int):void");
    }

    private final void M(ci9 ci9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            e98 e98Var = (e98) view;
                            e98Var.a.f(2131624337, 100, 100, null);
                            e98Var.a.d();
                            return;
                        }
                        return;
                    }
                    bm5 bm5Var = (bm5) view;
                    bm5Var.setHeight(46);
                    if (i == passcodeActivity.Q) {
                        bm5Var.setText(fj6.M0(2131745372, null));
                        return;
                    } else if (i == passcodeActivity.M) {
                        bm5Var.setText(fj6.M0(2131742486, null));
                        return;
                    } else {
                        return;
                    }
                }
                fje fjeVar = (fje) view;
                if (i == passcodeActivity.K) {
                    fjeVar.setText(fj6.M0(2131747187, null));
                    fjeVar.setBackground(null);
                    fjeVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.L) {
                    fjeVar.setText(fj6.M0(2131753751, null));
                    od6 textView = fjeVar.getTextView();
                    if (fj6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    fjeVar.setText(fj6.M0(2131742485, null));
                    od6 textView2 = fjeVar.getTextView();
                    if (fj6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.S) {
                    fjeVar.setText(fj6.M0(2131745371, null));
                    od6 textView3 = fjeVar.getTextView();
                    if (fj6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            nke nkeVar = (nke) view;
            if (i == PasscodeActivity.i0(passcodeActivity)) {
                nkeVar.b(fj6.M0(2131752487, null), true);
                if (apa.q.isEmpty()) {
                    int i4 = yle.y6;
                    nkeVar.setTag(Integer.valueOf(i4));
                    ane.X(nkeVar.getTextView(), i4, null);
                    return;
                }
                int i5 = yle.A6;
                nkeVar.setTag(Integer.valueOf(i5));
                ane.X(nkeVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.h0(passcodeActivity)) {
                int i6 = apa.w;
                if (i6 == 0) {
                    a0 = fj6.a0("AutoLockDisabled", null, 2131753753, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = fj6.a0("AutoLockInTime", null, 2131753752, fj6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = fj6.a0("AutoLockInTime", null, 2131753752, fj6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = fj6.a0("AutoLockInTime", null, 2131753752, fj6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                nkeVar.c(fj6.M0(2131753754, null), a0, false, true);
                int i7 = yle.A6;
                nkeVar.setTag(Integer.valueOf(i7));
                ane.X(nkeVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.j0(passcodeActivity)) {
                nkeVar.b(fj6.M0(2131751356, null), false);
                int i8 = yle.k7;
                nkeVar.setTag(Integer.valueOf(i8));
                ane.X(nkeVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        tie tieVar = (tie) view;
        if (i == PasscodeActivity.k0(passcodeActivity)) {
            tieVar.f(fj6.M0(2131743288, null), apa.B, false);
        } else if (i == passcodeActivity.R) {
            tieVar.f(fj6.M0(2131745370, null), apa.y, false);
        } else if (i == passcodeActivity.O) {
            String M0 = fj6.M0(2131742574, null);
            if (!c.F(PasscodeActivity.r0(passcodeActivity)).e() || !c.F(PasscodeActivity.s0(passcodeActivity)).X()) {
                z = false;
            }
            tieVar.f(M0, z, false);
        } else if (i == passcodeActivity.N) {
            tieVar.f(fj6.M0(2131742573, null), c.F(PasscodeActivity.t0(passcodeActivity)).Y(), false);
        }
    }

    private final void N(ci9 ci9Var, int i) {
        cj8 cj8Var = (cj8) this.e;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                mi8 mi8Var = (mi8) view;
                mi8Var.setTag(Integer.valueOf(i));
                if (i == cj8Var.H) {
                    mi8Var.a(cj8Var.R, fj6.M0(2131743527, null));
                    return;
                } else if (i == cj8Var.I) {
                    mi8Var.a(cj8Var.S, fj6.M0(2131743528, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        ni8 ni8Var = (ni8) view;
        ni8Var.setTag(Integer.valueOf(i));
        if (i == cj8Var.b) {
            ni8Var.a(fj6.M0(2131751049, null), 0, cj8Var.K);
        } else if (i == cj8Var.r) {
            ni8Var.a(fj6.M0(2131748944, null), -100, cj8Var.T);
        } else if (i == cj8Var.d) {
            ni8Var.a(fj6.M0(2131751692, null), -100, cj8Var.M);
        } else if (i == cj8Var.c) {
            ni8Var.a(fj6.M0(2131750780, null), -100, cj8Var.L);
        } else if (i == cj8Var.f) {
            ni8Var.a(fj6.M0(2131742260, null), -100, cj8Var.N);
        } else if (i == cj8Var.e) {
            ni8Var.a(fj6.M0(2131745476, null), -100, cj8Var.O);
        } else if (i == cj8Var.w) {
            ni8Var.a(fj6.M0(2131742935, null), 0, cj8Var.V);
        } else if (i == cj8Var.s) {
            ni8Var.a(fj6.M0(2131744988, null), -100, cj8Var.U);
        } else if (i == cj8Var.x) {
            ni8Var.a(fj6.M0(2131749183, null), 0, cj8Var.W);
        } else if (i == cj8Var.y) {
            ni8Var.a(fj6.M0(2131744890, null), 0, cj8Var.b0);
        } else if (i == cj8Var.h) {
            ni8Var.a(fj6.M0(2131750769, null), 0, cj8Var.P);
        } else if (i == cj8Var.n) {
            ni8Var.a(fj6.M0(2131744787, null), 0, cj8Var.Q);
        }
    }

    private final void O(ci9 ci9Var, int i) {
        boolean S0;
        boolean z;
        kj8 kj8Var = (kj8) this.e;
        rv6 rv6Var = kj8Var.N;
        ArrayList arrayList = kj8Var.n;
        ArrayList arrayList2 = kj8Var.c;
        HashMap hashMap = kj8Var.b;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        pie pieVar = (pie) view;
                        if (i < arrayList.size()) {
                            pieVar.o(2131232342, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            pieVar.o(2131232109, fj6.M0(2131751990, null), false);
                            return;
                        }
                    }
                    return;
                }
                bw6 bw6Var = (bw6) rv6Var.e.get(i);
                cpa cpaVar = (cpa) view;
                cpaVar.setPhotoEntry(bw6Var);
                cpaVar.b(hashMap.containsKey(Integer.valueOf(bw6Var.C)), false);
                cpaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = kj8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ei8 ei8Var = (ei8) view;
        ei8Var.setItemSize(kj8Var.V);
        ei8Var.setUnderColor(yle.v0(null, kj8Var.y0, false));
        cg0 imageView = ei8Var.getImageView();
        ei8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (rv6Var != null) {
            bw6 bw6Var2 = (bw6) rv6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            ei8Var.h(bw6Var2, z, true, false, false);
            int i5 = bw6Var2.C;
            if (kj8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            ei8Var.e(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            S0 = PhotoViewer.S0(bw6Var2.I);
        } else {
            fw6 fw6Var = (fw6) kj8Var.f.get(i);
            ei8Var.i(fw6Var);
            ei8Var.getVideoInfoContainer().setVisibility(4);
            if (kj8Var.e) {
                i3 = arrayList2.indexOf(fw6Var.B);
            }
            ei8Var.e(i3, hashMap.containsKey(fw6Var.B), false);
            S0 = PhotoViewer.S0(fw6Var.g());
        }
        imageView.getImageReceiver().t0(!S0, true);
        ei8Var.getCheckBox().setVisibility((kj8Var.X != 0 || S0) ? 8 : 8);
    }

    private final void P(ci9 ci9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        pj8 pj8Var = (pj8) ci9Var.a;
        int M = nm.M(85.0f);
        if (i != 0) {
            i2 = nm.M(6.0f);
        } else {
            i2 = 0;
        }
        pj8Var.f = M;
        ki2 ki2Var = pj8Var.c;
        cg0 cg0Var = pj8Var.a;
        oj8 oj8Var = pj8Var.e;
        pj8Var.h = i2;
        ((FrameLayout.LayoutParams) pj8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) cg0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) oj8Var.getLayoutParams()).rightMargin = i2;
        cg0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof bw6) {
            bw6 bw6Var = (bw6) obj;
            int i3 = bw6Var.C;
            pj8Var.setTag(bw6Var);
            oj8Var.setVisibility(4);
            String str = bw6Var.c;
            if (str != null) {
                cg0Var.p(str, null, context.getResources().getDrawable(2131232481));
            } else if (bw6Var.I != null) {
                cg0Var.s(bw6Var.J, bw6Var.K, true);
                if (bw6Var.b && !bw6Var.d()) {
                    oj8Var.setVisibility(0);
                    pj8Var.d.setText(nm.h0(bw6Var.E, false, false));
                    cg0Var.p("vthumb://" + i3 + ":" + bw6Var.I, null, context.getResources().getDrawable(2131232481));
                } else {
                    StringBuilder m = mob.m(i3, "thumb://", ":");
                    m.append(bw6Var.I);
                    cg0Var.p(m.toString(), null, context.getResources().getDrawable(2131232481));
                }
            } else {
                cg0Var.setImageResource(2131232481);
            }
            ki2Var.a.f(-1, true, false);
            ki2Var.setVisibility(0);
        } else if (obj instanceof fw6) {
            fw6 fw6Var = (fw6) obj;
            pj8Var.setTag(fw6Var);
            pj8Var.setImage(fw6Var);
            oj8Var.setVisibility(4);
            ki2Var.a.f(-1, true, false);
            ki2Var.setVisibility(0);
        }
    }

    private final void Q(ci9 ci9Var, int i) {
        boolean z;
        kw8 kw8Var = (kw8) ci9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = ((yv8) this.e).n;
        aw8 aw8Var = (aw8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        kw8Var.a(aw8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        kw8Var.c(z2, false);
    }

    private final void R(ci9 ci9Var, int i) {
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
        int i31 = ci9Var.f;
        byte b = 16;
        String str8 = null;
        boolean z9 = false;
        boolean z10 = true;
        if (i31 != 0) {
            if (i31 != 1) {
                if (i31 != 2) {
                    if (i31 != 3) {
                        if (i31 == 5) {
                            View view = ci9Var.a;
                            pie pieVar = (pie) view;
                            if (view.getTag() != null && ((Integer) ci9Var.a.getTag()).intValue() == i) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            ci9Var.a.setTag(Integer.valueOf(i));
                            pieVar.setPrioritizeTitleOverValue(false);
                            i24 = ((PrivacySettingsActivity) this.e).autoDeleteMesages;
                            PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.e;
                            if (i == i24) {
                                int i32 = privacySettingsActivity.getUserConfig().t0;
                                if (i32 == -1) {
                                    str7 = null;
                                    z9 = true;
                                } else {
                                    if (i32 > 0) {
                                        M03 = fj6.c0(i32 * 60);
                                    } else {
                                        M03 = fj6.M0(2131746971, "PasswordOff");
                                    }
                                    str7 = M03;
                                }
                                pieVar.u(fj6.M0(2131753804, "AutoDeleteMessages"), str7, true, 2131232032, true);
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
                                                            str = fj6.M0(2131753636, "BlockedEmpty");
                                                        } else if (i33 > 0) {
                                                            str = String.format(fj6.D0().y, "%d", Integer.valueOf(i33));
                                                        } else {
                                                            z9 = true;
                                                            str = str9;
                                                        }
                                                        pieVar.u(fj6.M0(2131753635, "BlockedUsers"), str, true, 2131232034, true);
                                                    }
                                                } else {
                                                    if (apa.q.length() != 0) {
                                                        M02 = fj6.M0(2131746970, null);
                                                    } else {
                                                        M02 = fj6.M0(2131746971, null);
                                                    }
                                                    pieVar.u(fj6.M0(2131747189, null), M02, true, 2131232050, true);
                                                }
                                            } else {
                                                ArrayList arrayList = privacySettingsActivity4.e;
                                                if (arrayList == null) {
                                                    z9 = true;
                                                    str2 = str9;
                                                } else if (arrayList.size() == 1 && pieVar.c.getPaint().measureText(((mkc) ((PrivacySettingsActivity) this.e).e.get(0)).name) < nm.q.x / 3.0f) {
                                                    str2 = ((mkc) ((PrivacySettingsActivity) this.e).e.get(0)).name;
                                                } else if (((PrivacySettingsActivity) this.e).e.size() > 0) {
                                                    str2 = ((PrivacySettingsActivity) this.e).e.size() + "";
                                                } else {
                                                    str2 = fj6.M0(2131746971, null);
                                                }
                                                pieVar.u(fj6.M0(2131747183, null), str2, true, 2131232047, true);
                                            }
                                        } else {
                                            j6d j6dVar = privacySettingsActivity3.d;
                                            int i34 = 2131231774;
                                            if (j6dVar == null) {
                                                i30 = 2131231774;
                                                z9 = true;
                                                str4 = str9;
                                            } else {
                                                if (j6dVar.has_password) {
                                                    i34 = 2131231775;
                                                    str3 = fj6.M0(2131746970, null);
                                                } else {
                                                    str3 = fj6.M0(2131746971, null);
                                                }
                                                i30 = i34;
                                                str4 = str3;
                                            }
                                            pieVar.u(fj6.M0(2131743353, null), str4, true, i30, true);
                                        }
                                    } else {
                                        j6d j6dVar2 = privacySettingsActivity2.d;
                                        if (j6dVar2 == null) {
                                            z8 = true;
                                            str5 = str9;
                                        } else {
                                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(j6dVar2.login_email_pattern);
                                            int indexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.indexOf(42);
                                            int lastIndexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.lastIndexOf(42);
                                            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                                ?? obj = new Object();
                                                obj.a |= 256;
                                                obj.b = indexOf;
                                                int i35 = lastIndexOf + 1;
                                                obj.c = i35;
                                                valueOf.setSpan(new pke(obj, 0), indexOf, i35, 0);
                                            }
                                            z8 = false;
                                            str5 = valueOf;
                                        }
                                        pieVar.setPrioritizeTitleOverValue(true);
                                        String M04 = fj6.M0(2131751125, null);
                                        pieVar.y = pieVar.getDefaultImageLeft();
                                        pieVar.s = pieVar.c(false);
                                        bwa bwaVar = pieVar.a;
                                        bwaVar.l(M04, false);
                                        bwaVar.i(null);
                                        bwa bwaVar2 = pieVar.d;
                                        bwaVar2.setVisibility(0);
                                        bwaVar2.l(str5, false);
                                        pieVar.c.setVisibility(8);
                                        pieVar.h.setVisibility(8);
                                        lc9 lc9Var = pieVar.e;
                                        lc9Var.setVisibility(0);
                                        lc9Var.setTranslationX(0.0f);
                                        lc9Var.setTranslationY(0.0f);
                                        lc9Var.setPadding(0, nm.M(7.0f), 0, 0);
                                        lc9Var.setImageResource(2131232040);
                                        pieVar.r = true;
                                        pieVar.setWillNotDraw(false);
                                        Switch r1 = pieVar.f;
                                        if (r1 != null) {
                                            r1.setVisibility(8);
                                        }
                                        an anVar = pieVar.P;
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
                                            str6 = String.format(fj6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).getMessagesController().a));
                                        }
                                    } else {
                                        str6 = String.format(fj6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).e0.q0()));
                                    }
                                    ((PrivacySettingsActivity) this.e).getMessagesController().a = ((PrivacySettingsActivity) this.e).e0.q0();
                                    pieVar.u(fj6.M0(2131745074, null), str6, true, 2131232038, false);
                                }
                            }
                            pieVar.h(16, z9, z7);
                            return;
                        }
                        return;
                    }
                    tie tieVar = (tie) ci9Var.a;
                    i20 = ((PrivacySettingsActivity) this.e).secretWebpageRow;
                    if (i != i20) {
                        i21 = ((PrivacySettingsActivity) this.e).contactsSyncRow;
                        if (i != i21) {
                            i22 = ((PrivacySettingsActivity) this.e).contactsSuggestRow;
                            if (i != i22) {
                                i23 = ((PrivacySettingsActivity) this.e).newChatsRow;
                                if (i == i23) {
                                    tieVar.f(fj6.M0(2131754124, "ArchiveAndMute"), ((PrivacySettingsActivity) this.e).a0, false);
                                    return;
                                }
                                return;
                            }
                            tieVar.f(fj6.M0(2131743827, "SuggestContacts"), ((PrivacySettingsActivity) this.e).Z, false);
                            return;
                        }
                        tieVar.f(fj6.M0(2131743713, "SyncContacts"), ((PrivacySettingsActivity) this.e).X, true);
                        return;
                    }
                    String M05 = fj6.M0(2131745213, "SecretWebPage");
                    if (((PrivacySettingsActivity) this.e).getMessagesController().E2 != 1) {
                        z10 = false;
                    }
                    tieVar.f(M05, z10, false);
                    return;
                }
                bm5 bm5Var = (bm5) ci9Var.a;
                PrivacySettingsActivity privacySettingsActivity5 = (PrivacySettingsActivity) this.e;
                if (i == privacySettingsActivity5.f) {
                    bm5Var.setText(fj6.M0(2131746302, "PrivacyTitle"));
                    return;
                } else if (i == 0) {
                    bm5Var.setText(fj6.M0(2131745205, "SecurityTitle"));
                    return;
                } else if (i == privacySettingsActivity5.H) {
                    bm5Var.setText(fj6.M0(2131751441, "DeleteMyAccount"));
                    return;
                } else if (i == privacySettingsActivity5.Q) {
                    bm5Var.setText(fj6.M0(2131745224, "SecretChat"));
                    return;
                } else if (i == privacySettingsActivity5.J) {
                    bm5Var.setText(fj6.M0(2131746383, "PrivacyBots"));
                    return;
                } else if (i == privacySettingsActivity5.O) {
                    bm5Var.setText(fj6.M0(2131751703, "Contacts"));
                    return;
                } else if (i == privacySettingsActivity5.x) {
                    bm5Var.setText(fj6.M0(2131747886, "NewChatsFromNonContacts"));
                    return;
                } else {
                    return;
                }
            }
            fje fjeVar = (fje) ci9Var.a;
            PrivacySettingsActivity privacySettingsActivity6 = (PrivacySettingsActivity) this.e;
            if (i == privacySettingsActivity6.I) {
                fjeVar.setText(fj6.M0(2131751520, "DeleteAccountHelp"));
                return;
            } else if (i == privacySettingsActivity6.r) {
                fjeVar.setText(fj6.M0(2131749023, "GroupsAndChannelsHelp"));
                return;
            } else if (i == privacySettingsActivity6.w) {
                fjeVar.setText(fj6.M0(2131745075, "SessionsSettingsInfo"));
                return;
            } else if (i == privacySettingsActivity6.R) {
                fjeVar.setText(fj6.M0(2131745212, "SecretWebPageInfo"));
                return;
            } else if (i == privacySettingsActivity6.M) {
                fjeVar.setText(fj6.M0(2131746382, "PrivacyBotsInfo"));
                return;
            } else if (i == privacySettingsActivity6.h) {
                fjeVar.setText(fj6.M0(2131746349, null));
                return;
            } else if (i == privacySettingsActivity6.P) {
                fjeVar.setText(fj6.M0(2131743825, "SuggestContactsInfo"));
                return;
            } else if (i == privacySettingsActivity6.y) {
                fjeVar.setText(fj6.M0(2131754123, "ArchiveAndMuteInfo"));
                return;
            } else {
                return;
            }
        }
        if (ci9Var.a.getTag() != null && ((Integer) ci9Var.a.getTag()).intValue() == i) {
            z = true;
        } else {
            z = false;
        }
        ci9Var.a.setTag(Integer.valueOf(i));
        nke nkeVar = (nke) ci9Var.a;
        nkeVar.setBetterLayout(true);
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
                    nkeVar.c(fj6.M0(2131746348, "PrivacyLastSeen"), str8, false, true);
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
                                                            String M06 = fj6.M0(i36, null);
                                                            if (((PrivacySettingsActivity) this.e).getMessagesController().r4.F2.f && !((PrivacySettingsActivity) this.e).getMessagesController().r4.c2.f) {
                                                                H0 = fj6.M0(2131746343, null);
                                                            } else {
                                                                H0 = ((PrivacySettingsActivity) this.e).H0(fj6.M0(2131746343, null));
                                                            }
                                                            i18 = ((PrivacySettingsActivity) this.e).musicRow;
                                                            if (i18 != -1) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            nkeVar.c(H0, M06, false, z3);
                                                        } else if (i != privacySettingsActivity17.K) {
                                                            i14 = privacySettingsActivity17.deleteAccountRow;
                                                            PrivacySettingsActivity privacySettingsActivity18 = (PrivacySettingsActivity) this.e;
                                                            if (i != i14) {
                                                                i15 = privacySettingsActivity18.paymentsClearRow;
                                                                if (i == i15) {
                                                                    nkeVar.b(fj6.M0(2131746330, "PrivacyPaymentsClear"), true);
                                                                } else {
                                                                    PrivacySettingsActivity privacySettingsActivity19 = (PrivacySettingsActivity) this.e;
                                                                    if (i != privacySettingsActivity19.L) {
                                                                        i16 = privacySettingsActivity19.secretMapRow;
                                                                        if (i != i16) {
                                                                            i17 = ((PrivacySettingsActivity) this.e).contactsDeleteRow;
                                                                            if (i == i17) {
                                                                                nkeVar.b(fj6.M0(2131743711, "SyncContactsDelete"), true);
                                                                            }
                                                                        } else {
                                                                            int i37 = apa.j0;
                                                                            if (i37 != 0) {
                                                                                if (i37 != 1) {
                                                                                    if (i37 != 2) {
                                                                                        M0 = fj6.M0(2131748290, "MapPreviewProviderYandex");
                                                                                    } else {
                                                                                        M0 = fj6.M0(2131748293, "MapPreviewProviderNobody");
                                                                                    }
                                                                                } else {
                                                                                    M0 = fj6.M0(2131748294, "MapPreviewProviderGoogle");
                                                                                }
                                                                            } else {
                                                                                M0 = fj6.M0(2131748292, "MapPreviewProviderTelegram");
                                                                            }
                                                                            nkeVar.c(fj6.M0(2131748295, "MapPreviewProvider"), M0, ((PrivacySettingsActivity) this.e).V, true);
                                                                            ((PrivacySettingsActivity) this.e).V = false;
                                                                        }
                                                                    } else {
                                                                        nkeVar.b(fj6.M0(2131746395, null), true);
                                                                    }
                                                                }
                                                            } else {
                                                                if (privacySettingsActivity18.getContactsController().K != 2) {
                                                                    z2 = true;
                                                                } else {
                                                                    int i38 = ((PrivacySettingsActivity) this.e).getContactsController().L;
                                                                    if (i38 <= 182) {
                                                                        str8 = fj6.G(i38 / 30, "Months", new Object[0]);
                                                                    } else if (i38 == 365) {
                                                                        str8 = fj6.G(12, "Months", new Object[0]);
                                                                    } else if (i38 == 548) {
                                                                        str8 = fj6.G(18, "Months", new Object[0]);
                                                                    } else if (i38 == 730) {
                                                                        str8 = fj6.G(24, "Months", new Object[0]);
                                                                    } else if (i38 > 30) {
                                                                        str8 = fj6.G((int) Math.round(i38 / 30.0d), "Months", new Object[0]);
                                                                    } else {
                                                                        str8 = fj6.G(i38, "Days", new Object[0]);
                                                                    }
                                                                    z2 = false;
                                                                }
                                                                nkeVar.c(fj6.M0(2131751518, "DeleteAccountIfAwayFor3"), str8, ((PrivacySettingsActivity) this.e).U, false);
                                                                ((PrivacySettingsActivity) this.e).U = false;
                                                            }
                                                        } else {
                                                            nkeVar.b(fj6.M0(2131743652, "TelegramPassport"), true);
                                                        }
                                                    } else {
                                                        if (privacySettingsActivity16.getContactsController().t(8)) {
                                                            I0 = null;
                                                            z4 = true;
                                                            b = 30;
                                                        } else {
                                                            if (!((PrivacySettingsActivity) this.e).getUserConfig().p()) {
                                                                I0 = fj6.M0(2131747285, null);
                                                            } else {
                                                                I0 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 8);
                                                            }
                                                            z4 = false;
                                                        }
                                                        SpannableStringBuilder H02 = ((PrivacySettingsActivity) this.e).H0(fj6.M0(2131746291, null));
                                                        i19 = ((PrivacySettingsActivity) this.e).noncontactsRow;
                                                        if (i19 != -1) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        nkeVar.c(H02, I0, false, z5);
                                                        ane.s(nkeVar.getValueImageView(), yle.g6, null, PorterDuff.Mode.MULTIPLY);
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
                                                    nkeVar.c(fj6.M0(2131746370, "PrivacyForwards"), str8, false, true);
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
                                                nkeVar.c(fj6.M0(2131746362, null), I02, false, true);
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
                                            nkeVar.c(fj6.M0(2131746393, null), I03, false, true);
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
                                        nkeVar.c(fj6.M0(2131746337, null), I04, false, true);
                                    }
                                } else {
                                    if (privacySettingsActivity11.getContactsController().t(9)) {
                                        z6 = true;
                                        b = 30;
                                    } else {
                                        str8 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 9);
                                        z6 = false;
                                    }
                                    nkeVar.c(fj6.M0(2131746400, "PrivacyBio"), str8, false, true);
                                }
                            } else {
                                if (privacySettingsActivity10.getContactsController().t(4)) {
                                    z6 = true;
                                    b = 30;
                                } else {
                                    str8 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 4);
                                    z6 = false;
                                }
                                nkeVar.c(fj6.M0(2131746310, "PrivacyProfilePhoto"), str8, false, true);
                            }
                        } else {
                            if (privacySettingsActivity9.getContactsController().t(2)) {
                                z6 = true;
                                b = 30;
                            } else {
                                str8 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 2);
                                z6 = false;
                            }
                            nkeVar.c(fj6.M0(2131752539, "Calls"), str8, false, true);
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
                        nkeVar.c(fj6.M0(2131746350, null), I05, false, false);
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
                nkeVar.c(fj6.M0(2131746323, "PrivacyPhone"), str8, false, true);
            }
            z9 = z6;
        } else {
            nkeVar.b(fj6.M0(2131742222, "WebSessionsTitle"), false);
        }
        nkeVar.r = z9;
        nkeVar.H = b;
        if (!z) {
            if (z9) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            nkeVar.y = f;
        } else {
            nkeVar.I = true;
        }
        nkeVar.invalidate();
    }

    private final void S(ci9 ci9Var, int i) {
        String M0;
        String M02;
        xx8 xx8Var = (xx8) this.e;
        boolean z = xx8Var.H;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        bm5 bm5Var = (bm5) view;
                        if (i == xx8Var.n) {
                            if (z) {
                                bm5Var.setText(fj6.G(xx8Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                bm5Var.setText(fj6.M0(2131746373, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                br6 br6Var = (br6) view;
                br6Var.a(yle.p6, yle.o6);
                if (z) {
                    br6Var.b(2131232114, 5, fj6.M0(2131753646, null), false);
                    return;
                } else {
                    fj6.M0(2131746401, null);
                    throw null;
                }
            }
            fje fjeVar = (fje) view;
            if (i == xx8Var.h) {
                if (z) {
                    fjeVar.setFixedSize(0);
                    fjeVar.setText(fj6.M0(2131753631, null));
                    return;
                }
                fjeVar.setFixedSize(8);
                fjeVar.setText(null);
                return;
            } else if (i == xx8Var.w) {
                fjeVar.setFixedSize(12);
                fjeVar.setText("");
                return;
            } else {
                return;
            }
        }
        fr6 fr6Var = (fr6) view;
        if (z) {
            long keyAt = xx8Var.getMessagesController().C0.keyAt(i - xx8Var.r);
            fr6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                k2d b2 = xx8Var.getMessagesController().b2(Long.valueOf(keyAt));
                if (b2 != null) {
                    if (b2.bot) {
                        M02 = fj6.M0(2131753111, null).substring(0, 1).toUpperCase() + fj6.M0(2131753111, null).substring(1);
                    } else {
                        String str = b2.phone;
                        if (str != null && str.length() != 0) {
                            M02 = mob.l(new StringBuilder("+"), b2.phone, kh8.g());
                        } else {
                            M02 = fj6.M0(2131747364, null);
                        }
                    }
                    if (i != xx8Var.s - 1) {
                        z2 = true;
                    }
                    fr6Var.c(b2, null, M02, z2);
                    return;
                }
                return;
            }
            bxb O0 = xx8Var.getMessagesController().O0(Long.valueOf(-keyAt));
            if (O0 != null) {
                int i3 = O0.participants_count;
                if (i3 != 0) {
                    M0 = fj6.G(i3, "Members", new Object[0]);
                } else if (O0.has_geo) {
                    M0 = fj6.M0(2131748248, null);
                } else if (!qe2.t0(O0)) {
                    M0 = fj6.M0(2131748247, null);
                } else {
                    M0 = fj6.M0(2131748244, null);
                }
                if (i != xx8Var.s - 1) {
                    z2 = true;
                }
                fr6Var.c(O0, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    private final void T(ci9 ci9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                nke nkeVar = (nke) view;
                ane.X(nkeVar.getTextView(), yle.A6, null);
                if (i == ProxyListActivity.h0(proxyListActivity)) {
                    String M0 = fj6.M0(2131754384, null);
                    if (proxyListActivity.H == -1) {
                        z2 = false;
                    }
                    nkeVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.H) {
                    ane.X(nkeVar.getTextView(), yle.j7, null);
                    nkeVar.b(fj6.M0(2131751503, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                bm5 bm5Var = (bm5) view;
                if (i == proxyListActivity.h) {
                    bm5Var.setText(fj6.M0(2131746136, null));
                    return;
                }
                return;
            case 3:
                tie tieVar = (tie) view;
                if (i == ProxyListActivity.i0(proxyListActivity)) {
                    String M02 = fj6.M0(2131743198, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    tieVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    tieVar.f(fj6.M0(2131743200, null), apa.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                fje fjeVar = (fje) view;
                if (i == proxyListActivity.y) {
                    fjeVar.setText(fj6.M0(2131746134, null));
                    return;
                }
                return;
            case 5:
                p79 p79Var = (p79) view;
                zoa zoaVar = (zoa) arrayList2.get(i - proxyListActivity.n);
                p79Var.setProxy(zoaVar);
                if (apa.x1 == zoaVar) {
                    z = true;
                } else {
                    z = false;
                }
                p79Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                p79Var.h = contains;
                p79Var.f.a(contains, false);
                p79Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    xwa xwaVar = (xwa) view;
                    ArrayList arrayList3 = new ArrayList(q79.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = fj6.a0(null, null, 2131746133, arrayList3.get(i3));
                    }
                    xwaVar.setCallback(new s98((byte) 18));
                    xwaVar.b(apa.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void U(ci9 ci9Var, int i) {
        re9 re9Var = (re9) this.e;
        if (d(i) != 1) {
            return;
        }
        lsb lsbVar = (lsb) re9Var.getMediaDataController().h.get(i - re9Var.d);
        ((zc0) ci9Var.a).a(lsbVar, lsbVar.reaction.contains(zz6.e0(re9.i0(re9Var)).T()), re9.j0(re9Var));
    }

    private final void V(ci9 ci9Var, int i) {
        int i2;
        String G;
        int i3 = ci9Var.f;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 5) {
                        View view = ci9Var.a;
                        if (i3 != 6) {
                            gja gjaVar = (gja) view;
                            SessionsActivity sessionsActivity = (SessionsActivity) this.e;
                            if (i == sessionsActivity.y) {
                                isb isbVar = sessionsActivity.h;
                                isb isbVar2 = isbVar;
                                if (isbVar == null) {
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
                                        boolean z2 = z21.a;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(tLObject.app_version);
                                        sb2.append(" beta");
                                        tLObject.app_version = sb2.toString();
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    tLObject.country = "";
                                    tLObject.region = "";
                                    tLObject.ip = "";
                                    isbVar2 = tLObject;
                                }
                                if (!((SessionsActivity) this.e).d.isEmpty() || !((SessionsActivity) this.e).e.isEmpty() || ((SessionsActivity) this.e).T != -1) {
                                    z = true;
                                }
                                gjaVar.c(isbVar2, z);
                                return;
                            }
                            int i4 = sessionsActivity.N;
                            if (i >= i4 && i < sessionsActivity.O) {
                                TLObject tLObject2 = (TLObject) sessionsActivity.d.get(i - i4);
                                if (i != ((SessionsActivity) this.e).O - 1) {
                                    z = true;
                                }
                                gjaVar.c(tLObject2, z);
                                return;
                            }
                            int i5 = sessionsActivity.P;
                            if (i >= i5 && i < sessionsActivity.Q) {
                                int i6 = i - i5;
                                ArrayList arrayList = sessionsActivity.f;
                                if (arrayList != null && i6 >= 0 && i6 < arrayList.size()) {
                                    xzb xzbVar = (xzb) ((SessionsActivity) this.e).f.get(i6);
                                    SessionsActivity sessionsActivity2 = (SessionsActivity) this.e;
                                    if (i != sessionsActivity2.Q - 1 && i != sessionsActivity2.O - 1) {
                                        z = true;
                                    }
                                    gjaVar.c(xzbVar, z);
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
                                gjaVar.c(tLObject3, z);
                                return;
                            }
                            return;
                        }
                        nke nkeVar = (nke) view;
                        int i8 = ((SessionsActivity) this.e).s;
                        if (i8 > 30 && i8 <= 183) {
                            G = fj6.G(i8 / 30, "Months", new Object[0]);
                        } else if (i8 == 365) {
                            G = fj6.G(i8 / 365, "Years", new Object[0]);
                        } else {
                            G = fj6.G(i8 / 7, "Weeks", new Object[0]);
                        }
                        nkeVar.c(fj6.M0(2131748914, null), G, true, false);
                        return;
                    }
                    return;
                }
                bm5 bm5Var = (bm5) ci9Var.a;
                SessionsActivity sessionsActivity3 = (SessionsActivity) this.e;
                if (i == sessionsActivity3.x) {
                    bm5Var.setText(fj6.M0(2131751616, null));
                    return;
                } else if (i == sessionsActivity3.M) {
                    if (!sessionsActivity3.w) {
                        bm5Var.setText(fj6.M0(2131747298, null));
                        return;
                    } else {
                        bm5Var.setText(fj6.M0(2131747295, null));
                        return;
                    }
                } else if (i == sessionsActivity3.I) {
                    bm5Var.setText(fj6.M0(2131748345, null));
                    return;
                } else if (i == sessionsActivity3.W) {
                    bm5Var.setText(fj6.M0(2131743621, null));
                    return;
                } else {
                    return;
                }
            }
            fje fjeVar = (fje) ci9Var.a;
            fjeVar.setFixedSize(0);
            SessionsActivity sessionsActivity4 = (SessionsActivity) this.e;
            if (i == sessionsActivity4.H) {
                if (!sessionsActivity4.w) {
                    fjeVar.setText(fj6.M0(2131751997, null));
                    return;
                } else {
                    fjeVar.setText(fj6.M0(2131751996, null));
                    return;
                }
            } else if (i == sessionsActivity4.R) {
                if (!sessionsActivity4.w) {
                    if (sessionsActivity4.d.isEmpty()) {
                        fjeVar.setText("");
                        return;
                    } else {
                        fjeVar.setText(fj6.M0(2131745077, null));
                        return;
                    }
                }
                fjeVar.setText(fj6.M0(2131743618, null));
                return;
            } else if (i == sessionsActivity4.L) {
                fjeVar.setText(fj6.M0(2131748344, null));
                return;
            } else if (i == sessionsActivity4.U || i == sessionsActivity4.X || i == sessionsActivity4.S) {
                fjeVar.setText("");
                fjeVar.setFixedSize(12);
                return;
            } else {
                return;
            }
        }
        pie pieVar = (pie) ci9Var.a;
        i2 = ((SessionsActivity) this.e).terminateAllSessionsRow;
        if (i == i2) {
            int i9 = yle.j7;
            pieVar.g(i9, i9);
            pieVar.setTag(Integer.valueOf(i9));
            if (!((SessionsActivity) this.e).w) {
                pieVar.o(2131232083, fj6.M0(2131743623, null), false);
            } else {
                pieVar.o(2131232083, fj6.M0(2131743622, null), false);
            }
        } else if (i == ((SessionsActivity) this.e).T) {
            int i10 = yle.k6;
            pieVar.g(i10, i10);
            pieVar.setTag(Integer.valueOf(i10));
            pieVar.o(2131232335, fj6.M0(2131753848, null), !((SessionsActivity) this.e).d.isEmpty());
        }
    }

    private final void W(ci9 ci9Var, int i) {
        TextView textView;
        kta ktaVar = (kta) this.e;
        int i2 = ci9Var.f;
        if (i2 != 0) {
            if (i2 == 1 && (textView = ktaVar.n1) != null) {
                textView.setText(fj6.a0("SharingLiveLocationTitle", null, 2131744915, fj6.G(zk6.g(), "Chats", new Object[0])));
                return;
            }
            return;
        }
        ((hta) ci9Var.a).setDialog(kta.z0(i - 1));
    }

    private final void X(ci9 ci9Var, int i) {
        pt ptVar = (pt) ci9Var.a;
        ArrayList arrayList = ((neb) this.e).c;
        juc jucVar = (juc) arrayList.get(i);
        boolean z = true;
        if (i == arrayList.size() - 1) {
            z = false;
        }
        ptVar.b(jucVar, z);
    }

    private final void Y(ci9 ci9Var, int i) {
        String str;
        lpb lpbVar = (lpb) ci9Var.a;
        mpb mpbVar = (mpb) this.d;
        ArrayList arrayList = mpbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((vz6) arrayList.get(i)).a;
        }
        int direction = mpbVar.getDirection();
        int i2 = lpb.h;
        lpbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = lpbVar.b;
                if (!(drawable instanceof cn) || ((cn) drawable).h() != parseLong) {
                    lpbVar.setImageDrawable(cn.m(t9f.w0, parseLong, null, lpbVar.f.d()));
                }
            } catch (Exception unused) {
                lpbVar.setImageDrawable(null);
            }
        } else {
            lpbVar.setImageDrawable(oz3.f(str));
        }
        if (lpbVar.d != direction) {
            lpbVar.d = direction;
            lpbVar.requestLayout();
        }
    }

    private final void Z(ci9 ci9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (ci9Var.f == 0) {
            yi3 yi3Var = (yi3) ci9Var.a;
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            yi3Var.w2 = z;
            yi3Var.setDialog((ti3) arrayList.get(i));
        }
    }

    private final ci9 a0(ViewGroup viewGroup, int i) {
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
                            frameLayout2.x = t9f.w0;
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
                                boolean z2 = fj6.a0;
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
                                frameLayout2.addView(linearLayout, euh.d(-1, 30.0f, i23, f6, 11.0f, i20, 0.0f));
                                sd0 sd0Var = new sd0((ule) null);
                                frameLayout2.n = sd0Var;
                                sd0Var.s(nm.M(10.0f));
                                cg0 cg0Var = new cg0(context);
                                frameLayout2.h = cg0Var;
                                cg0Var.setRoundRadius(nm.M(10.0f));
                                boolean z3 = fj6.a0;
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
                                frameLayout2.addView(cg0Var, euh.d(20, 20.0f, i24, f7, 13.0f, i18, 0.0f));
                            } else {
                                cg0 cg0Var2 = new cg0(context);
                                frameLayout2.f = cg0Var2;
                                cg0Var2.setRoundRadius(nm.M(10.0f));
                                boolean z4 = fj6.a0;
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
                                frameLayout2.addView(cg0Var2, euh.d(42, 42.0f, i25, f8, 9.0f, i4, 0.0f));
                                frameLayout2.n = new sd0((ule) null);
                                cg0 cg0Var3 = new cg0(context);
                                frameLayout2.h = cg0Var3;
                                cg0Var3.setRoundRadius(nm.M(10.0f));
                                boolean z5 = fj6.a0;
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
                                frameLayout2.addView(cg0Var3, euh.d(42, 42.0f, i26, f9, 9.0f, i18, 0.0f));
                                boolean z6 = fj6.a0;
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
                                frameLayout2.addView(linearLayout, euh.d(-1, 30.0f, i27, f10, 6.333f, i20, 0.0f));
                            }
                            TextView textView = new TextView(context);
                            frameLayout2.b = textView;
                            int i28 = yle.A6;
                            ane.X(textView, i28, null);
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
                            if (fj6.a0) {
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
                            if (fj6.a0) {
                                i10 = 3;
                            } else {
                                i10 = 5;
                            }
                            textView2.setGravity(i10 | 48);
                            if (fj6.a0) {
                                linearLayout.addView(textView2, euh.t(-2, -1, 51, 0, 2, 0, 0));
                                linearLayout.addView(textView, euh.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
                            } else {
                                linearLayout.addView(textView, euh.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                                linearLayout.addView(textView2, euh.t(-2, -1, 53, 0, 2, 0, 0));
                            }
                            if (fj6.a0) {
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
                            ane.X(textView3, i28, null);
                            if (!z) {
                                f3 = 13.0f;
                            } else {
                                f3 = 14.0f;
                            }
                            nu8.x(textView3, 1, f3, 1, 1);
                            textView3.setSingleLine(true);
                            textView3.setEllipsize(truncateAt);
                            if (fj6.a0) {
                                i11 = 5;
                            } else {
                                i11 = 3;
                            }
                            textView3.setGravity(i11 | 48);
                            if (fj6.a0) {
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
                            frameLayout2.addView(textView3, euh.d(-1, -2.0f, i29, f12, f4, f13, 0.0f));
                            TextView textView4 = new TextView(context);
                            frameLayout2.e = textView4;
                            ane.X(textView4, yle.u6, null);
                            if (z) {
                                f11 = 14.0f;
                            }
                            nu8.x(textView4, 1, f11, 1, 1);
                            textView4.setSingleLine(true);
                            textView4.setEllipsize(truncateAt);
                            if (fj6.a0) {
                                i13 = 5;
                            } else {
                                i13 = 3;
                            }
                            textView4.setGravity(i13 | 48);
                            if (fj6.a0) {
                                i22 = 5;
                            }
                            int i30 = i22 | 48;
                            if (!z) {
                                f5 = 46.0f;
                            } else {
                                f5 = 59.0f;
                            }
                            frameLayout2.addView(textView4, euh.d(-1, -2.0f, i30, f12, f5, f13, 0.0f));
                            frameLayout = frameLayout2;
                        } else {
                            frameLayout = new nke(context);
                        }
                    } else {
                        frameLayout = new zka(sessionsActivity, context);
                    }
                } else {
                    frameLayout = new bm5(context);
                }
            } else {
                frameLayout = new fje(context);
            }
        } else {
            frameLayout = new pie(context);
        }
        return new ci9(frameLayout);
    }

    @Override
    public final void A(ci9 ci9Var) {
        switch (this.c) {
            case 1:
                View view = ci9Var.a;
                if (view instanceof fr6) {
                    ((fr6) view).a();
                    return;
                }
                return;
            case 11:
                View view2 = ci9Var.a;
                if (view2 instanceof fr6) {
                    ((fr6) view2).a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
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
                int b2 = ci9Var.b();
                p82 p82Var = (p82) obj;
                if (b2 != p82Var.J0 && b2 != p82Var.V0 && b2 != p82Var.Q0 && b2 != p82Var.U0 && b2 != p82Var.R0 && b2 != p82Var.W0 && b2 != p82Var.S0 && b2 != p82Var.T0 && b2 != p82Var.X0 && b2 != p82Var.Y0 && b2 != p82Var.c1.b && b2 != p82Var.b1.b && b2 != p82Var.a1) {
                    return false;
                }
                return true;
            case 1:
                int i29 = ci9Var.f;
                if (i29 != 0 && i29 != 2) {
                    return false;
                }
                return true;
            case 2:
                return true;
            case 3:
                int b3 = ci9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b3 != DataAutoDownloadActivity.j0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.m0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.i0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.k0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 4:
                int b4 = ci9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s && b4 != DataSettingsActivity.n0(dataSettingsActivity) && b4 != dataSettingsActivity.w && b4 != DataSettingsActivity.i0(dataSettingsActivity) && b4 != DataSettingsActivity.h0(dataSettingsActivity) && b4 != dataSettingsActivity.I && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.J && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.O && b4 != dataSettingsActivity.N && b4 != dataSettingsActivity.n && b4 != DataSettingsActivity.l0(dataSettingsActivity) && b4 != DataSettingsActivity.m0(dataSettingsActivity) && b4 != DataSettingsActivity.k0(dataSettingsActivity) && b4 != DataSettingsActivity.j0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 5:
            case 6:
                return true;
            case 7:
                if (nu8.G(3)[ci9Var.f] != 1) {
                    return false;
                }
                return true;
            case 8:
                int b5 = ci9Var.b();
                tj5 tj5Var = (tj5) obj;
                if (b5 != tj5Var.r && b5 != tj5Var.n && b5 != tj5Var.s && b5 != 0) {
                    return false;
                }
                return true;
            case 9:
                return true;
            case 10:
                int b6 = ci9Var.b();
                np6 np6Var = (np6) obj;
                if (b6 != np6Var.c && b6 != np6Var.d && b6 != np6Var.e && b6 != np6Var.f && b6 != np6Var.h && b6 != np6Var.r) {
                    return false;
                }
                return true;
            case 11:
                int b7 = ci9Var.b();
                sr6 sr6Var = (sr6) obj;
                if (sr6Var.U != b7 && sr6Var.y != b7 && ((b7 < sr6Var.H || b7 >= sr6Var.I) && ((b7 < sr6Var.L || b7 >= sr6Var.M) && b7 != sr6Var.R && (b7 < sr6Var.Y || b7 >= sr6Var.Z)))) {
                    return false;
                }
                return true;
            case 12:
                int b8 = ci9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b8 == notificationsSettingsActivity.y || b8 == notificationsSettingsActivity.H || b8 == notificationsSettingsActivity.I || b8 == notificationsSettingsActivity.O || b8 == notificationsSettingsActivity.Q || b8 == notificationsSettingsActivity.W || b8 == notificationsSettingsActivity.R || b8 == notificationsSettingsActivity.P || b8 == notificationsSettingsActivity.V || b8 == notificationsSettingsActivity.J || b8 == notificationsSettingsActivity.K || b8 == notificationsSettingsActivity.S || b8 == notificationsSettingsActivity.r || b8 == notificationsSettingsActivity.s || b8 == notificationsSettingsActivity.X || b8 == notificationsSettingsActivity.N) {
                    return false;
                }
                return true;
            case 13:
                int b9 = ci9Var.b();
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
                kj8 kj8Var = (kj8) obj;
                if (kj8Var.N == null) {
                    if (TextUtils.isEmpty(kj8Var.w)) {
                        if (ci9Var.f != 3) {
                            return false;
                        }
                    } else if (ci9Var.b() >= kj8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 17:
                return false;
            case 18:
                return !((aw8) ((yv8) obj).n.d.get(ci9Var.b())).a.current;
            case 19:
                int b10 = ci9Var.b();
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
                int i30 = ci9Var.f;
                if (i30 != 0 && i30 != 2 && i30 != 4) {
                    return false;
                }
                return true;
            case 21:
                int b11 = ci9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b11 != ProxyListActivity.i0(proxyListActivity) && b11 != proxyListActivity.w && b11 != ProxyListActivity.h0(proxyListActivity) && b11 != proxyListActivity.H && (b11 < proxyListActivity.n || b11 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 22:
                int i31 = ci9Var.f;
                if (i31 != 3 && i31 != 2) {
                    return false;
                }
                return true;
            case 23:
                int b12 = ci9Var.b();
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
                if (ci9Var.f != 0) {
                    return false;
                }
                return true;
            case 25:
                return false;
            case 26:
                return true;
            case 27:
                if (ci9Var.f == 1) {
                    return false;
                }
                return true;
            default:
                if (ci9Var.f != 0) {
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
            ProxyListActivity.k0(proxyListActivity).a0(size, N);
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
                return ((p82) obj2).f1;
            case 1:
                ec2 ec2Var = (ec2) obj2;
                if (ec2Var.x && !ec2Var.y) {
                    return 0;
                }
                return ec2Var.Q;
            case 2:
                return ((ArrayList) obj).size();
            case 3:
                return ((DataAutoDownloadActivity) obj2).y;
            case 4:
                return ((DataSettingsActivity) obj2).X;
            case 5:
                return ((cl4) obj2).h.size();
            case 6:
                int size = ((xl4) obj2).t1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 7:
                return ((dq4) obj2).I.size();
            case 8:
                tj5 tj5Var = (tj5) obj2;
                if (tj5Var.e) {
                    return 0;
                }
                return tj5Var.x;
            case 9:
                return ((z26) obj2).r1.size();
            case 10:
                return ((np6) obj2).w;
            case 11:
                return ((sr6) obj2).b0;
            case 12:
                return ((NotificationsSettingsActivity) obj2).Y;
            case 13:
                return ((PasscodeActivity) obj2).T;
            case 14:
                wh8 wh8Var = (wh8) obj2;
                ArrayList arrayList = wh8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / wh8Var.n);
            case 15:
                return ((cj8) obj2).J;
            case 16:
                kj8 kj8Var = (kj8) obj2;
                ArrayList arrayList2 = kj8Var.n;
                ArrayList arrayList3 = kj8Var.f;
                rv6 rv6Var = kj8Var.N;
                if (rv6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(kj8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!kj8Var.s ? 1 : 0);
                }
                return rv6Var.e.size();
            case 17:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                fn8 fn8Var = photoViewer.d;
                if (fn8Var == null || fn8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 18:
                return ((yv8) obj2).n.d.size();
            case 19:
                return ((PrivacySettingsActivity) obj2).S;
            case 20:
                return ((xx8) obj2).e;
            case 21:
                return ((ProxyListActivity) obj2).e;
            case 22:
                re9 re9Var = (re9) obj2;
                int i2 = re9Var.f;
                if (re9Var.e < 0) {
                    i = re9Var.getMediaDataController().h.size();
                }
                return i2 + i + 1;
            case 23:
                return ((SessionsActivity) obj2).V;
            case 24:
                return zk6.g() + 1;
            case 25:
                return ((neb) obj2).c.size();
            case 26:
                ArrayList arrayList4 = ((mpb) obj).x;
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
            zoa zoaVar = (zoa) proxyListActivity.J.get(i - i2);
            if (arrayList.contains(zoaVar)) {
                arrayList.remove(zoaVar);
            } else {
                arrayList.add(zoaVar);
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
                return ((cl4) obj).p0.get(i);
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
                    return ((zoa) proxyListActivity.J.get(i - i4)).hashCode();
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
                        if (tLObject instanceof isb) {
                            hash = Objects.hash(1, Long.valueOf(((isb) tLObject).hash));
                        } else {
                            if (tLObject instanceof y4d) {
                                hash = Objects.hash(1, Long.valueOf(((y4d) tLObject).hash));
                            }
                            hash = Objects.hash(0, -1);
                        }
                    } else {
                        int i6 = sessionsActivity.P;
                        if (i >= i6 && i < sessionsActivity.Q) {
                            hash = Objects.hash(3, Long.valueOf(((xzb) sessionsActivity.f.get(i - i6)).bot_id));
                        } else {
                            int i7 = sessionsActivity.J;
                            if (i >= i7 && i < sessionsActivity.K) {
                                TLObject tLObject2 = (TLObject) sessionsActivity.e.get(i - i7);
                                if (tLObject2 instanceof isb) {
                                    hash = Objects.hash(2, Long.valueOf(((isb) tLObject2).hash));
                                } else {
                                    if (tLObject2 instanceof y4d) {
                                        hash = Objects.hash(2, Long.valueOf(((y4d) tLObject2).hash));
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
                ArrayList arrayList = ((mpb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((vz6) arrayList.get(i)).a.hashCode();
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
                p82 p82Var = (p82) obj;
                if (i == p82Var.Q0 || i == p82Var.U0 || i == p82Var.V0 || i == p82Var.R0 || i == p82Var.S0 || i == p82Var.T0 || i == p82Var.W0 || i == p82Var.b1.b || i == p82Var.c1.b) {
                    return 10;
                }
                if (i == p82Var.A0 || i == p82Var.H0 || i == p82Var.L0 || i == p82Var.D0) {
                    return 0;
                }
                if (i == p82Var.G0) {
                    return 1;
                }
                if (i == p82Var.K0 || i == p82Var.M0 || i == p82Var.F0 || i == p82Var.Z0) {
                    return 2;
                }
                if (i == p82Var.J0 || i == p82Var.X0 || i == p82Var.a1) {
                    return 3;
                }
                if (i == p82Var.B0) {
                    return 4;
                }
                if (i == p82Var.C0) {
                    return 11;
                }
                if (i == p82Var.E0) {
                    return 7;
                }
                if (i == p82Var.N0 || i == p82Var.O0 || i == p82Var.Y0) {
                    return 6;
                }
                if (i == p82Var.P0) {
                    return 8;
                }
                if (i == 0) {
                    return 9;
                }
                return 5;
            case 1:
                ec2 ec2Var = (ec2) obj;
                if (i == 0) {
                    return 3;
                }
                if (i == ec2Var.J || i == ec2Var.M) {
                    return 2;
                }
                if (i >= ec2Var.K && i < ec2Var.L) {
                    return 0;
                }
                if (i == ec2Var.O) {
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
                return nu8.F(((vp4) ((dq4) obj).I.get(i)).b);
            case 8:
                tj5 tj5Var = (tj5) obj;
                if (i != tj5Var.n && i != tj5Var.s && i != tj5Var.r) {
                    if (i == tj5Var.w || i == tj5Var.h) {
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
                np6 np6Var = (np6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == np6Var.c || i == np6Var.d || i == np6Var.e || i == np6Var.f || i == np6Var.h) {
                    return 1;
                }
                if (i == np6Var.n) {
                    return 2;
                }
                if (i == np6Var.r) {
                    return 3;
                }
                return 4;
            case 11:
                sr6 sr6Var = (sr6) obj;
                if (i == sr6Var.r) {
                    return 0;
                }
                if (i != sr6Var.s && i != sr6Var.P && i != sr6Var.W && i != sr6Var.T) {
                    if (i == sr6Var.w) {
                        return 2;
                    }
                    if (i == sr6Var.y) {
                        return 3;
                    }
                    if (i == sr6Var.x || i == sr6Var.N || i == sr6Var.Q || i == sr6Var.V || i == sr6Var.X) {
                        return 4;
                    }
                    if ((i >= sr6Var.H && i < sr6Var.I) || (i >= sr6Var.L && i < sr6Var.M)) {
                        return 5;
                    }
                    if (i == sr6Var.J) {
                        return 6;
                    }
                    if (i == sr6Var.O) {
                        return 7;
                    }
                    if (i == sr6Var.R) {
                        return 8;
                    }
                    if (i == sr6Var.S) {
                        return 9;
                    }
                    if (i == sr6Var.U) {
                        return 10;
                    }
                    if (i >= sr6Var.Y && i < sr6Var.Z) {
                        return 10;
                    }
                    if (i == sr6Var.K) {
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
                cj8 cj8Var = (cj8) obj;
                if (i == cj8Var.H || i == cj8Var.I) {
                    return 1;
                }
                return 0;
            case 16:
                kj8 kj8Var = (kj8) obj;
                ArrayList arrayList = kj8Var.f;
                if (kj8Var.c0) {
                    return 2;
                }
                if (kj8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        if (i != kj8Var.n.size()) {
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
                xx8 xx8Var = (xx8) obj;
                if (i == xx8Var.x) {
                    return 4;
                }
                if (i == xx8Var.n) {
                    return 3;
                }
                if (i == xx8Var.f) {
                    return 2;
                }
                if (i == xx8Var.h || i == xx8Var.w) {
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
                re9 re9Var = (re9) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == re9Var.c) {
                    return 2;
                }
                if (i == re9Var.e) {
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
    public final void t(defpackage.ci9 r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n82.t(ci9, int):void");
    }

    @Override
    public final void w(ci9 ci9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 21:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i2 = ci9Var.f;
                View view = ci9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    p79 p79Var = (p79) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != p79Var.h) {
                        p79Var.h = contains;
                        p79Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        p79Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (ci9Var.f == 3 && list.contains(0)) {
                    tie tieVar = (tie) view;
                    if (i == ProxyListActivity.i0(proxyListActivity)) {
                        tieVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        tieVar.setChecked(apa.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(ci9Var, i);
                    return;
                }
            default:
                super.w(ci9Var, i, list);
                return;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        int i2;
        View bm5Var;
        int i3;
        m82 m82Var;
        FrameLayout fr6Var;
        bxb bxbVar;
        xwa xwaVar;
        View tmaVar;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        int i4;
        int i5;
        boolean z;
        View sj5Var;
        aje ajeVar;
        jc6 jc6Var;
        int i6;
        View bm5Var2;
        ule uleVar;
        ule uleVar2;
        ule uleVar3;
        ule uleVar4;
        ule uleVar5;
        View tieVar;
        mi8 mi8Var;
        pie pieVar;
        View nkeVar;
        pie pieVar2;
        FrameLayout frameLayout3;
        View tmaVar2;
        qe9 qe9Var;
        FrameLayout frameLayout4;
        View th6Var;
        View nkeVar2;
        byte b = this.c;
        Object obj = this.e;
        int i7 = 0;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                p82 p82Var = (p82) obj;
                boolean z2 = p82Var.M;
                ule uleVar6 = p82Var.c;
                switch (i) {
                    case 0:
                        i2 = -2;
                        bm5Var = new bm5((Context) obj2, yle.F6, 21, 15, false, p82Var.c);
                        break;
                    case 1:
                        i2 = -2;
                        bm5Var = new tma(context, (y69) null);
                        new wo2(new ColorDrawable(yle.u0(yle.U6, uleVar6)), yle.Y0(context, 2131231238, yle.V6)).x = true;
                        break;
                    case 2:
                        i3 = -2;
                        m82Var = new fje(context, uleVar6);
                        bm5Var = m82Var;
                        i2 = i3;
                        break;
                    case 3:
                        i3 = -2;
                        m82Var = new pie(context, uleVar6);
                        bm5Var = m82Var;
                        i2 = i3;
                        break;
                    case 4:
                    case 11:
                        i3 = -2;
                        j82 j82Var = new j82(this, (Context) obj2, p82Var.a0 ? 1 : 0, p82Var.c, i);
                        if (i == 11 && !z2) {
                            j82Var.setTextRight(98);
                            j82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final n82 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    n82 n82Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((p82) n82Var.e).t0(-2);
                                            return;
                                        case 1:
                                            ((p82) n82Var.e).t0(-3);
                                            return;
                                        default:
                                            ((p82) n82Var.e).m0(view, (ds8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        j82Var.e();
                        j82Var.setIconsColor(yle.i7);
                        j82Var.d(new k82(this, j82Var, i));
                        m82Var = j82Var;
                        bm5Var = m82Var;
                        i2 = i3;
                        break;
                    case 5:
                    default:
                        i3 = -2;
                        m82 m82Var2 = new m82(this, (Context) obj2, p82Var.a0 ? 1 : 0, new View.OnClickListener(this) {
                            public final n82 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                n82 n82Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((p82) n82Var.e).t0(-2);
                                        return;
                                    case 1:
                                        ((p82) n82Var.e).t0(-3);
                                        return;
                                    default:
                                        ((p82) n82Var.e).m0(view, (ds8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, p82Var.c);
                        if (!z2) {
                            m82Var2.setTextRight(140);
                            m82Var2.b().setOnClickListener(new hd1(this, m82Var2, (byte) 12));
                        }
                        int i8 = yle.i7;
                        m82Var2.setIconsColor(i8);
                        ki2 ki2Var = m82Var2.r;
                        if (ki2Var != null) {
                            ki2Var.getCheckBoxBase().i(nm.M(6.0f));
                            CheckBoxBase checkBoxBase = ki2Var.getCheckBoxBase();
                            float f = m82Var2.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        m82Var2.getCheckBox().b(-1, i8, yle.e7);
                        m82Var2.d(new q00(this, m82Var2, (byte) 2));
                        m82Var2.setShowNextButton(true);
                        EditTextBoldCursor textView = m82Var2.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new zg(this, m82Var2, (byte) 2));
                        textView.setOnKeyListener(new x6(m82Var2, (byte) 2));
                        m82Var = m82Var2;
                        bm5Var = m82Var;
                        i2 = i3;
                        break;
                    case 6:
                        i3 = -2;
                        m82Var = new tie(context, uleVar6);
                        bm5Var = m82Var;
                        i2 = i3;
                        break;
                    case 7:
                        i3 = -2;
                        l82 l82Var = new l82(this, context, p82Var.a0 ? 1 : 0);
                        l82Var.e();
                        if (!z2) {
                            l82Var.setTextRight(98);
                            l82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final n82 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    n82 n82Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((p82) n82Var.e).t0(-2);
                                            return;
                                        case 1:
                                            ((p82) n82Var.e).t0(-3);
                                            return;
                                        default:
                                            ((p82) n82Var.e).m0(view, (ds8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        l82Var.setIconsColor(yle.i7);
                        l82Var.d(new q00(this, l82Var, (byte) 1));
                        m82Var = l82Var;
                        bm5Var = m82Var;
                        i2 = i3;
                        break;
                    case 8:
                        i3 = -2;
                        View h82Var = new h82(context, (byte) 0);
                        h82Var.setTag(-33024);
                        m82Var = h82Var;
                        bm5Var = m82Var;
                        i2 = i3;
                        break;
                    case 9:
                        i3 = -2;
                        View ubVar = new ub((byte) 6, context, this);
                        ubVar.setTag(-33024);
                        m82Var = ubVar;
                        bm5Var = m82Var;
                        i2 = i3;
                        break;
                    case 10:
                        i3 = -2;
                        bs8 bs8Var = new bs8(context, uleVar6);
                        bs8Var.getCheckBox().setIcon(2131232544);
                        m82Var = bs8Var;
                        bm5Var = m82Var;
                        i2 = i3;
                        break;
                }
                return zt6.i(bm5Var, bm5Var, -1, i2);
            case 1:
                ec2 ec2Var = (ec2) obj;
                boolean z3 = ec2Var.s;
                Context context2 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                FrameLayout a6Var = new a6(context2, (byte) 7);
                                ?? linearLayout = new LinearLayout(context2);
                                linearLayout.c = t9f.w0;
                                linearLayout.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
                                linearLayout.setOrientation(1);
                                cg0 cg0Var = new cg0(context2);
                                linearLayout.a = cg0Var;
                                yh6 yh6Var = new yh6(cg0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", nm.M(104.0f), nm.M(104.0f));
                                linearLayout.b = yh6Var;
                                cg0Var.setImageDrawable(yh6Var);
                                linearLayout.addView(cg0Var, euh.t(104, 104, 49, 0, 2, 0, 0));
                                a6Var.addView((View) linearLayout, euh.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                                TextView textView2 = new TextView(context2);
                                ane.X(textView2, yle.a9, null);
                                textView2.setTextSize(1, 14.0f);
                                textView2.setGravity(17);
                                if (z3) {
                                    dxb dxbVar = ec2Var.h;
                                    if (dxbVar != null && dxbVar.linked_chat_id != 0) {
                                        bxb O0 = ec2Var.getMessagesController().O0(Long.valueOf(ec2Var.h.linked_chat_id));
                                        if (O0 != null) {
                                            y69.q("DiscussionChannelGroupSetHelp2", null, 2131751311, new Object[]{O0.title}, textView2);
                                        }
                                    } else {
                                        textView2.setText(fj6.M0(2131751309, null));
                                    }
                                } else {
                                    bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(ec2Var.h.linked_chat_id));
                                    if (O02 != null) {
                                        y69.q("DiscussionGroupHelp", null, 2131751307, new Object[]{O02.title}, textView2);
                                    }
                                }
                                a6Var.addView(textView2, euh.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                                a6Var.setTag(-33024);
                                fr6Var = a6Var;
                            } else {
                                if (z3) {
                                    bxbVar = (bxb) ec2Var.w.get(0);
                                } else {
                                    bxbVar = ec2Var.f;
                                }
                                bxb bxbVar2 = bxbVar;
                                lb2 lb2Var = new lb2(this, context2, bxbVar2, bxbVar2, (byte) 1);
                                ec2Var.H = lb2Var;
                                fr6Var = lb2Var;
                            }
                        } else {
                            fr6Var = new br6(context2, null);
                        }
                    } else {
                        fr6Var = new fje(context2);
                    }
                } else {
                    fr6Var = new fr6(6, 2, null, (Context) obj2, false);
                }
                return new ci9(fr6Var);
            case 2:
                ny2 ny2Var = new ny2(viewGroup.getContext(), ((oy2) obj).c0);
                ny2Var.setLayoutParams(new oh9(-2, nm.M(48.0f)));
                return new ci9(ny2Var);
            case 3:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    xwaVar = new fje(context3);
                                } else {
                                    xwaVar = new qy7(context3);
                                }
                            } else {
                                xwa xwaVar2 = new xwa(context3, null);
                                xwaVar2.setCallback(new ao2(this, (byte) 15));
                                xwaVar = xwaVar2;
                            }
                        } else {
                            xwaVar = new bm5(context3);
                        }
                    } else {
                        xwaVar = new tma(context3, (y69) null);
                    }
                } else {
                    tie tieVar2 = new tie(context3);
                    tieVar2.d(yle.a6, yle.I6, yle.J6, yle.K6, yle.L6);
                    tieVar2.setTypeface(nm.o());
                    tieVar2.setHeight(56);
                    xwaVar = tieVar2;
                }
                return zt6.i(xwaVar, xwaVar, -1, -2);
            case 4:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        tmaVar = new pie(context4);
                                    } else {
                                        tmaVar = new qy7(context4);
                                    }
                                } else {
                                    tmaVar = new fje(context4);
                                }
                            } else {
                                tmaVar = new tie(context4);
                            }
                        } else {
                            tmaVar = new bm5(context4, 22);
                        }
                    } else {
                        tmaVar = new nke(context4);
                    }
                } else {
                    tmaVar = new tma(context4, (y69) null);
                }
                return zt6.i(tmaVar, tmaVar, -1, -2);
            case 5:
                return new ci9(new zk4((cl4) obj, (Context) obj2));
            case 6:
                xy0 xy0Var = new xy0(0, null, (Activity) obj2);
                xy0Var.setBackground(null);
                xy0Var.setLayoutParams(new oh9(-1, -2));
                return new ci9(xy0Var);
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = nu8.F(nu8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new ke(launchActivity, null);
                    } else {
                        ?? frameLayout5 = new FrameLayout(launchActivity);
                        frameLayout5.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout5.h = textPaint;
                        textPaint.setTextSize(nm.M(16.0f));
                        w8a w8aVar = new w8a(launchActivity);
                        frameLayout5.a = w8aVar;
                        w8aVar.setReportChanges(true);
                        w8aVar.setDelegate(new zd3((Object) frameLayout5, (byte) 8));
                        w8aVar.setImportantForAccessibility(2);
                        frameLayout5.addView(w8aVar, euh.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout5;
                    }
                } else {
                    frameLayout = new bm5(launchActivity);
                }
                frameLayout.setLayoutParams(new oh9(-1, -2));
                return new ci9(frameLayout);
            case 8:
                Context context5 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        ?? frameLayout6 = new FrameLayout(context5);
                        TextView textView3 = new TextView(context5);
                        frameLayout6.a = textView3;
                        ane.X(textView3, yle.A6, null);
                        textView3.setTextSize(1, 16.0f);
                        if (fj6.a0) {
                            i4 = 5;
                        } else {
                            i4 = 3;
                        }
                        textView3.setGravity(i4 | 16);
                        if (fj6.a0) {
                            i5 = 5;
                        } else {
                            i5 = 3;
                        }
                        frameLayout6.addView(textView3, euh.d(-1, -2.0f, i5 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                        ane.h(yle.X5, null, frameLayout6);
                        frameLayout2 = frameLayout6;
                    } else {
                        frameLayout2 = new fje(context5);
                    }
                } else {
                    FrameLayout nkeVar3 = new nke(context5);
                    ane.h(yle.X5, null, nkeVar3);
                    frameLayout2 = nkeVar3;
                }
                return new ci9(frameLayout2);
            case 9:
                int i9 = ((z26) obj).u1;
                if (i9 == 0) {
                    sj5Var = new qoa(2, null, (Context) obj2);
                    sj5Var.setLayoutParams(new oh9(nm.M(80.0f), nm.M(100.0f)));
                } else {
                    Context context6 = (Context) obj2;
                    if (i9 == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sj5Var = new sj5(2, 0, null, context6, false, z);
                }
                return new ci9(sj5Var);
            case 10:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                ajeVar = new fje(context7);
                            } else {
                                View nkeVar4 = new nke(context7);
                                ane.h(yle.X5, null, nkeVar4);
                                ajeVar = nkeVar4;
                            }
                        } else {
                            ajeVar = new tma(context7, (y69) null);
                        }
                    } else {
                        aje ajeVar2 = new aje(context7);
                        ajeVar2.setMultilineDetail(true);
                        ane.h(yle.X5, null, ajeVar2);
                        ajeVar = ajeVar2;
                    }
                } else {
                    View bm5Var3 = new bm5(context7);
                    ane.h(yle.X5, null, bm5Var3);
                    ajeVar = bm5Var3;
                }
                return zt6.i(ajeVar, ajeVar, -1, -2);
            case 11:
                sr6 sr6Var = (sr6) obj;
                Context context8 = (Context) obj2;
                switch (i) {
                    case 1:
                        jc6Var = new bm5(context8, 23);
                        break;
                    case 2:
                        jc6 jc6Var2 = new jc6((Context) obj2, sr6Var, null, true, sr6Var.h);
                        jc6Var2.setPermanent(true);
                        jc6Var2.setDelegate(new kf4(this, jc6Var2, false, (byte) 12));
                        jc6Var = jc6Var2;
                        break;
                    case 3:
                        jc6Var = new b43(64, sr6.h0(sr6Var), context8);
                        break;
                    case 4:
                        jc6Var = new tma(context8, (y69) null);
                        break;
                    case 5:
                        jc6Var = new rr6(sr6Var, context8);
                        break;
                    case 6:
                        lp4 lp4Var = new lp4(context8, null);
                        lp4Var.setIsSingleCell(true);
                        lp4Var.setViewType(9);
                        lp4Var.x = false;
                        jc6Var = lp4Var;
                        break;
                    case 7:
                        jc6Var = new tma(context8, (y69) null);
                        break;
                    case 8:
                        nke nkeVar5 = new nke(context8);
                        nkeVar5.b(fj6.M0(2131751498, null), false);
                        ane.X(nkeVar5.getTextView(), yle.j7, null);
                        jc6Var = nkeVar5;
                        break;
                    case 9:
                        jc6Var = new fje(context8);
                        break;
                    case 10:
                        jc6Var = new fr6(8, 6, null, (Context) obj2, false);
                        break;
                    case 11:
                        jc6Var = new fje(context8, sr6.i0(sr6Var));
                        break;
                    default:
                        FrameLayout a6Var2 = new a6(context8, (byte) 24);
                        a6Var2.addView(new nr6(context8), euh.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView4 = new TextView(context8);
                        ane.X(textView4, yle.a9, null);
                        textView4.setTextSize(1, 14.0f);
                        textView4.setGravity(17);
                        if (sr6Var.h) {
                            i6 = 2131746403;
                        } else {
                            i6 = 2131746404;
                        }
                        textView4.setText(fj6.M0(i6, null));
                        a6Var2.addView(textView4, euh.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        a6Var2.setTag(-33024);
                        jc6Var = a6Var2;
                        break;
                }
                return zt6.i(jc6Var, jc6Var, -1, -2);
            case 12:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context9 = (Context) obj2;
                if (i == 0) {
                    uleVar = ((e) notificationsSettingsActivity).resourceProvider;
                    bm5Var2 = new bm5(context9, uleVar);
                } else if (i == 1) {
                    uleVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    bm5Var2 = new tie(context9, uleVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        uleVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        bm5Var2 = new qy7(21, 64, uleVar3, (Context) obj2, true);
                    } else if (i != 4) {
                        if (i != 5) {
                            uleVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            bm5Var2 = new fje(context9, uleVar5);
                        } else {
                            uleVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            bm5Var2 = new nke(0, uleVar4, context9);
                        }
                    } else {
                        bm5Var2 = new tma(context9, (y69) null);
                    }
                } else {
                    bm5Var2 = new aje(context9);
                }
                return new ci9(bm5Var2);
            case 13:
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                tieVar = new fje(context10);
                            } else {
                                tieVar = new e98(context10);
                                tieVar.setTag(-33024);
                            }
                        } else {
                            tieVar = new bm5(context10);
                        }
                    } else {
                        tieVar = new nke(context10);
                    }
                } else {
                    tieVar = new tie(context10);
                }
                return new ci9(tieVar);
            case 14:
                Context context11 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context11);
                frameLayout7.e = new Paint();
                frameLayout7.b = new rv6[4];
                frameLayout7.a = new lj8[4];
                while (i7 < 4) {
                    frameLayout7.a[i7] = new lj8((nj8) frameLayout7, context11);
                    frameLayout7.addView(frameLayout7.a[i7]);
                    frameLayout7.a[i7].setVisibility(4);
                    frameLayout7.a[i7].setTag(Integer.valueOf(i7));
                    frameLayout7.a[i7].setOnClickListener(new cr6(frameLayout7, (byte) 21));
                    i7++;
                }
                frameLayout7.setDelegate(new c18(this, (byte) 11));
                return new ci9(frameLayout7);
            case 15:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    ule uleVar7 = ((cj8) obj).M0;
                    ?? frameLayout8 = new FrameLayout(context12);
                    frameLayout8.e = new hw6(frameLayout8, (byte) 12);
                    TextView textView5 = new TextView(context12);
                    frameLayout8.a = textView5;
                    textView5.setGravity(5);
                    textView5.setTextColor(-1);
                    textView5.setTextSize(1, 12.0f);
                    textView5.setMaxLines(1);
                    textView5.setSingleLine(true);
                    textView5.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout8.addView(textView5, euh.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView6 = new TextView(context12);
                    frameLayout8.b = textView6;
                    ane.X(textView6, yle.ig, uleVar7);
                    textView6.setTextSize(1, 12.0f);
                    textView6.setGravity(5);
                    textView6.setSingleLine(true);
                    frameLayout8.addView(textView6, euh.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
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
                    frameLayout8.addView(view, euh.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout8.setSeekBarDelegate(new c18(this, (byte) 12));
                    mi8Var = frameLayout8;
                } else {
                    mi8 mi8Var2 = new mi8(context12);
                    mi8Var2.setOnClickListener(new cr6(this, (byte) 19));
                    mi8Var = mi8Var2;
                }
                return new ci9(mi8Var);
            case 16:
                kj8 kj8Var = (kj8) obj;
                boolean z4 = kj8Var.v0;
                Context context13 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                xs3 xs3Var = new xs3(context13, null);
                                xs3Var.setForceDarkTheme(z4);
                                pieVar = xs3Var;
                            } else {
                                pie pieVar3 = new pie(23, context13, true);
                                pieVar3.setLayoutParams(new oh9(-1, -2));
                                pieVar = pieVar3;
                                if (z4) {
                                    ane.W(pieVar3.a, kj8Var.z0, null);
                                    ane.s(pieVar3.e, yle.ah, null, PorterDuff.Mode.MULTIPLY);
                                    pieVar = pieVar3;
                                }
                            }
                        } else {
                            pieVar = new cpa(1, null, context13);
                        }
                    } else {
                        ViewGroup frameLayout9 = new FrameLayout(context13);
                        frameLayout9.setLayoutParams(new oh9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context13, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout9.addView(radialProgressView, euh.c(-1.0f, -1));
                        pieVar = frameLayout9;
                    }
                } else {
                    ei8 ei8Var = new ei8(context13, null);
                    ei8Var.setDelegate(new hj8(this, (byte) 0));
                    FrameLayout checkFrame = ei8Var.getCheckFrame();
                    if (kj8Var.X != 0) {
                        i7 = 8;
                    }
                    checkFrame.setVisibility(i7);
                    pieVar = ei8Var;
                }
                return new ci9(pieVar);
            case 17:
                Context context14 = (Context) obj2;
                ?? frameLayout10 = new FrameLayout(context14);
                frameLayout10.setWillNotDraw(false);
                cg0 cg0Var2 = new cg0(context14);
                frameLayout10.a = cg0Var2;
                cg0Var2.setRoundRadius(nm.M(4.0f));
                frameLayout10.addView(cg0Var2, euh.c(-1.0f, -1));
                FrameLayout frameLayout11 = new FrameLayout(context14);
                frameLayout10.b = frameLayout11;
                frameLayout10.addView(frameLayout11, euh.e(42, 42, 53));
                oj8 oj8Var = new oj8(context14);
                frameLayout10.e = oj8Var;
                oj8Var.setWillNotDraw(false);
                oj8Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
                frameLayout10.addView(oj8Var, euh.e(-1, 16, 83));
                oj8Var.addView(sh4.l(context14, 2131231472), euh.e(-2, -2, 19));
                TextView textView7 = new TextView(context14);
                frameLayout10.d = textView7;
                textView7.setTextColor(-1);
                textView7.setTextSize(1, 12.0f);
                textView7.setImportantForAccessibility(2);
                oj8Var.addView(textView7, euh.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                ki2 ki2Var2 = new ki2(24, null, context14);
                frameLayout10.c = ki2Var2;
                ki2Var2.setDrawBackgroundAsArc(11);
                ki2Var2.b(yle.Q9, yle.R9, yle.P9);
                frameLayout10.addView(ki2Var2, euh.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                ki2Var2.setVisibility(0);
                frameLayout10.setFocusable(true);
                frameLayout11.setOnClickListener(new cr6(this, (byte) 23));
                return new ci9(frameLayout10);
            case 18:
                xv8 xv8Var = new xv8(this, (Context) obj2);
                xv8Var.setCirclePaintProvider(new ve8(this, xv8Var, (byte) 14));
                return new ci9(xv8Var);
            case 19:
                Context context15 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                if (i != 5) {
                                    nkeVar = new tie(context15);
                                } else {
                                    nkeVar = new pie(context15);
                                }
                            } else {
                                nkeVar = new tma(context15, (y69) null);
                            }
                        } else {
                            nkeVar = new bm5(context15);
                        }
                    } else {
                        nkeVar = new fje(context15);
                    }
                } else {
                    nkeVar = new nke(context15);
                }
                return new ci9(nkeVar);
            case 20:
                Context context16 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                bm5 bm5Var4 = new bm5((Context) obj2, yle.F6, 21, 11, false, null);
                                bm5Var4.setHeight(43);
                                pieVar2 = bm5Var4;
                            } else {
                                pie pieVar4 = new pie(viewGroup.getContext());
                                pieVar4.k(fj6.M0(2131747447, null), false);
                                pieVar4.g(-1, yle.j7);
                                pieVar2 = pieVar4;
                            }
                        } else {
                            frameLayout3 = new br6(context16, null);
                        }
                    } else {
                        frameLayout3 = new fje(context16);
                    }
                    pieVar2 = frameLayout3;
                } else {
                    fr6 fr6Var2 = new fr6(7, 6, null, (Context) obj2, true);
                    fr6Var2.setDelegate(new c18(this, (byte) 24));
                    pieVar2 = fr6Var2;
                }
                return new ci9(pieVar2);
            case 21:
                Context context17 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        tmaVar2 = new p79((ProxyListActivity) obj, context17);
                                        ane.h(yle.X5, null, tmaVar2);
                                    } else {
                                        tmaVar2 = new xwa(context17, null);
                                        ane.h(yle.X5, null, tmaVar2);
                                    }
                                } else {
                                    tmaVar2 = new fje(context17);
                                }
                            } else {
                                tmaVar2 = new tie(context17);
                                ane.h(yle.X5, null, tmaVar2);
                            }
                        } else {
                            tmaVar2 = new bm5(context17);
                            ane.h(yle.X5, null, tmaVar2);
                        }
                    } else {
                        tmaVar2 = new nke(context17);
                        ane.h(yle.X5, null, tmaVar2);
                    }
                } else {
                    tmaVar2 = new tma(context17, (y69) null);
                }
                return zt6.i(tmaVar2, tmaVar2, -1, -2);
            case 22:
                re9 re9Var = (re9) obj;
                Context context18 = (Context) obj2;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                qe9Var = new zc0(context18, true, true);
                            } else {
                                View h82Var2 = new h82(context18, (byte) 23);
                                h82Var2.setTag(-33024);
                                qe9Var = h82Var2;
                            }
                        } else {
                            qe9 qe9Var2 = new qe9(re9Var, context18);
                            qe9Var2.a(false);
                            qe9Var = qe9Var2;
                        }
                    } else {
                        fje fjeVar = new fje(context18);
                        fjeVar.setText(fj6.M0(2131751275, null));
                        qe9Var = fjeVar;
                    }
                } else {
                    toe toeVar = new toe(context18, re9.h0(re9Var), 2);
                    toeVar.setImportantForAccessibility(4);
                    toeVar.y = re9Var;
                    qe9Var = toeVar;
                }
                return new ci9(qe9Var);
            case 23:
                return a0(viewGroup, i);
            case 24:
                Context context19 = (Context) obj2;
                kta ktaVar = (kta) obj;
                if (i != 0) {
                    FrameLayout sn8Var = new sn8(context19, (byte) 13);
                    sn8Var.setWillNotDraw(false);
                    TextView textView8 = new TextView(context19);
                    ktaVar.n1 = textView8;
                    ane.X(textView8, yle.D5, ktaVar.K0);
                    ktaVar.n1.setTextSize(1, 14.0f);
                    ktaVar.n1.setGravity(17);
                    ktaVar.n1.setPadding(0, 0, 0, nm.M(8.0f));
                    sn8Var.addView(ktaVar.n1, euh.c(40.0f, -1));
                    frameLayout4 = sn8Var;
                } else {
                    frameLayout4 = new hta(54, ktaVar.K0, context19, false);
                }
                return new ci9(frameLayout4);
            case 25:
                pt ptVar = new pt((Activity) obj2, false);
                ptVar.setLayoutParams(new oh9(-1, nm.M(82.0f)));
                return new ci9(ptVar);
            case 26:
                return new ci9(new lpb((mpb) obj, ((mpb) obj2).getContext()));
            case 27:
                Context context20 = (Context) obj2;
                if (i == 0) {
                    th6Var = new yi3(context20, false);
                } else {
                    th6Var = new th6(context20);
                }
                th6Var.setLayoutParams(new oh9(-1, -2));
                return new ci9(th6Var);
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                Context context21 = (Context) obj2;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                nkeVar2 = new fje(context21);
                            } else {
                                nkeVar2 = new tma(context21, (y69) null);
                            }
                        } else {
                            nkeVar2 = twoStepVerificationActivity.n;
                            nm.F2(nkeVar2);
                        }
                    } else {
                        nkeVar2 = twoStepVerificationActivity.d;
                        nm.F2(nkeVar2);
                    }
                } else {
                    nkeVar2 = new nke(context21);
                }
                ci9 ci9Var = new ci9(nkeVar2);
                if (i == 2 || i == 3) {
                    ci9Var.q(false);
                }
                return ci9Var;
        }
    }

    @Override
    public final void y(ci9 ci9Var) {
        int i;
        int i2;
        long j;
        byte b = this.c;
        boolean z = true;
        Object obj = this.e;
        switch (b) {
            case 0:
                p82 p82Var = (p82) obj;
                mr8 mr8Var = p82Var.C1;
                boolean z2 = p82Var.M;
                int i3 = ci9Var.f;
                View view = ci9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    ds8 ds8Var = (ds8) view;
                    ds8Var.setTag(1);
                    CharSequence charSequence2 = p82Var.f0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z2) {
                        i2 = 2131743466;
                    } else {
                        i2 = 2131745979;
                    }
                    ds8Var.o(charSequence, fj6.M0(i2, null), true);
                    ds8Var.setTag(null);
                    p82Var.x0(ci9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    ds8 ds8Var2 = (ds8) view;
                    ds8Var2.setTag(1);
                    CharSequence charSequence3 = p82Var.g0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    ds8Var2.o(charSequence, fj6.M0(2131745980, null), false);
                    ds8Var2.setTag(null);
                    ds8Var2.e.a(mr8Var.b(-2), false);
                    p82Var.x0(ci9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = ci9Var.b();
                    ds8 ds8Var3 = (ds8) view;
                    ds8Var3.setTag(1);
                    ds8Var3.a.a(p82Var.q0, false);
                    int i4 = b2 - p82Var.I0;
                    CharSequence charSequence4 = p82Var.c0[i4];
                    if (z2) {
                        i = 2131743468;
                    } else {
                        i = 2131747306;
                    }
                    ds8Var3.o(charSequence4, fj6.M0(i, null), true);
                    ds8Var3.setTag(null);
                    if (p82Var.z0 == b2) {
                        EditTextBoldCursor textView = ds8Var3.getTextView();
                        textView.requestFocus();
                        p82Var.d.v(textView);
                        p82Var.z0 = -1;
                    }
                    if (!z2) {
                        ds8Var3.e.a(mr8Var.b(i4), false);
                    }
                    p82Var.x0(b2, view);
                    return;
                } else if (i3 == 7) {
                    ds8 ds8Var4 = (ds8) view;
                    ds8Var4.setTag(1);
                    CharSequence charSequence5 = p82Var.h0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    ds8Var4.o(charSequence, fj6.M0(2131754467, null), false);
                    ds8Var4.setTag(null);
                    if (!z2) {
                        ds8Var4.e.a(mr8Var.b(-3), false);
                    }
                    p82Var.x0(ci9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 4:
                if (ci9Var.f == 3) {
                    tie tieVar = (tie) ci9Var.a;
                    int b3 = ci9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.I) {
                        tieVar.setChecked(apa.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        tieVar.setChecked(apa.v0);
                        return;
                    } else if (b3 == dataSettingsActivity.J) {
                        tieVar.setChecked(apa.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        tieVar.setChecked(apa.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.N) {
                        boolean z3 = apa.a;
                        tieVar.setChecked(tuh.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.O) {
                        boolean z4 = apa.a;
                        tieVar.setChecked(tuh.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                ci9Var.b();
                long G1 = dc7.G1(((z26) obj).v1);
                View view2 = ci9Var.a;
                if (view2 instanceof sj5) {
                    sj5 sj5Var = (sj5) view2;
                    Object object = sj5Var.getObject();
                    if (object != null) {
                        if (object instanceof bxb) {
                            j = -((bxb) object).id;
                        } else {
                            j = ((k2d) object).id;
                        }
                    } else {
                        j = 0;
                    }
                    if (G1 != j) {
                        z = false;
                    }
                    sj5Var.c(z, false);
                    return;
                }
                qoa qoaVar = (qoa) view2;
                if (G1 != qoaVar.getCurrentDialog()) {
                    z = false;
                }
                qoaVar.b(z, false);
                return;
            case 21:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (ci9Var.f == 3) {
                    tie tieVar2 = (tie) ci9Var.a;
                    int b4 = ci9Var.b();
                    if (b4 == ProxyListActivity.i0(proxyListActivity)) {
                        tieVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        tieVar2.setChecked(apa.W0);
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
    public final void z(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                p82 p82Var = (p82) this.e;
                int i = ci9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((ds8) ci9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (p82Var.a0) {
                            g82 g82Var = p82Var.R;
                            if (g82Var != null) {
                                g82Var.f();
                            }
                            p82Var.o0(true);
                        }
                        p82Var.v1 = null;
                        textView.clearFocus();
                        p82Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public n82(Object obj, Object obj2, boolean z, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public n82(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public n82(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 21;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }

    public n82(SessionsActivity sessionsActivity, Context context) {
        this.c = (byte) 23;
        this.e = sessionsActivity;
        this.d = context;
        C(true);
    }
}
