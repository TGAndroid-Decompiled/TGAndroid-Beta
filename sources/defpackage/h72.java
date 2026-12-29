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
public final class h72 extends kg9 {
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
    public final cn0 x = new cn0(this, (byte) 5);

    public h72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override
    public final boolean E(ch9 ch9Var) {
        my4 my4Var;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (!chatAttachAlertPhotoLayout.C0()) {
            if ((!ChatAttachAlertPhotoLayout.U1.isEmpty() || ((my4Var = chatAttachAlertPhotoLayout.o1) != null && my4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.V0 && b() > 30) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        bw6 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                if (!arrayList.isEmpty()) {
                    N = (bw6) arrayList.get(0);
                } else {
                    my4 my4Var = chatAttachAlertPhotoLayout.o1;
                    if (my4Var != null) {
                        py4[] py4VarArr = my4Var.e;
                        if (py4VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.Y1.I1(py4VarArr[0]);
                        }
                    }
                }
            } else {
                my4 my4Var2 = chatAttachAlertPhotoLayout.o1;
                if (my4Var2 != null) {
                    py4[] py4VarArr2 = my4Var2.e;
                    if (py4VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.Y1.I1(py4VarArr2[py4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (N != null) {
            long j = N.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return fj6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.a1) * i)) - (ch9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.a1;
        int paddingTop = ch9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(ch9 ch9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.a1;
        int ceil = (int) Math.ceil(this.n / i);
        if (ch9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
            View childAt = ch9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                return Utilities.i((((U / i) * i2) - childAt.getTop()) / ((ceil * i2) - (ch9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(ch9 ch9Var) {
        bw6 bw6Var;
        this.w = false;
        int childCount = ch9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ch9Var.getChildAt(i);
            if (childAt instanceof ei8) {
                ei8 ei8Var = (ei8) childAt;
                if (ei8Var.s && (bw6Var = ei8Var.N) != null) {
                    bw6Var.j(ei8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.w = true;
    }

    public final void L(ei8 ei8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V && !chatAttachAlertPhotoLayout.C0() && (O == 0 || O == chatAttachAlertPhotoLayout.a1 - 1)) {
            ei8Var.setOutlineProvider(this.x);
            ei8Var.setClipToOutline(true);
            ei8Var.invalidateOutline();
            return;
        }
        ei8Var.setClipToOutline(false);
        ei8Var.setOutlineProvider(null);
    }

    public final mg9 M() {
        ei8 ei8Var = new ei8(this.c, this.y.c);
        ei8Var.setFastScrollDelegate(new md1(this, (byte) 19));
        ei8Var.setDelegate(new z11(this, ei8Var, (byte) 26));
        return new ci9(ei8Var);
    }

    public final bw6 N(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (z && i > chatAttachAlertPhotoLayout.a1) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.x0(i);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h72.P():java.lang.Object[]");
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
        h72 h72Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == h72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            i++;
        }
        if (z && this == h72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.U1.size();
            my4 my4Var = chatAttachAlertPhotoLayout.o1;
            if (my4Var != null) {
                i += my4Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.j1) {
            this.f = true;
            i++;
        }
        if (this == h72Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    @Override
    public final int d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h72.d(int):int");
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V) {
            h64 h64Var = chatAttachAlertPhotoLayout.W;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 == null) || !chatAttachAlertPhotoLayout.K0) {
                i = 0;
            } else {
                i = 4;
            }
            h64Var.setVisibility(i);
        }
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((oy4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.E1);
                        return;
                    }
                    return;
                }
                yh8 yh8Var = (yh8) view;
                yh8Var.setItemSize(chatAttachAlertPhotoLayout.Z0);
                if (!z6 || !chatAttachAlertPhotoLayout.j1 || i != 0) {
                    i3 = 1;
                }
                yh8Var.setType(i3);
                return;
            }
            ((xh8) view).setItemSize(chatAttachAlertPhotoLayout.Z0);
            return;
        }
        int Q = Q(i);
        ei8 ei8Var = (ei8) view;
        if (this == chatAttachAlertPhotoLayout.V) {
            ei8Var.f();
        } else {
            if (chatAttachAlertPhotoLayout.O.o) {
                z = true;
            } else {
                z = false;
            }
            ei8Var.setIsVertical(z);
        }
        if (w22Var.c2 == 0 && !w22Var.f2 && !w22Var.L0) {
            ei8Var.getCheckBox().setVisibility(0);
        } else {
            ei8Var.getCheckBox().setVisibility(8);
        }
        bw6 x0 = chatAttachAlertPhotoLayout.x0(Q);
        if (x0 == null) {
            return;
        }
        int i4 = x0.C;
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
        if (w22Var != null && w22Var.r1) {
            z5 = true;
        } else {
            z5 = false;
        }
        ei8Var.h(x0, z2, z3, z4, z5);
        if ((w22Var.n1 instanceof yv1) && w22Var.a3) {
            ei8Var.e(ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            ei8Var.e(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.L0 && x0.b) {
            ei8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.M0 && !x0.b) {
            ei8Var.setAlpha(0.3f);
        } else {
            ei8Var.setAlpha(1.0f);
        }
        ei8Var.setUnderColor(w22Var.i4);
        ei8Var.getImageView().setTag(Integer.valueOf(Q));
        ei8Var.setTag(Integer.valueOf(Q));
        L(ei8Var, Q);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        ule uleVar = chatAttachAlertPhotoLayout.c;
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
                                    int i2 = yle.U9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    ane.s(imageView, i2, uleVar, mode);
                                    frameLayout.addView(imageView, euh.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    ane.s(imageView2, yle.V9, uleVar, mode);
                                    frameLayout.addView(imageView2, euh.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    ane.X(textView, yle.W9, uleVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, euh.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = nm.M(80.0f);
                                    return new ci9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                boolean z = ChatAttachAlertPhotoLayout.T1;
                                frameLayout2.setLayoutParams(new oh9(-1, nm.M(56.0f)));
                                w61 w61Var = new w61(uleVar, context, true);
                                w61Var.setUseWrapContent(true);
                                w61Var.f();
                                w61Var.setPadding(nm.M(28.0f), 0, nm.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new to2(2131230931, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) fj6.M0(2131750361, null));
                                w61Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(w61Var, euh.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new ci9(frameLayout2);
                            }
                            oy4 oy4Var = new oy4(context, w22Var.Q2);
                            oy4Var.setLayoutParams(new oh9(-1, nm.M(400.0f)));
                            oy4Var.setGravity(17);
                            oy4Var.isClickable();
                            oy4Var.b.setOnClickListener(new uh3(new e62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 24));
                            oy4Var.a.setOnClickListener(new uh3(new e62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 25));
                            oy4Var.c.setOnClickListener(new vh3(oy4Var, new ng2(this, (byte) 18), (byte) 18));
                            return new ci9(oy4Var);
                        }
                        return new ci9(new View(context));
                    }
                    w22Var.getClass();
                    return new ci9(new rd0(context));
                }
                return new ci9(new ub((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = nm.M(0.0f);
            return new ci9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            mg9 mg9Var = (mg9) arrayList.get(0);
            arrayList.remove(0);
            return mg9Var;
        }
        return M();
    }

    @Override
    public final void y(ci9 ci9Var) {
        if (ci9Var.a instanceof xh8) {
            this.y.i0.m();
        }
    }
}
