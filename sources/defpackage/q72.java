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
public final class q72 extends pe9 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public boolean s;
    public final ChatAttachAlertPhotoLayout x;
    public final ArrayList h = new ArrayList(8);
    public final km0 w = new km0(this, (byte) 5);

    public q72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.x = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override
    public final boolean E(hf9 hf9Var) {
        uw4 uw4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.K1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if ((!isEmpty || ((uw4Var = chatAttachAlertPhotoLayout.f1) != null && uw4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        hu6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
                if (!arrayList.isEmpty()) {
                    M = (hu6) arrayList.get(0);
                } else {
                    uw4 uw4Var = chatAttachAlertPhotoLayout.f1;
                    if (uw4Var != null) {
                        xw4[] xw4VarArr = uw4Var.e;
                        if (xw4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.O1.S(xw4VarArr[0]);
                        }
                    }
                }
            } else {
                uw4 uw4Var2 = chatAttachAlertPhotoLayout.f1;
                if (uw4Var2 != null) {
                    xw4[] xw4VarArr2 = uw4Var2.e;
                    if (xw4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.O1.S(xw4VarArr2[xw4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (M != null) {
            long j = M.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return kh6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        int measuredHeight;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.Y0) * measuredHeight)) - (hf9Var.getMeasuredHeight() - N0)) * f;
        float measuredHeight2 = hf9Var.getChildAt(0).getMeasuredHeight();
        iArr[0] = ((int) (ceil / measuredHeight2)) * chatAttachAlertPhotoLayout.Y0;
        int paddingTop = hf9Var.getPaddingTop() + ((int) (ceil % measuredHeight2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(hf9 hf9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        byte b = chatAttachAlertPhotoLayout.Y0;
        int ceil = (int) Math.ceil(this.n / b);
        if (hf9Var.getChildCount() != 0) {
            int measuredHeight = hf9Var.getChildAt(0).getMeasuredHeight();
            View childAt = hf9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                return Utilities.i((((S / b) * measuredHeight) - childAt.getTop()) / ((ceil * measuredHeight) - (hf9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(hf9 hf9Var) {
        hu6 hu6Var;
        this.s = false;
        int childCount = hf9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = hf9Var.getChildAt(i);
            if (childAt instanceof xf8) {
                xf8 xf8Var = (xf8) childAt;
                if (xf8Var.s && (hu6Var = xf8Var.I) != null) {
                    hu6Var.j(xf8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.s = true;
    }

    public final re9 L() {
        xf8 xf8Var = new xf8(this.c, this.x.c);
        xf8Var.setFastScrollDelegate(new cf1(this, (byte) 18));
        xf8Var.setDelegate(new q11(this, xf8Var, (byte) 26));
        return new ig9(xf8Var);
    }

    public final hu6 M(int i) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q72.O():java.lang.Object[]");
    }

    @Override
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        q72 q72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == q72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i++;
        }
        if (z && this == q72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.K1.size();
            uw4 uw4Var = chatAttachAlertPhotoLayout.f1;
            if (uw4Var != null) {
                i += uw4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.Y0 && !chatAttachAlertPhotoLayout.a1) {
            this.f = true;
            i++;
        }
        if (this == q72Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    @Override
    public final int d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q72.d(int):int");
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (this == chatAttachAlertPhotoLayout.S) {
            n54 n54Var = chatAttachAlertPhotoLayout.T;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.f1 == null) || !chatAttachAlertPhotoLayout.H0) {
                i = 0;
            } else {
                i = 4;
            }
            n54Var.setVisibility(i);
        }
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        q72 q72Var = chatAttachAlertPhotoLayout.S;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((ww4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.v1);
                        return;
                    }
                    return;
                }
                sf8 sf8Var = (sf8) view;
                sf8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                if (!z6 || !chatAttachAlertPhotoLayout.a1 || i != 0) {
                    i3 = 1;
                }
                sf8Var.setType(i3);
                return;
            }
            ((rf8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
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
        xf8 xf8Var = (xf8) view;
        if (this == q72Var) {
            xf8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
        } else {
            if (chatAttachAlertPhotoLayout.L.o) {
                z = true;
            } else {
                z = false;
            }
            xf8Var.setIsVertical(z);
        }
        if (f32Var.Z1 == 0 && !f32Var.c2 && !f32Var.I0) {
            xf8Var.getCheckBox().setVisibility(0);
        } else {
            xf8Var.getCheckBox().setVisibility(8);
        }
        hu6 t0 = chatAttachAlertPhotoLayout.t0(i);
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
        if (f32Var != null && f32Var.o1) {
            z5 = true;
        } else {
            z5 = false;
        }
        xf8Var.e(t0, z2, z3, z4, z5);
        if ((f32Var.k1 instanceof kw1) && f32Var.X2) {
            xf8Var.c(ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            xf8Var.c(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && t0.b) {
            xf8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.J0 && !t0.b) {
            xf8Var.setAlpha(0.3f);
        } else {
            xf8Var.setAlpha(1.0f);
        }
        xf8Var.setUnderColor(f32Var.f4);
        xf8Var.getImageView().setTag(Integer.valueOf(i));
        xf8Var.setTag(Integer.valueOf(i));
        int N = N(i);
        if (this == q72Var && (N == 0 || N == chatAttachAlertPhotoLayout.Y0 - 1)) {
            xf8Var.setOutlineProvider(this.w);
            xf8Var.setClipToOutline(true);
            xf8Var.invalidateOutline();
            return;
        }
        xf8Var.setClipToOutline(false);
        xf8Var.setOutlineProvider(null);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        iwb iwbVar = chatAttachAlertPhotoLayout.c;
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
                                    int i2 = nwb.aa;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    lxb.s(imageView, i2, iwbVar, mode);
                                    frameLayout.addView(imageView, k1f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    lxb.s(imageView2, nwb.ba, iwbVar, mode);
                                    frameLayout.addView(imageView2, k1f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    lxb.X(textView, nwb.ca, iwbVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, k1f.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = bm.M(80.0f);
                                    return new ig9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                frameLayout2.setLayoutParams(new uf9(-1, bm.M(56.0f)));
                                l61 l61Var = new l61(iwbVar, context, true);
                                l61Var.setUseWrapContent(true);
                                l61Var.f();
                                l61Var.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new wo2(2131230930, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) kh6.M0(2131750435, null));
                                l61Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(l61Var, k1f.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new ig9(frameLayout2);
                            }
                            ww4 ww4Var = new ww4(context, f32Var.N2);
                            ww4Var.setLayoutParams(new uf9(-1, bm.M(400.0f)));
                            ww4Var.setGravity(17);
                            ww4Var.isClickable();
                            ww4Var.b.setOnClickListener(new kh3(new o62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 22));
                            ww4Var.a.setOnClickListener(new kh3(new o62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 23));
                            ww4Var.c.setOnClickListener(new tg3(ww4Var, new sg2(this, (byte) 18), (byte) 18));
                            return new ig9(ww4Var);
                        }
                        return new ig9(new View(context));
                    }
                    f32Var.getClass();
                    return new ig9(new p72(this, context));
                }
                return new ig9(new wb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = bm.M(0.0f);
            return new ig9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            re9 re9Var = (re9) arrayList.get(0);
            arrayList.remove(0);
            return re9Var;
        }
        return L();
    }

    @Override
    public final void y(ig9 ig9Var) {
        if (ig9Var.a instanceof rf8) {
            this.x.f0.j();
        }
    }
}
