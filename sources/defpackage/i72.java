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
public final class i72 extends jh9 {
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
    public final km0 x = new km0(this, (byte) 5);

    public i72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override
    public final boolean E(bi9 bi9Var) {
        px4 px4Var;
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (!chatAttachAlertPhotoLayout.C0()) {
            if ((!ChatAttachAlertPhotoLayout.R1.isEmpty() || ((px4Var = chatAttachAlertPhotoLayout.l1) != null && px4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        xv6 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.R1;
                if (!arrayList.isEmpty()) {
                    N = (xv6) arrayList.get(0);
                } else {
                    px4 px4Var = chatAttachAlertPhotoLayout.l1;
                    if (px4Var != null) {
                        sx4[] sx4VarArr = px4Var.e;
                        if (sx4VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.V1.I(sx4VarArr[0]);
                        }
                    }
                }
            } else {
                px4 px4Var2 = chatAttachAlertPhotoLayout.l1;
                if (px4Var2 != null) {
                    sx4[] sx4VarArr2 = px4Var2.e;
                    if (sx4VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.V1.I(sx4VarArr2[sx4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (N != null) {
            long j = N.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return wi6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.X0) * i)) - (bi9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.W0 + chatAttachAlertPhotoLayout.Y0.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.X0;
        int paddingTop = bi9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(bi9 bi9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.X0;
        int ceil = (int) Math.ceil(this.n / i);
        if (bi9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.W0 + chatAttachAlertPhotoLayout.Y0.b;
            View childAt = bi9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                return Utilities.i((((U / i) * i2) - childAt.getTop()) / ((ceil * i2) - (bi9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(bi9 bi9Var) {
        xv6 xv6Var;
        this.w = false;
        int childCount = bi9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bi9Var.getChildAt(i);
            if (childAt instanceof li8) {
                li8 li8Var = (li8) childAt;
                if (li8Var.s && (xv6Var = li8Var.K) != null) {
                    xv6Var.j(li8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.w = true;
    }

    public final void L(li8 li8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.S && !chatAttachAlertPhotoLayout.C0() && (O == 0 || O == chatAttachAlertPhotoLayout.X0 - 1)) {
            li8Var.setOutlineProvider(this.x);
            li8Var.setClipToOutline(true);
            li8Var.invalidateOutline();
            return;
        }
        li8Var.setClipToOutline(false);
        li8Var.setOutlineProvider(null);
    }

    public final lh9 M() {
        li8 li8Var = new li8(this.c, this.y.c);
        li8Var.setFastScrollDelegate(new bf1(this, (byte) 17));
        li8Var.setDelegate(new n11(this, li8Var, (byte) 26));
        return new cj9(li8Var);
    }

    public final xv6 N(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.X0) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.Q1;
        return chatAttachAlertPhotoLayout.x0(i);
    }

    public final int O(int i) {
        boolean z = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1 && !chatAttachAlertPhotoLayout.g1) {
            i++;
        }
        if (chatAttachAlertPhotoLayout.B1) {
            return i + 1;
        }
        return i;
    }

    public final java.lang.Object[] P() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i72.P():java.lang.Object[]");
    }

    public final int Q(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.X0) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1) {
            i--;
        }
        if (chatAttachAlertPhotoLayout.B1) {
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
        i72 i72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.h1;
        if (z && this == i72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.B1) {
            i++;
        }
        if (z && this == i72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.R1.size();
            px4 px4Var = chatAttachAlertPhotoLayout.l1;
            if (px4Var != null) {
                i += px4Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.X0 && !chatAttachAlertPhotoLayout.g1) {
            this.f = true;
            i++;
        }
        if (this == i72Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    @Override
    public final int d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i72.d(int):int");
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.S) {
            a64 a64Var = chatAttachAlertPhotoLayout.T;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.h1 && chatAttachAlertPhotoLayout.l1 == null) || !chatAttachAlertPhotoLayout.H0) {
                i = 0;
            } else {
                i = 4;
            }
            a64Var.setVisibility(i);
        }
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((rx4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.B1);
                        return;
                    }
                    return;
                }
                gi8 gi8Var = (gi8) view;
                gi8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                if (!z6 || !chatAttachAlertPhotoLayout.g1 || i != 0) {
                    i3 = 1;
                }
                gi8Var.setType(i3);
                return;
            }
            ((fi8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
            return;
        }
        int Q = Q(i);
        li8 li8Var = (li8) view;
        if (this == chatAttachAlertPhotoLayout.S) {
            li8Var.f();
        } else {
            if (chatAttachAlertPhotoLayout.L.o) {
                z = true;
            } else {
                z = false;
            }
            li8Var.setIsVertical(z);
        }
        if (u22Var.Z1 == 0 && !u22Var.c2 && !u22Var.I0) {
            li8Var.getCheckBox().setVisibility(0);
        } else {
            li8Var.getCheckBox().setVisibility(8);
        }
        xv6 x0 = chatAttachAlertPhotoLayout.x0(Q);
        if (x0 == null) {
            return;
        }
        int i4 = x0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
        if (hashMap.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z6 && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (Q == b() - 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (u22Var != null && u22Var.o1) {
            z5 = true;
        } else {
            z5 = false;
        }
        li8Var.h(x0, z2, z3, z4, z5);
        if ((u22Var.k1 instanceof zv1) && u22Var.X2) {
            li8Var.e(ChatAttachAlertPhotoLayout.T1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            li8Var.e(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && x0.b) {
            li8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.J0 && !x0.b) {
            li8Var.setAlpha(0.3f);
        } else {
            li8Var.setAlpha(1.0f);
        }
        li8Var.setUnderColor(u22Var.f4);
        li8Var.getImageView().setTag(Integer.valueOf(Q));
        li8Var.setTag(Integer.valueOf(Q));
        L(li8Var, Q);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        k0c k0cVar = chatAttachAlertPhotoLayout.c;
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
                                    int i2 = p0c.U9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    r1c.s(imageView, i2, k0cVar, mode);
                                    frameLayout.addView(imageView, n6f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    r1c.s(imageView2, p0c.V9, k0cVar, mode);
                                    frameLayout.addView(imageView2, n6f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    r1c.X(textView, p0c.W9, k0cVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, n6f.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = bm.M(80.0f);
                                    return new cj9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                boolean z = ChatAttachAlertPhotoLayout.Q1;
                                frameLayout2.setLayoutParams(new oi9(-1, bm.M(56.0f)));
                                l61 l61Var = new l61(k0cVar, context, true);
                                l61Var.setUseWrapContent(true);
                                l61Var.f();
                                l61Var.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new gp2(2131230930, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) wi6.M0(2131750395, null));
                                l61Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(l61Var, n6f.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new cj9(frameLayout2);
                            }
                            rx4 rx4Var = new rx4(context, u22Var.N2);
                            rx4Var.setLayoutParams(new oi9(-1, bm.M(400.0f)));
                            rx4Var.setGravity(17);
                            rx4Var.isClickable();
                            rx4Var.b.setOnClickListener(new th3(new f62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 23));
                            rx4Var.a.setOnClickListener(new th3(new f62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 24));
                            rx4Var.c.setOnClickListener(new bh3(rx4Var, new ah2(this, (byte) 19), (byte) 18));
                            return new cj9(rx4Var);
                        }
                        return new cj9(new View(context));
                    }
                    u22Var.getClass();
                    return new cj9(new zc0(context));
                }
                return new cj9(new wb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = bm.M(0.0f);
            return new cj9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            lh9 lh9Var = (lh9) arrayList.get(0);
            arrayList.remove(0);
            return lh9Var;
        }
        return M();
    }

    @Override
    public final void y(cj9 cj9Var) {
        if (cj9Var.a instanceof fi8) {
            this.y.f0.m();
        }
    }
}
