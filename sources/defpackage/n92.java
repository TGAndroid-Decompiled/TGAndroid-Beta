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
public final class n92 extends co9 {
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
    public final co0 x = new co0(this, (byte) 5);

    public n92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.y = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override
    public final boolean E(uo9 uo9Var) {
        r25 r25Var;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (!chatAttachAlertPhotoLayout.C0()) {
            if ((!ChatAttachAlertPhotoLayout.U1.isEmpty() || ((r25Var = chatAttachAlertPhotoLayout.o1) != null && r25Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.V0 && b() > 30) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        a27 N = N(i);
        if (N == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
                if (!arrayList.isEmpty()) {
                    N = (a27) arrayList.get(0);
                } else {
                    r25 r25Var = chatAttachAlertPhotoLayout.o1;
                    if (r25Var != null) {
                        u25[] u25VarArr = r25Var.e;
                        if (u25VarArr.length > 0) {
                            N = ChatAttachAlertPhotoLayout.Y1.B(u25VarArr[0]);
                        }
                    }
                }
            } else {
                r25 r25Var2 = chatAttachAlertPhotoLayout.o1;
                if (r25Var2 != null) {
                    u25[] u25VarArr2 = r25Var2.e;
                    if (u25VarArr2.length > 0) {
                        N = ChatAttachAlertPhotoLayout.Y1.B(u25VarArr2[u25VarArr2.length - 1]);
                    }
                }
            }
        }
        if (N != null) {
            long j = N.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return xo6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.a1) * i)) - (uo9Var.getMeasuredHeight() - N0)) * f;
        float f2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.a1;
        int paddingTop = uo9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(uo9 uo9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        int i = chatAttachAlertPhotoLayout.a1;
        int ceil = (int) Math.ceil(this.n / i);
        if (uo9Var.getChildCount() != 0) {
            int i2 = chatAttachAlertPhotoLayout.Z0 + chatAttachAlertPhotoLayout.b1.b;
            View childAt = uo9Var.getChildAt(0);
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                return Utilities.i((((U / i) * i2) - childAt.getTop()) / ((ceil * i2) - (uo9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(uo9 uo9Var) {
        a27 a27Var;
        this.w = false;
        int childCount = uo9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = uo9Var.getChildAt(i);
            if (childAt instanceof yo8) {
                yo8 yo8Var = (yo8) childAt;
                if (yo8Var.s && (a27Var = yo8Var.N) != null) {
                    a27Var.j(yo8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.w = true;
    }

    public final void L(yo8 yo8Var, int i) {
        int O = O(i);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V && !chatAttachAlertPhotoLayout.C0() && (O == 0 || O == chatAttachAlertPhotoLayout.a1 - 1)) {
            yo8Var.setOutlineProvider(this.x);
            yo8Var.setClipToOutline(true);
            yo8Var.invalidateOutline();
            return;
        }
        yo8Var.setClipToOutline(false);
        yo8Var.setOutlineProvider(null);
    }

    public final eo9 M() {
        yo8 yo8Var = new yo8(this.c, this.y.c);
        yo8Var.setFastScrollDelegate(new af1(this, (byte) 19));
        yo8Var.setDelegate(new g31(this, yo8Var, (byte) 26));
        return new vp9(yo8Var);
    }

    public final a27 N(int i) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n92.P():java.lang.Object[]");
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
        n92 n92Var = chatAttachAlertPhotoLayout.V;
        if (!chatAttachAlertPhotoLayout.K0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.k1;
        if (z && this == n92Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.E1) {
            i++;
        }
        if (z && this == n92Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.U1.size();
            r25 r25Var = chatAttachAlertPhotoLayout.o1;
            if (r25Var != null) {
                i += r25Var.e.length;
            }
        }
        this.s = i;
        if (this.e && i > chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.j1) {
            this.f = true;
            i++;
        }
        if (this == n92Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    @Override
    public final int d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n92.d(int):int");
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        if (this == chatAttachAlertPhotoLayout.V) {
            ca4 ca4Var = chatAttachAlertPhotoLayout.W;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 == null) || !chatAttachAlertPhotoLayout.K0) {
                i = 0;
            } else {
                i = 4;
            }
            ca4Var.setVisibility(i);
        }
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((t25) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.E1);
                        return;
                    }
                    return;
                }
                to8 to8Var = (to8) view;
                to8Var.setItemSize(chatAttachAlertPhotoLayout.Z0);
                if (!z6 || !chatAttachAlertPhotoLayout.j1 || i != 0) {
                    i3 = 1;
                }
                to8Var.setType(i3);
                return;
            }
            ((so8) view).setItemSize(chatAttachAlertPhotoLayout.Z0);
            return;
        }
        int Q = Q(i);
        yo8 yo8Var = (yo8) view;
        if (this == chatAttachAlertPhotoLayout.V) {
            yo8Var.f();
        } else {
            if (chatAttachAlertPhotoLayout.O.o) {
                z = true;
            } else {
                z = false;
            }
            yo8Var.setIsVertical(z);
        }
        if (a52Var.c2 == 0 && !a52Var.f2 && !a52Var.L0) {
            yo8Var.getCheckBox().setVisibility(0);
        } else {
            yo8Var.getCheckBox().setVisibility(8);
        }
        a27 x0 = chatAttachAlertPhotoLayout.x0(Q);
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
        if (a52Var != null && a52Var.r1) {
            z5 = true;
        } else {
            z5 = false;
        }
        yo8Var.h(x0, z2, z3, z4, z5);
        if ((a52Var.n1 instanceof yx1) && a52Var.a3) {
            yo8Var.e(ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            yo8Var.e(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.L0 && x0.b) {
            yo8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.M0 && !x0.b) {
            yo8Var.setAlpha(0.3f);
        } else {
            yo8Var.setAlpha(1.0f);
        }
        yo8Var.setUnderColor(a52Var.i4);
        yo8Var.getImageView().setTag(Integer.valueOf(Q));
        yo8Var.setTag(Integer.valueOf(Q));
        L(yo8Var, Q);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.y;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        h8c h8cVar = chatAttachAlertPhotoLayout.c;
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
                                    int i2 = l8c.U9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    n9c.s(imageView, i2, h8cVar, mode);
                                    frameLayout.addView(imageView, mgf.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    n9c.s(imageView2, l8c.V9, h8cVar, mode);
                                    frameLayout.addView(imageView2, mgf.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    n9c.X(textView, l8c.W9, h8cVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, mgf.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = cn.M(80.0f);
                                    return new vp9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                boolean z = ChatAttachAlertPhotoLayout.T1;
                                frameLayout2.setLayoutParams(new hp9(-1, cn.M(56.0f)));
                                f81 f81Var = new f81(h8cVar, context, true);
                                f81Var.setUseWrapContent(true);
                                f81Var.f();
                                f81Var.setPadding(cn.M(28.0f), 0, cn.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new pr2(2131230931, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) xo6.M0(2131750362, null));
                                f81Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(f81Var, mgf.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new vp9(frameLayout2);
                            }
                            t25 t25Var = new t25(context, a52Var.Q2);
                            t25Var.setLayoutParams(new hp9(-1, cn.M(400.0f)));
                            t25Var.setGravity(17);
                            t25Var.isClickable();
                            t25Var.b.setOnClickListener(new xk3(new k82(chatAttachAlertPhotoLayout, (byte) 6), (byte) 24));
                            t25Var.a.setOnClickListener(new xk3(new k82(chatAttachAlertPhotoLayout, (byte) 7), (byte) 25));
                            t25Var.c.setOnClickListener(new yk3(t25Var, new hj2(this, (byte) 18), (byte) 18));
                            return new vp9(t25Var);
                        }
                        return new vp9(new View(context));
                    }
                    a52Var.getClass();
                    return new vp9(new ke0(context));
                }
                return new vp9(new wb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = cn.M(0.0f);
            return new vp9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            eo9 eo9Var = (eo9) arrayList.get(0);
            arrayList.remove(0);
            return eo9Var;
        }
        return M();
    }

    @Override
    public final void y(vp9 vp9Var) {
        if (vp9Var.a instanceof so8) {
            this.y.i0.m();
        }
    }
}
