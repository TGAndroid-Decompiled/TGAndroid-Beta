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
public final class n72 extends mf9 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public final ChatAttachAlertPhotoLayout y;
    public final ArrayList h = new ArrayList(8);
    public final lm0 x = new lm0(this, (byte) 5);

    public n72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override
    public final boolean E(eg9 eg9Var) {
        ix4 ix4Var;
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (!chatAttachAlertPhotoLayout.D0()) {
            if ((!ChatAttachAlertPhotoLayout.X1.isEmpty() || ((ix4Var = chatAttachAlertPhotoLayout.r1) != null && ix4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        uu6 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.X1;
                if (!arrayList.isEmpty()) {
                    N = (uu6) arrayList.get(0);
                } else {
                    ix4 ix4Var = chatAttachAlertPhotoLayout.r1;
                    if (ix4Var != null) {
                        lx4[] lx4VarArr = ix4Var.e;
                        if (lx4VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.b2.B(lx4VarArr[0]);
                        }
                    }
                }
            } else {
                ix4 ix4Var2 = chatAttachAlertPhotoLayout.r1;
                if (ix4Var2 != null) {
                    lx4[] lx4VarArr2 = ix4Var2.e;
                    if (lx4VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.b2.B(lx4VarArr2[lx4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (N != null) {
            long j = N.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return ii6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.X0) * i)) - (eg9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.W0 + chatAttachAlertPhotoLayout.Y0.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.X0;
        int paddingTop = eg9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(eg9 eg9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.X0;
        int ceil = (int) Math.ceil(this.n / i);
        if (eg9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.W0 + chatAttachAlertPhotoLayout.Y0.b;
            View childAt = eg9Var.getChildAt(0);
            int T = RecyclerView.T(childAt);
            if (T >= 0) {
                return Utilities.i((((T / i) * i2) - childAt.getTop()) / ((ceil * i2) - (eg9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(eg9 eg9Var) {
        uu6 uu6Var;
        this.w = false;
        int childCount = eg9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = eg9Var.getChildAt(i);
            if (childAt instanceof ug8) {
                ug8 ug8Var = (ug8) childAt;
                if (ug8Var.s && (uu6Var = ug8Var.K) != null) {
                    uu6Var.j(ug8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.w = true;
    }

    public final void L(ug8 ug8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.S && !chatAttachAlertPhotoLayout.D0() && (O == 0 || O == chatAttachAlertPhotoLayout.X0 - 1)) {
            ug8Var.setOutlineProvider(this.x);
            ug8Var.setClipToOutline(true);
            ug8Var.invalidateOutline();
            return;
        }
        ug8Var.setClipToOutline(false);
        ug8Var.setOutlineProvider(null);
    }

    public final of9 M() {
        ug8 ug8Var = new ug8(this.c, this.y.c);
        ug8Var.setFastScrollDelegate(new ff1(this, (byte) 17));
        ug8Var.setDelegate(new q11(this, ug8Var, (byte) 26));
        return new fh9(ug8Var);
    }

    public final uu6 N(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.X0) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.r1 == chatAttachAlertPhotoLayout.s1) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.W1;
        return chatAttachAlertPhotoLayout.y0(i);
    }

    public final int O(int i) {
        boolean z = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && chatAttachAlertPhotoLayout.r1 == chatAttachAlertPhotoLayout.s1 && !chatAttachAlertPhotoLayout.m1) {
            i++;
        }
        if (chatAttachAlertPhotoLayout.H1) {
            return i + 1;
        }
        return i;
    }

    public final java.lang.Object[] P() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n72.P():java.lang.Object[]");
    }

    public final int Q(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.X0) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.r1 == chatAttachAlertPhotoLayout.s1) {
            i--;
        }
        if (chatAttachAlertPhotoLayout.H1) {
            return i - 1;
        }
        return i;
    }

    @Override
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.n1;
        if (z && this == n72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.r1 == chatAttachAlertPhotoLayout.s1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.H1) {
            i++;
        }
        if (z && this == n72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.X1.size();
            ix4 ix4Var = chatAttachAlertPhotoLayout.r1;
            if (ix4Var != null) {
                i += ix4Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.X0 && !chatAttachAlertPhotoLayout.m1) {
            this.f = true;
            i++;
        }
        if (this == n72Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    @Override
    public final int d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n72.d(int):int");
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.S) {
            c64 c64Var = chatAttachAlertPhotoLayout.T;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.n1 && chatAttachAlertPhotoLayout.r1 == null) || !chatAttachAlertPhotoLayout.H0) {
                i = 0;
            } else {
                i = 4;
            }
            c64Var.setVisibility(i);
        }
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((kx4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.H1);
                        return;
                    }
                    return;
                }
                pg8 pg8Var = (pg8) view;
                pg8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                if (!z6 || !chatAttachAlertPhotoLayout.m1 || i != 0) {
                    i3 = 1;
                }
                pg8Var.setType(i3);
                return;
            }
            ((og8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
            return;
        }
        int Q = Q(i);
        ug8 ug8Var = (ug8) view;
        if (this == chatAttachAlertPhotoLayout.S) {
            ug8Var.e();
        } else {
            if (chatAttachAlertPhotoLayout.L.o) {
                z = true;
            } else {
                z = false;
            }
            ug8Var.setIsVertical(z);
        }
        if (b32Var.Z1 == 0 && !b32Var.c2 && !b32Var.I0) {
            ug8Var.getCheckBox().setVisibility(0);
        } else {
            ug8Var.getCheckBox().setVisibility(8);
        }
        uu6 y0 = chatAttachAlertPhotoLayout.y0(Q);
        if (y0 == null) {
            return;
        }
        int i4 = y0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
        if (hashMap.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z6 && chatAttachAlertPhotoLayout.r1 == chatAttachAlertPhotoLayout.s1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (Q == b() - 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (b32Var != null && b32Var.o1) {
            z5 = true;
        } else {
            z5 = false;
        }
        ug8Var.g(y0, z2, z3, z4, z5);
        if ((b32Var.k1 instanceof gw1) && b32Var.X2) {
            ug8Var.d(ChatAttachAlertPhotoLayout.Z1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            ug8Var.d(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && y0.b) {
            ug8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.J0 && !y0.b) {
            ug8Var.setAlpha(0.3f);
        } else {
            ug8Var.setAlpha(1.0f);
        }
        ug8Var.setUnderColor(b32Var.f4);
        ug8Var.getImageView().setTag(Integer.valueOf(Q));
        ug8Var.setTag(Integer.valueOf(Q));
        L(ug8Var, Q);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        ayb aybVar = chatAttachAlertPhotoLayout.c;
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
                                    int i2 = eyb.U9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    gzb.s(imageView, i2, aybVar, mode);
                                    frameLayout.addView(imageView, j3f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    gzb.s(imageView2, eyb.V9, aybVar, mode);
                                    frameLayout.addView(imageView2, j3f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    gzb.X(textView, eyb.W9, aybVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, j3f.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = bm.M(80.0f);
                                    return new fh9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                boolean z = ChatAttachAlertPhotoLayout.W1;
                                frameLayout2.setLayoutParams(new rg9(-1, bm.M(56.0f)));
                                o61 o61Var = new o61(aybVar, context, true);
                                o61Var.setUseWrapContent(true);
                                o61Var.f();
                                o61Var.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new ip2(2131230930, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ii6.M0(2131750432, null));
                                o61Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(o61Var, j3f.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new fh9(frameLayout2);
                            }
                            kx4 kx4Var = new kx4(context, b32Var.N2);
                            kx4Var.setLayoutParams(new rg9(-1, bm.M(400.0f)));
                            kx4Var.setGravity(17);
                            kx4Var.isClickable();
                            kx4Var.b.setOnClickListener(new vh3(new l62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 22));
                            kx4Var.a.setOnClickListener(new vh3(new l62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 23));
                            kx4Var.c.setOnClickListener(new eh3(kx4Var, new ah2(this, (byte) 19), (byte) 18));
                            return new fh9(kx4Var);
                        }
                        return new fh9(new View(context));
                    }
                    b32Var.getClass();
                    return new fh9(new zc0(context));
                }
                return new fh9(new wb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = bm.M(0.0f);
            return new fh9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            of9 of9Var = (of9) arrayList.get(0);
            arrayList.remove(0);
            return of9Var;
        }
        return M();
    }

    @Override
    public final void y(fh9 fh9Var) {
        if (fh9Var.a instanceof og8) {
            this.y.f0.m();
        }
    }
}
