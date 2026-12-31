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
public final class c62 extends za9 {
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
    public final wm0 x = new wm0(this, (byte) 5);

    public c62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    @Override
    public final boolean E(rb9 rb9Var) {
        wv4 wv4Var;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (!chatAttachAlertPhotoLayout.B0()) {
            if ((!ChatAttachAlertPhotoLayout.U1.isEmpty() || ((wv4Var = chatAttachAlertPhotoLayout.o1) != null && wv4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.V0 && b() > 30) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        ds6 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                if (!arrayList.isEmpty()) {
                    N = (ds6) arrayList.get(0);
                } else {
                    wv4 wv4Var = chatAttachAlertPhotoLayout.o1;
                    if (wv4Var != null) {
                        zv4[] zv4VarArr = wv4Var.e;
                        if (zv4VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.Y1.o(zv4VarArr[0]);
                        }
                    }
                }
            } else {
                wv4 wv4Var2 = chatAttachAlertPhotoLayout.o1;
                if (wv4Var2 != null) {
                    zv4[] zv4VarArr2 = wv4Var2.e;
                    if (zv4VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.Y1.o(zv4VarArr2[zv4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (N != null) {
            long j = N.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return rf6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.a1) * i)) - (rb9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.a1;
        int paddingTop = rb9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(rb9 rb9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.a1;
        int ceil = (int) Math.ceil(this.n / i);
        if (rb9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
            View childAt = rb9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                return Utilities.i((((U / i) * i2) - childAt.getTop()) / ((ceil * i2) - (rb9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(rb9 rb9Var) {
        ds6 ds6Var;
        this.w = false;
        int childCount = rb9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = rb9Var.getChildAt(i);
            if (childAt instanceof id8) {
                id8 id8Var = (id8) childAt;
                if (id8Var.s && (ds6Var = id8Var.N) != null) {
                    ds6Var.j(id8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.w = true;
    }

    public final void L(id8 id8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V && !chatAttachAlertPhotoLayout.B0() && (O == 0 || O == chatAttachAlertPhotoLayout.a1 - 1)) {
            id8Var.setOutlineProvider(this.x);
            id8Var.setClipToOutline(true);
            id8Var.invalidateOutline();
            return;
        }
        id8Var.setClipToOutline(false);
        id8Var.setOutlineProvider(null);
    }

    public final bb9 M() {
        id8 id8Var = new id8(this.c, this.y.c);
        id8Var.setFastScrollDelegate(new xc1(this, (byte) 19));
        id8Var.setDelegate(new o11(this, id8Var, (byte) 26));
        return new rc9(id8Var);
    }

    public final ds6 N(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.a1) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.w0(i);
    }

    public final int O(int i) {
        boolean z = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && !chatAttachAlertPhotoLayout.j1) {
            i++;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            return i + 1;
        }
        return i;
    }

    public final java.lang.Object[] P() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c62.P():java.lang.Object[]");
    }

    public final int Q(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.a1) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            i--;
        }
        if (chatAttachAlertPhotoLayout.E1) {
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
        c62 c62Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == c62Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            i++;
        }
        if (z && this == c62Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.U1.size();
            wv4 wv4Var = chatAttachAlertPhotoLayout.o1;
            if (wv4Var != null) {
                i += wv4Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.j1) {
            this.f = true;
            i++;
        }
        if (this == c62Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    @Override
    public final int d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c62.d(int):int");
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V) {
            j44 j44Var = chatAttachAlertPhotoLayout.W;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 == null) || !chatAttachAlertPhotoLayout.K0) {
                i = 0;
            } else {
                i = 4;
            }
            j44Var.setVisibility(i);
        }
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((yv4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.E1);
                        return;
                    }
                    return;
                }
                cd8 cd8Var = (cd8) view;
                cd8Var.setItemSize(chatAttachAlertPhotoLayout.Z0);
                if (!z6 || !chatAttachAlertPhotoLayout.j1 || i != 0) {
                    i3 = 1;
                }
                cd8Var.setType(i3);
                return;
            }
            ((bd8) view).setItemSize(chatAttachAlertPhotoLayout.Z0);
            return;
        }
        int Q = Q(i);
        id8 id8Var = (id8) view;
        if (this == chatAttachAlertPhotoLayout.V) {
            id8Var.f();
        } else {
            if (chatAttachAlertPhotoLayout.O.o) {
                z = true;
            } else {
                z = false;
            }
            id8Var.setIsVertical(z);
        }
        if (s12Var.c2 == 0 && !s12Var.f2 && !s12Var.L0) {
            id8Var.getCheckBox().setVisibility(0);
        } else {
            id8Var.getCheckBox().setVisibility(8);
        }
        ds6 w0 = chatAttachAlertPhotoLayout.w0(Q);
        if (w0 == null) {
            return;
        }
        int i4 = w0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z6 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (Q == b() - 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (s12Var != null && s12Var.r1) {
            z5 = true;
        } else {
            z5 = false;
        }
        id8Var.h(w0, z2, z3, z4, z5);
        if ((s12Var.n1 instanceof wu1) && s12Var.a3) {
            id8Var.e(ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            id8Var.e(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.L0 && w0.b) {
            id8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.M0 && !w0.b) {
            id8Var.setAlpha(0.3f);
        } else {
            id8Var.setAlpha(1.0f);
        }
        id8Var.setUnderColor(s12Var.i4);
        id8Var.getImageView().setTag(Integer.valueOf(Q));
        id8Var.setTag(Integer.valueOf(Q));
        L(id8Var, Q);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        wue wueVar = chatAttachAlertPhotoLayout.c;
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
                                    int i2 = ave.U9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    bwe.s(imageView, i2, wueVar, mode);
                                    frameLayout.addView(imageView, g2i.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    bwe.s(imageView2, ave.V9, wueVar, mode);
                                    frameLayout.addView(imageView2, g2i.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    bwe.X(textView, ave.W9, wueVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, g2i.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = pm.M(80.0f);
                                    return new rc9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                boolean z = ChatAttachAlertPhotoLayout.T1;
                                frameLayout2.setLayoutParams(new dc9(-1, pm.M(56.0f)));
                                k61 k61Var = new k61(wueVar, context, true);
                                k61Var.setUseWrapContent(true);
                                k61Var.f();
                                k61Var.setPadding(pm.M(28.0f), 0, pm.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new fn2(2131230931, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) rf6.M0(2131750361, null));
                                k61Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(k61Var, g2i.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new rc9(frameLayout2);
                            }
                            yv4 yv4Var = new yv4(context, s12Var.Q2);
                            yv4Var.setLayoutParams(new dc9(-1, pm.M(400.0f)));
                            yv4Var.setGravity(17);
                            yv4Var.isClickable();
                            yv4Var.b.setOnClickListener(new dg3(new a52(chatAttachAlertPhotoLayout, (byte) 6), (byte) 24));
                            yv4Var.a.setOnClickListener(new dg3(new a52(chatAttachAlertPhotoLayout, (byte) 7), (byte) 25));
                            yv4Var.c.setOnClickListener(new ug3(yv4Var, new af2(this, (byte) 18), (byte) 17));
                            return new rc9(yv4Var);
                        }
                        return new rc9(new View(context));
                    }
                    s12Var.getClass();
                    return new rc9(new md0(context));
                }
                return new rc9(new wb((byte) 6, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = pm.M(0.0f);
            return new rc9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            bb9 bb9Var = (bb9) arrayList.get(0);
            arrayList.remove(0);
            return bb9Var;
        }
        return M();
    }

    @Override
    public final void y(rc9 rc9Var) {
        if (rc9Var.a instanceof bd8) {
            this.y.i0.m();
        }
    }
}
