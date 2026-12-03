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
public final class i72 extends ub9 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public boolean s;
    public final ChatAttachAlertPhotoLayout x;
    public final ArrayList h = new ArrayList(8);
    public final bm0 w = new bm0(this, (byte) 5);

    public i72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.x = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override
    public final boolean E(mc9 mc9Var) {
        cw4 cw4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.K1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if ((!isEmpty || ((cw4Var = chatAttachAlertPhotoLayout.f1) != null && cw4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        ms6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
                if (!arrayList.isEmpty()) {
                    M = (ms6) arrayList.get(0);
                } else {
                    cw4 cw4Var = chatAttachAlertPhotoLayout.f1;
                    if (cw4Var != null) {
                        fw4[] fw4VarArr = cw4Var.e;
                        if (fw4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.O1.a(fw4VarArr[0]);
                        }
                    }
                }
            } else {
                cw4 cw4Var2 = chatAttachAlertPhotoLayout.f1;
                if (cw4Var2 != null) {
                    fw4[] fw4VarArr2 = cw4Var2.e;
                    if (fw4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.O1.a(fw4VarArr2[fw4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (M != null) {
            long j = M.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return qf6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        int measuredHeight;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.Y0) * measuredHeight)) - (mc9Var.getMeasuredHeight() - N0)) * f;
        float measuredHeight2 = mc9Var.getChildAt(0).getMeasuredHeight();
        iArr[0] = ((int) (ceil / measuredHeight2)) * chatAttachAlertPhotoLayout.Y0;
        int paddingTop = mc9Var.getPaddingTop() + ((int) (ceil % measuredHeight2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(mc9 mc9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        byte b = chatAttachAlertPhotoLayout.Y0;
        int ceil = (int) Math.ceil(this.n / b);
        if (mc9Var.getChildCount() != 0) {
            int measuredHeight = mc9Var.getChildAt(0).getMeasuredHeight();
            View childAt = mc9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                return Utilities.i((((S / b) * measuredHeight) - childAt.getTop()) / ((ceil * measuredHeight) - (mc9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(mc9 mc9Var) {
        ms6 ms6Var;
        this.s = false;
        int childCount = mc9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = mc9Var.getChildAt(i);
            if (childAt instanceof dd8) {
                dd8 dd8Var = (dd8) childAt;
                if (dd8Var.s && (ms6Var = dd8Var.I) != null) {
                    ms6Var.j(dd8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.s = true;
    }

    public final wb9 L() {
        dd8 dd8Var = new dd8(this.c, this.x.c);
        dd8Var.setFastScrollDelegate(new se1(this, (byte) 18));
        dd8Var.setDelegate(new g11(this, dd8Var, (byte) 26));
        return new pd9(dd8Var);
    }

    public final ms6 M(int i) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i72.O():java.lang.Object[]");
    }

    @Override
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        i72 i72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == i72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i++;
        }
        if (z && this == i72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.K1.size();
            cw4 cw4Var = chatAttachAlertPhotoLayout.f1;
            if (cw4Var != null) {
                i += cw4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.Y0 && !chatAttachAlertPhotoLayout.a1) {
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
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (this == chatAttachAlertPhotoLayout.S) {
            f54 f54Var = chatAttachAlertPhotoLayout.T;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.f1 == null) || !chatAttachAlertPhotoLayout.H0) {
                i = 0;
            } else {
                i = 4;
            }
            f54Var.setVisibility(i);
        }
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        i72 i72Var = chatAttachAlertPhotoLayout.S;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((ew4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.v1);
                        return;
                    }
                    return;
                }
                yc8 yc8Var = (yc8) view;
                yc8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                if (!z6 || !chatAttachAlertPhotoLayout.a1 || i != 0) {
                    i3 = 1;
                }
                yc8Var.setType(i3);
                return;
            }
            ((xc8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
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
        dd8 dd8Var = (dd8) view;
        if (this == i72Var) {
            dd8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
        } else {
            if (chatAttachAlertPhotoLayout.L.o) {
                z = true;
            } else {
                z = false;
            }
            dd8Var.setIsVertical(z);
        }
        if (x22Var.Z1 == 0 && !x22Var.c2 && !x22Var.I0) {
            dd8Var.getCheckBox().setVisibility(0);
        } else {
            dd8Var.getCheckBox().setVisibility(8);
        }
        ms6 t0 = chatAttachAlertPhotoLayout.t0(i);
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
        if (x22Var != null && x22Var.o1) {
            z5 = true;
        } else {
            z5 = false;
        }
        dd8Var.e(t0, z2, z3, z4, z5);
        if ((x22Var.k1 instanceof cw1) && x22Var.X2) {
            dd8Var.c(ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            dd8Var.c(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && t0.b) {
            dd8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.J0 && !t0.b) {
            dd8Var.setAlpha(0.3f);
        } else {
            dd8Var.setAlpha(1.0f);
        }
        dd8Var.setUnderColor(x22Var.f4);
        dd8Var.getImageView().setTag(Integer.valueOf(i));
        dd8Var.setTag(Integer.valueOf(i));
        int N = N(i);
        if (this == i72Var && (N == 0 || N == chatAttachAlertPhotoLayout.Y0 - 1)) {
            dd8Var.setOutlineProvider(this.w);
            dd8Var.setClipToOutline(true);
            dd8Var.invalidateOutline();
            return;
        }
        dd8Var.setClipToOutline(false);
        dd8Var.setOutlineProvider(null);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        stb stbVar = chatAttachAlertPhotoLayout.c;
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
                                    int i2 = wtb.aa;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    uub.s(imageView, i2, stbVar, mode);
                                    frameLayout.addView(imageView, sye.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    uub.s(imageView2, wtb.ba, stbVar, mode);
                                    frameLayout.addView(imageView2, sye.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    uub.X(textView, wtb.ca, stbVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, sye.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = pl.M(80.0f);
                                    return new pd9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                frameLayout2.setLayoutParams(new bd9(-1, pl.M(56.0f)));
                                b61 b61Var = new b61(stbVar, context, true);
                                b61Var.setUseWrapContent(true);
                                b61Var.f();
                                b61Var.setPadding(pl.M(28.0f), 0, pl.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new no2(2131230930, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) qf6.M0(2131750434, null));
                                b61Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(b61Var, sye.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new pd9(frameLayout2);
                            }
                            ew4 ew4Var = new ew4(context, x22Var.N2);
                            ew4Var.setLayoutParams(new bd9(-1, pl.M(400.0f)));
                            ew4Var.setGravity(17);
                            ew4Var.isClickable();
                            ew4Var.b.setOnClickListener(new lj3(new g62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 21));
                            ew4Var.a.setOnClickListener(new lj3(new g62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 22));
                            ew4Var.c.setOnClickListener(new jg3(ew4Var, new kg2(this, (byte) 18), (byte) 17));
                            return new pd9(ew4Var);
                        }
                        return new pd9(new View(context));
                    }
                    x22Var.getClass();
                    return new pd9(new h72(this, context));
                }
                return new pd9(new tb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = pl.M(0.0f);
            return new pd9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            wb9 wb9Var = (wb9) arrayList.get(0);
            arrayList.remove(0);
            return wb9Var;
        }
        return L();
    }

    @Override
    public final void y(pd9 pd9Var) {
        if (pd9Var.a instanceof xc8) {
            this.x.f0.j();
        }
    }
}
