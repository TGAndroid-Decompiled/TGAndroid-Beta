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
public final class n72 extends ge9 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public boolean s;
    public final ChatAttachAlertPhotoLayout x;
    public final ArrayList h = new ArrayList(8);
    public final lm0 w = new lm0(this, (byte) 5);

    public n72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.x = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override
    public final boolean E(ye9 ye9Var) {
        sw4 sw4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.K1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if ((!isEmpty || ((sw4Var = chatAttachAlertPhotoLayout.f1) != null && sw4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        vt6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
                if (!arrayList.isEmpty()) {
                    M = (vt6) arrayList.get(0);
                } else {
                    sw4 sw4Var = chatAttachAlertPhotoLayout.f1;
                    if (sw4Var != null) {
                        vw4[] vw4VarArr = sw4Var.e;
                        if (vw4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.O1.M(vw4VarArr[0]);
                        }
                    }
                }
            } else {
                sw4 sw4Var2 = chatAttachAlertPhotoLayout.f1;
                if (sw4Var2 != null) {
                    vw4[] vw4VarArr2 = sw4Var2.e;
                    if (vw4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.O1.M(vw4VarArr2[vw4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (M != null) {
            long j = M.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return jh6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        int measuredHeight;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.Y0) * measuredHeight)) - (ye9Var.getMeasuredHeight() - N0)) * f;
        float measuredHeight2 = ye9Var.getChildAt(0).getMeasuredHeight();
        iArr[0] = ((int) (ceil / measuredHeight2)) * chatAttachAlertPhotoLayout.Y0;
        int paddingTop = ye9Var.getPaddingTop() + ((int) (ceil % measuredHeight2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(ye9 ye9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        byte b = chatAttachAlertPhotoLayout.Y0;
        int ceil = (int) Math.ceil(this.n / b);
        if (ye9Var.getChildCount() != 0) {
            int measuredHeight = ye9Var.getChildAt(0).getMeasuredHeight();
            View childAt = ye9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                return Utilities.i((((S / b) * measuredHeight) - childAt.getTop()) / ((ceil * measuredHeight) - (ye9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(ye9 ye9Var) {
        vt6 vt6Var;
        this.s = false;
        int childCount = ye9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ye9Var.getChildAt(i);
            if (childAt instanceof of8) {
                of8 of8Var = (of8) childAt;
                if (of8Var.s && (vt6Var = of8Var.I) != null) {
                    vt6Var.j(of8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.s = true;
    }

    public final ie9 L() {
        of8 of8Var = new of8(this.c, this.x.c);
        of8Var.setFastScrollDelegate(new bf1(this, (byte) 18));
        of8Var.setDelegate(new q11(this, of8Var, (byte) 26));
        return new zf9(of8Var);
    }

    public final vt6 M(int i) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n72.O():java.lang.Object[]");
    }

    @Override
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == n72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i++;
        }
        if (z && this == n72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.K1.size();
            sw4 sw4Var = chatAttachAlertPhotoLayout.f1;
            if (sw4Var != null) {
                i += sw4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.Y0 && !chatAttachAlertPhotoLayout.a1) {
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
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (this == chatAttachAlertPhotoLayout.S) {
            l54 l54Var = chatAttachAlertPhotoLayout.T;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.f1 == null) || !chatAttachAlertPhotoLayout.H0) {
                i = 0;
            } else {
                i = 4;
            }
            l54Var.setVisibility(i);
        }
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((uw4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.v1);
                        return;
                    }
                    return;
                }
                jf8 jf8Var = (jf8) view;
                jf8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                if (!z6 || !chatAttachAlertPhotoLayout.a1 || i != 0) {
                    i3 = 1;
                }
                jf8Var.setType(i3);
                return;
            }
            ((if8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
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
        of8 of8Var = (of8) view;
        if (this == n72Var) {
            of8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
        } else {
            if (chatAttachAlertPhotoLayout.L.o) {
                z = true;
            } else {
                z = false;
            }
            of8Var.setIsVertical(z);
        }
        if (b32Var.Z1 == 0 && !b32Var.c2 && !b32Var.I0) {
            of8Var.getCheckBox().setVisibility(0);
        } else {
            of8Var.getCheckBox().setVisibility(8);
        }
        vt6 t0 = chatAttachAlertPhotoLayout.t0(i);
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
        if (b32Var != null && b32Var.o1) {
            z5 = true;
        } else {
            z5 = false;
        }
        of8Var.e(t0, z2, z3, z4, z5);
        if ((b32Var.k1 instanceof hw1) && b32Var.X2) {
            of8Var.c(ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            of8Var.c(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && t0.b) {
            of8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.J0 && !t0.b) {
            of8Var.setAlpha(0.3f);
        } else {
            of8Var.setAlpha(1.0f);
        }
        of8Var.setUnderColor(b32Var.f4);
        of8Var.getImageView().setTag(Integer.valueOf(i));
        of8Var.setTag(Integer.valueOf(i));
        int N = N(i);
        if (this == n72Var && (N == 0 || N == chatAttachAlertPhotoLayout.Y0 - 1)) {
            of8Var.setOutlineProvider(this.w);
            of8Var.setClipToOutline(true);
            of8Var.invalidateOutline();
            return;
        }
        of8Var.setClipToOutline(false);
        of8Var.setOutlineProvider(null);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        ewb ewbVar = chatAttachAlertPhotoLayout.c;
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
                                    int i2 = jwb.aa;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    hxb.s(imageView, i2, ewbVar, mode);
                                    frameLayout.addView(imageView, b1f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    hxb.s(imageView2, jwb.ba, ewbVar, mode);
                                    frameLayout.addView(imageView2, b1f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    hxb.X(textView, jwb.ca, ewbVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, b1f.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = am.M(80.0f);
                                    return new zf9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                frameLayout2.setLayoutParams(new lf9(-1, am.M(56.0f)));
                                l61 l61Var = new l61(ewbVar, context, true);
                                l61Var.setUseWrapContent(true);
                                l61Var.f();
                                l61Var.setPadding(am.M(28.0f), 0, am.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new wo2(2131230930, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) jh6.M0(2131750436, null));
                                l61Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(l61Var, b1f.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new zf9(frameLayout2);
                            }
                            uw4 uw4Var = new uw4(context, b32Var.N2);
                            uw4Var.setLayoutParams(new lf9(-1, am.M(400.0f)));
                            uw4Var.setGravity(17);
                            uw4Var.isClickable();
                            uw4Var.b.setOnClickListener(new jh3(new l62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 22));
                            uw4Var.a.setOnClickListener(new jh3(new l62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 23));
                            uw4Var.c.setOnClickListener(new sg3(uw4Var, new rg2(this, (byte) 18), (byte) 18));
                            return new zf9(uw4Var);
                        }
                        return new zf9(new View(context));
                    }
                    b32Var.getClass();
                    return new zf9(new m72(this, context));
                }
                return new zf9(new vb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = am.M(0.0f);
            return new zf9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            ie9 ie9Var = (ie9) arrayList.get(0);
            arrayList.remove(0);
            return ie9Var;
        }
        return L();
    }

    @Override
    public final void y(zf9 zf9Var) {
        if (zf9Var.a instanceof if8) {
            this.x.f0.j();
        }
    }
}
