package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class u62 extends cb9 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public boolean s;
    public final ChatAttachAlertPhotoLayout x;
    public final ArrayList h = new ArrayList(8);
    public final ol0 w = new ol0(this, (byte) 5);

    public u62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.x = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override
    public final boolean E(ub9 ub9Var) {
        hv4 hv4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.K1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if ((!isEmpty || ((hv4Var = chatAttachAlertPhotoLayout.f1) != null && hv4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        rr6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
                if (!arrayList.isEmpty()) {
                    M = (rr6) arrayList.get(0);
                } else {
                    hv4 hv4Var = chatAttachAlertPhotoLayout.f1;
                    if (hv4Var != null) {
                        kv4[] kv4VarArr = hv4Var.e;
                        if (kv4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.O1.B(kv4VarArr[0]);
                        }
                    }
                }
            } else {
                hv4 hv4Var2 = chatAttachAlertPhotoLayout.f1;
                if (hv4Var2 != null) {
                    kv4[] kv4VarArr2 = hv4Var2.e;
                    if (kv4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.O1.B(kv4VarArr2[kv4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (M != null) {
            long j = M.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return ue6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        int measuredHeight;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.Y0) * measuredHeight)) - (ub9Var.getMeasuredHeight() - N0)) * f;
        float measuredHeight2 = ub9Var.getChildAt(0).getMeasuredHeight();
        iArr[0] = ((int) (ceil / measuredHeight2)) * chatAttachAlertPhotoLayout.Y0;
        int paddingTop = ub9Var.getPaddingTop() + ((int) (ceil % measuredHeight2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(ub9 ub9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        byte b = chatAttachAlertPhotoLayout.Y0;
        int ceil = (int) Math.ceil(this.n / b);
        if (ub9Var.getChildCount() != 0) {
            int measuredHeight = ub9Var.getChildAt(0).getMeasuredHeight();
            View childAt = ub9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                return Utilities.i((((S / b) * measuredHeight) - childAt.getTop()) / ((ceil * measuredHeight) - (ub9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(ub9 ub9Var) {
        rr6 rr6Var;
        this.s = false;
        int childCount = ub9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ub9Var.getChildAt(i);
            if (childAt instanceof nc8) {
                nc8 nc8Var = (nc8) childAt;
                if (nc8Var.s && (rr6Var = nc8Var.I) != null) {
                    rr6Var.j(nc8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.s = true;
    }

    public final eb9 L() {
        nc8 nc8Var = new nc8(this.c, this.x.c);
        nc8Var.setFastScrollDelegate(new fe1(this, (byte) 18));
        nc8Var.setDelegate(new t01(this, nc8Var, (byte) 26));
        return new zc9(nc8Var);
    }

    public final rr6 M(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (z && i > chatAttachAlertPhotoLayout.Y0) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.J1;
        return chatAttachAlertPhotoLayout.t0(i);
    }

    public final int N(int i) {
        boolean z = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (z && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && !chatAttachAlertPhotoLayout.a1) {
            i++;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            return i + 1;
        }
        return i;
    }

    public final java.lang.Object[] O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u62.O():java.lang.Object[]");
    }

    @Override
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        u62 u62Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == u62Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i++;
        }
        if (z && this == u62Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.K1.size();
            hv4 hv4Var = chatAttachAlertPhotoLayout.f1;
            if (hv4Var != null) {
                i += hv4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.Y0 && !chatAttachAlertPhotoLayout.a1) {
            this.f = true;
            i++;
        }
        if (this == u62Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    @Override
    public final int d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u62.d(int):int");
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (this == chatAttachAlertPhotoLayout.S) {
            j44 j44Var = chatAttachAlertPhotoLayout.T;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.f1 == null) || !chatAttachAlertPhotoLayout.H0) {
                i = 0;
            } else {
                i = 4;
            }
            j44Var.setVisibility(i);
        }
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        u62 u62Var = chatAttachAlertPhotoLayout.S;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((jv4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.v1);
                        return;
                    }
                    return;
                }
                ic8 ic8Var = (ic8) view;
                ic8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                if (!z6 || !chatAttachAlertPhotoLayout.a1 || i != 0) {
                    i3 = 1;
                }
                ic8Var.setType(i3);
                return;
            }
            ((hc8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
            return;
        }
        if (this.f && i > chatAttachAlertPhotoLayout.Y0) {
            i--;
        }
        if (z6 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            i--;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i--;
        }
        nc8 nc8Var = (nc8) view;
        if (this == u62Var) {
            nc8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
        } else {
            if (chatAttachAlertPhotoLayout.L.o) {
                z = true;
            } else {
                z = false;
            }
            nc8Var.setIsVertical(z);
        }
        if (j22Var.Z1 == 0 && !j22Var.c2 && !j22Var.I0) {
            nc8Var.getCheckBox().setVisibility(0);
        } else {
            nc8Var.getCheckBox().setVisibility(8);
        }
        rr6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 == null) {
            return;
        }
        int i4 = t0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z6 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i == b() - 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (j22Var != null && j22Var.o1) {
            z5 = true;
        } else {
            z5 = false;
        }
        nc8Var.e(t0, z2, z3, z4, z5);
        if ((j22Var.k1 instanceof ov1) && j22Var.X2) {
            nc8Var.c(ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            nc8Var.c(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && t0.b) {
            nc8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.J0 && !t0.b) {
            nc8Var.setAlpha(0.3f);
        } else {
            nc8Var.setAlpha(1.0f);
        }
        nc8Var.setUnderColor(j22Var.f4);
        nc8Var.getImageView().setTag(Integer.valueOf(i));
        nc8Var.setTag(Integer.valueOf(i));
        int N = N(i);
        if (this == u62Var && (N == 0 || N == chatAttachAlertPhotoLayout.Y0 - 1)) {
            nc8Var.setOutlineProvider(this.w);
            nc8Var.setClipToOutline(true);
            nc8Var.invalidateOutline();
            return;
        }
        nc8Var.setClipToOutline(false);
        nc8Var.setOutlineProvider(null);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        atb atbVar = chatAttachAlertPhotoLayout.c;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 7) {
                                if (i != 8) {
                                    ?? frameLayout = new FrameLayout(context);
                                    ImageView imageView = new ImageView(context);
                                    frameLayout.a = imageView;
                                    ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
                                    imageView.setScaleType(scaleType);
                                    int i2 = etb.aa;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    cub.s(imageView, i2, atbVar, mode);
                                    frameLayout.addView(imageView, vxe.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    cub.s(imageView2, etb.ba, atbVar, mode);
                                    frameLayout.addView(imageView2, vxe.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    cub.X(textView, etb.ca, atbVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, vxe.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = gl.M(80.0f);
                                    return new zc9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                frameLayout2.setLayoutParams(new lc9(-1, gl.M(56.0f)));
                                o51 o51Var = new o51(atbVar, context, true);
                                o51Var.setUseWrapContent(true);
                                o51Var.f();
                                o51Var.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new zn2(2131230930, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ue6.M0(2131750434, null));
                                o51Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(o51Var, vxe.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new zc9(frameLayout2);
                            }
                            jv4 jv4Var = new jv4(context, j22Var.N2);
                            jv4Var.setLayoutParams(new lc9(-1, gl.M(400.0f)));
                            jv4Var.setGravity(17);
                            jv4Var.isClickable();
                            jv4Var.b.setOnClickListener(new ri3(new s52(chatAttachAlertPhotoLayout, (byte) 6), (byte) 21));
                            jv4Var.a.setOnClickListener(new ri3(new s52(chatAttachAlertPhotoLayout, (byte) 7), (byte) 22));
                            jv4Var.c.setOnClickListener(new pf3(jv4Var, new wf2(this, (byte) 18), (byte) 17));
                            return new zc9(jv4Var);
                        }
                        return new zc9(new View(context));
                    }
                    j22Var.getClass();
                    return new zc9(new t62(this, context));
                }
                return new zc9(new sb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = gl.M(0.0f);
            return new zc9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            eb9 eb9Var = (eb9) arrayList.get(0);
            arrayList.remove(0);
            return eb9Var;
        }
        return L();
    }

    @Override
    public final void y(zc9 zc9Var) {
        if (zc9Var.a instanceof hc8) {
            this.x.f0.j();
        }
    }
}
