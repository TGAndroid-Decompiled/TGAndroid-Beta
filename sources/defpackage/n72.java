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
public final class n72 extends lf9 {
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
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override
    public final boolean E(dg9 dg9Var) {
        hx4 hx4Var;
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (!chatAttachAlertPhotoLayout.D0()) {
            if ((!ChatAttachAlertPhotoLayout.X1.isEmpty() || ((hx4Var = chatAttachAlertPhotoLayout.r1) != null && hx4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        tu6 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.X1;
                if (!arrayList.isEmpty()) {
                    N = (tu6) arrayList.get(0);
                } else {
                    hx4 hx4Var = chatAttachAlertPhotoLayout.r1;
                    if (hx4Var != null) {
                        kx4[] kx4VarArr = hx4Var.e;
                        if (kx4VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.b2.B(kx4VarArr[0]);
                        }
                    }
                }
            } else {
                hx4 hx4Var2 = chatAttachAlertPhotoLayout.r1;
                if (hx4Var2 != null) {
                    kx4[] kx4VarArr2 = hx4Var2.e;
                    if (kx4VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.b2.B(kx4VarArr2[kx4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (N != null) {
            long j = N.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return hi6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.X0) * i)) - (dg9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.W0 + chatAttachAlertPhotoLayout.Y0.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.X0;
        int paddingTop = dg9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(dg9 dg9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.X0;
        int ceil = (int) Math.ceil(this.n / i);
        if (dg9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.W0 + chatAttachAlertPhotoLayout.Y0.b;
            View childAt = dg9Var.getChildAt(0);
            int T = RecyclerView.T(childAt);
            if (T >= 0) {
                return Utilities.i((((T / i) * i2) - childAt.getTop()) / ((ceil * i2) - (dg9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(dg9 dg9Var) {
        tu6 tu6Var;
        this.w = false;
        int childCount = dg9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = dg9Var.getChildAt(i);
            if (childAt instanceof tg8) {
                tg8 tg8Var = (tg8) childAt;
                if (tg8Var.s && (tu6Var = tg8Var.K) != null) {
                    tu6Var.j(tg8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.w = true;
    }

    public final void L(tg8 tg8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.S && !chatAttachAlertPhotoLayout.D0() && (O == 0 || O == chatAttachAlertPhotoLayout.X0 - 1)) {
            tg8Var.setOutlineProvider(this.x);
            tg8Var.setClipToOutline(true);
            tg8Var.invalidateOutline();
            return;
        }
        tg8Var.setClipToOutline(false);
        tg8Var.setOutlineProvider(null);
    }

    public final nf9 M() {
        tg8 tg8Var = new tg8(this.c, this.y.c);
        tg8Var.setFastScrollDelegate(new ff1(this, (byte) 17));
        tg8Var.setDelegate(new q11(this, tg8Var, (byte) 26));
        return new eh9(tg8Var);
    }

    public final tu6 N(int i) {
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
            hx4 hx4Var = chatAttachAlertPhotoLayout.r1;
            if (hx4Var != null) {
                i += hx4Var.e.length;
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
            b64 b64Var = chatAttachAlertPhotoLayout.T;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.n1 && chatAttachAlertPhotoLayout.r1 == null) || !chatAttachAlertPhotoLayout.H0) {
                i = 0;
            } else {
                i = 4;
            }
            b64Var.setVisibility(i);
        }
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((jx4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.H1);
                        return;
                    }
                    return;
                }
                og8 og8Var = (og8) view;
                og8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                if (!z6 || !chatAttachAlertPhotoLayout.m1 || i != 0) {
                    i3 = 1;
                }
                og8Var.setType(i3);
                return;
            }
            ((ng8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
            return;
        }
        int Q = Q(i);
        tg8 tg8Var = (tg8) view;
        if (this == chatAttachAlertPhotoLayout.S) {
            tg8Var.e();
        } else {
            if (chatAttachAlertPhotoLayout.L.o) {
                z = true;
            } else {
                z = false;
            }
            tg8Var.setIsVertical(z);
        }
        if (b32Var.Z1 == 0 && !b32Var.c2 && !b32Var.I0) {
            tg8Var.getCheckBox().setVisibility(0);
        } else {
            tg8Var.getCheckBox().setVisibility(8);
        }
        tu6 y0 = chatAttachAlertPhotoLayout.y0(Q);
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
        tg8Var.g(y0, z2, z3, z4, z5);
        if ((b32Var.k1 instanceof gw1) && b32Var.X2) {
            tg8Var.d(ChatAttachAlertPhotoLayout.Z1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            tg8Var.d(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && y0.b) {
            tg8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.J0 && !y0.b) {
            tg8Var.setAlpha(0.3f);
        } else {
            tg8Var.setAlpha(1.0f);
        }
        tg8Var.setUnderColor(b32Var.f4);
        tg8Var.getImageView().setTag(Integer.valueOf(Q));
        tg8Var.setTag(Integer.valueOf(Q));
        L(tg8Var, Q);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        yxb yxbVar = chatAttachAlertPhotoLayout.c;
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
                                    int i2 = cyb.U9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    ezb.s(imageView, i2, yxbVar, mode);
                                    frameLayout.addView(imageView, h3f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    ezb.s(imageView2, cyb.V9, yxbVar, mode);
                                    frameLayout.addView(imageView2, h3f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    ezb.X(textView, cyb.W9, yxbVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, h3f.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = bm.M(80.0f);
                                    return new eh9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                boolean z = ChatAttachAlertPhotoLayout.W1;
                                frameLayout2.setLayoutParams(new qg9(-1, bm.M(56.0f)));
                                o61 o61Var = new o61(yxbVar, context, true);
                                o61Var.setUseWrapContent(true);
                                o61Var.f();
                                o61Var.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new ip2(2131230930, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) hi6.M0(2131750432, null));
                                o61Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(o61Var, h3f.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new eh9(frameLayout2);
                            }
                            jx4 jx4Var = new jx4(context, b32Var.N2);
                            jx4Var.setLayoutParams(new qg9(-1, bm.M(400.0f)));
                            jx4Var.setGravity(17);
                            jx4Var.isClickable();
                            jx4Var.b.setOnClickListener(new vh3(new l62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 22));
                            jx4Var.a.setOnClickListener(new vh3(new l62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 23));
                            jx4Var.c.setOnClickListener(new eh3(jx4Var, new ah2(this, (byte) 19), (byte) 18));
                            return new eh9(jx4Var);
                        }
                        return new eh9(new View(context));
                    }
                    b32Var.getClass();
                    return new eh9(new zc0(context));
                }
                return new eh9(new wb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = bm.M(0.0f);
            return new eh9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            nf9 nf9Var = (nf9) arrayList.get(0);
            arrayList.remove(0);
            return nf9Var;
        }
        return M();
    }

    @Override
    public final void y(eh9 eh9Var) {
        if (eh9Var.a instanceof ng8) {
            this.y.f0.m();
        }
    }
}
