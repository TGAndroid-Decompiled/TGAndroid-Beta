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
public final class g72 extends se9 {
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

    public g72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override
    public final boolean E(kf9 kf9Var) {
        ly4 ly4Var;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (!chatAttachAlertPhotoLayout.C0()) {
            if ((!ChatAttachAlertPhotoLayout.U1.isEmpty() || ((ly4Var = chatAttachAlertPhotoLayout.o1) != null && ly4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.V0 && b() > 30) {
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
                ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                if (!arrayList.isEmpty()) {
                    N = (uu6) arrayList.get(0);
                } else {
                    ly4 ly4Var = chatAttachAlertPhotoLayout.o1;
                    if (ly4Var != null) {
                        oy4[] oy4VarArr = ly4Var.e;
                        if (oy4VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.Y1.H1(oy4VarArr[0]);
                        }
                    }
                }
            } else {
                ly4 ly4Var2 = chatAttachAlertPhotoLayout.o1;
                if (ly4Var2 != null) {
                    oy4[] oy4VarArr2 = ly4Var2.e;
                    if (oy4VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.Y1.H1(oy4VarArr2[oy4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (N != null) {
            long j = N.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return ki6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.a1) * i)) - (kf9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.a1;
        int paddingTop = kf9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(kf9 kf9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.a1;
        int ceil = (int) Math.ceil(this.n / i);
        if (kf9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
            View childAt = kf9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                return Utilities.i((((U / i) * i2) - childAt.getTop()) / ((ceil * i2) - (kf9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(kf9 kf9Var) {
        uu6 uu6Var;
        this.w = false;
        int childCount = kf9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = kf9Var.getChildAt(i);
            if (childAt instanceof lg8) {
                lg8 lg8Var = (lg8) childAt;
                if (lg8Var.s && (uu6Var = lg8Var.N) != null) {
                    uu6Var.j(lg8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.w = true;
    }

    public final void L(lg8 lg8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V && !chatAttachAlertPhotoLayout.C0() && (O == 0 || O == chatAttachAlertPhotoLayout.a1 - 1)) {
            lg8Var.setOutlineProvider(this.x);
            lg8Var.setClipToOutline(true);
            lg8Var.invalidateOutline();
            return;
        }
        lg8Var.setClipToOutline(false);
        lg8Var.setOutlineProvider(null);
    }

    public final ue9 M() {
        lg8 lg8Var = new lg8(this.c, this.y.c);
        lg8Var.setFastScrollDelegate(new ld1(this, (byte) 19));
        lg8Var.setDelegate(new y11(this, lg8Var, (byte) 26));
        return new kg9(lg8Var);
    }

    public final uu6 N(int i) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g72.P():java.lang.Object[]");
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
        g72 g72Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == g72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            i++;
        }
        if (z && this == g72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.U1.size();
            ly4 ly4Var = chatAttachAlertPhotoLayout.o1;
            if (ly4Var != null) {
                i += ly4Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.j1) {
            this.f = true;
            i++;
        }
        if (this == g72Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    @Override
    public final int d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g72.d(int):int");
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V) {
            g64 g64Var = chatAttachAlertPhotoLayout.W;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 == null) || !chatAttachAlertPhotoLayout.K0) {
                i = 0;
            } else {
                i = 4;
            }
            g64Var.setVisibility(i);
        }
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((ny4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.E1);
                        return;
                    }
                    return;
                }
                gg8 gg8Var = (gg8) view;
                gg8Var.setItemSize(chatAttachAlertPhotoLayout.Z0);
                if (!z6 || !chatAttachAlertPhotoLayout.j1 || i != 0) {
                    i3 = 1;
                }
                gg8Var.setType(i3);
                return;
            }
            ((fg8) view).setItemSize(chatAttachAlertPhotoLayout.Z0);
            return;
        }
        int Q = Q(i);
        lg8 lg8Var = (lg8) view;
        if (this == chatAttachAlertPhotoLayout.V) {
            lg8Var.f();
        } else {
            if (chatAttachAlertPhotoLayout.O.o) {
                z = true;
            } else {
                z = false;
            }
            lg8Var.setIsVertical(z);
        }
        if (v22Var.c2 == 0 && !v22Var.f2 && !v22Var.L0) {
            lg8Var.getCheckBox().setVisibility(0);
        } else {
            lg8Var.getCheckBox().setVisibility(8);
        }
        uu6 x0 = chatAttachAlertPhotoLayout.x0(Q);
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
        if (v22Var != null && v22Var.r1) {
            z5 = true;
        } else {
            z5 = false;
        }
        lg8Var.h(x0, z2, z3, z4, z5);
        if ((v22Var.n1 instanceof yv1) && v22Var.a3) {
            lg8Var.e(ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            lg8Var.e(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.L0 && x0.b) {
            lg8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.M0 && !x0.b) {
            lg8Var.setAlpha(0.3f);
        } else {
            lg8Var.setAlpha(1.0f);
        }
        lg8Var.setUnderColor(v22Var.i4);
        lg8Var.getImageView().setTag(Integer.valueOf(Q));
        lg8Var.setTag(Integer.valueOf(Q));
        L(lg8Var, Q);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        wie wieVar = chatAttachAlertPhotoLayout.c;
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
                                    int i2 = aje.U9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    cke.s(imageView, i2, wieVar, mode);
                                    frameLayout.addView(imageView, nqh.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    cke.s(imageView2, aje.V9, wieVar, mode);
                                    frameLayout.addView(imageView2, nqh.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    cke.X(textView, aje.W9, wieVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, nqh.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = nm.M(80.0f);
                                    return new kg9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                boolean z = ChatAttachAlertPhotoLayout.T1;
                                frameLayout2.setLayoutParams(new wf9(-1, nm.M(56.0f)));
                                v61 v61Var = new v61(wieVar, context, true);
                                v61Var.setUseWrapContent(true);
                                v61Var.f();
                                v61Var.setPadding(nm.M(28.0f), 0, nm.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new so2(2131230931, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ki6.M0(2131750361, null));
                                v61Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(v61Var, nqh.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new kg9(frameLayout2);
                            }
                            ny4 ny4Var = new ny4(context, v22Var.Q2);
                            ny4Var.setLayoutParams(new wf9(-1, nm.M(400.0f)));
                            ny4Var.setGravity(17);
                            ny4Var.isClickable();
                            ny4Var.b.setOnClickListener(new th3(new d62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 24));
                            ny4Var.a.setOnClickListener(new th3(new d62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 25));
                            ny4Var.c.setOnClickListener(new uh3(ny4Var, new mg2(this, (byte) 18), (byte) 18));
                            return new kg9(ny4Var);
                        }
                        return new kg9(new View(context));
                    }
                    v22Var.getClass();
                    return new kg9(new rd0(context));
                }
                return new kg9(new ub((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = nm.M(0.0f);
            return new kg9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            ue9 ue9Var = (ue9) arrayList.get(0);
            arrayList.remove(0);
            return ue9Var;
        }
        return M();
    }

    @Override
    public final void y(kg9 kg9Var) {
        if (kg9Var.a instanceof fg8) {
            this.y.i0.m();
        }
    }
}
