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
public final class h72 extends bd9 {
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

    public h72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.x = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override
    public final boolean E(td9 td9Var) {
        kw4 kw4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.K1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if ((!isEmpty || ((kw4Var = chatAttachAlertPhotoLayout.f1) != null && kw4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        ws6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
                if (!arrayList.isEmpty()) {
                    M = (ws6) arrayList.get(0);
                } else {
                    kw4 kw4Var = chatAttachAlertPhotoLayout.f1;
                    if (kw4Var != null) {
                        nw4[] nw4VarArr = kw4Var.e;
                        if (nw4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.O1.C(nw4VarArr[0]);
                        }
                    }
                }
            } else {
                kw4 kw4Var2 = chatAttachAlertPhotoLayout.f1;
                if (kw4Var2 != null) {
                    nw4[] nw4VarArr2 = kw4Var2.e;
                    if (nw4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.O1.C(nw4VarArr2[nw4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (M != null) {
            long j = M.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return ag6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(td9 td9Var, float f, int[] iArr) {
        int measuredHeight;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.Y0) * measuredHeight)) - (td9Var.getMeasuredHeight() - N0)) * f;
        float measuredHeight2 = td9Var.getChildAt(0).getMeasuredHeight();
        iArr[0] = ((int) (ceil / measuredHeight2)) * chatAttachAlertPhotoLayout.Y0;
        int paddingTop = td9Var.getPaddingTop() + ((int) (ceil % measuredHeight2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(td9 td9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        byte b = chatAttachAlertPhotoLayout.Y0;
        int ceil = (int) Math.ceil(this.n / b);
        if (td9Var.getChildCount() != 0) {
            int measuredHeight = td9Var.getChildAt(0).getMeasuredHeight();
            View childAt = td9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                return Utilities.i((((S / b) * measuredHeight) - childAt.getTop()) / ((ceil * measuredHeight) - (td9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(td9 td9Var) {
        ws6 ws6Var;
        this.s = false;
        int childCount = td9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = td9Var.getChildAt(i);
            if (childAt instanceof le8) {
                le8 le8Var = (le8) childAt;
                if (le8Var.s && (ws6Var = le8Var.I) != null) {
                    ws6Var.j(le8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.s = true;
    }

    public final dd9 L() {
        le8 le8Var = new le8(this.c, this.x.c);
        le8Var.setFastScrollDelegate(new se1(this, (byte) 18));
        le8Var.setDelegate(new g11(this, le8Var, (byte) 26));
        return new ue9(le8Var);
    }

    public final ws6 M(int i) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h72.O():java.lang.Object[]");
    }

    @Override
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        h72 h72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == h72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i++;
        }
        if (z && this == h72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.K1.size();
            kw4 kw4Var = chatAttachAlertPhotoLayout.f1;
            if (kw4Var != null) {
                i += kw4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.Y0 && !chatAttachAlertPhotoLayout.a1) {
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
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        h72 h72Var = chatAttachAlertPhotoLayout.S;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((mw4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.v1);
                        return;
                    }
                    return;
                }
                ge8 ge8Var = (ge8) view;
                ge8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                if (!z6 || !chatAttachAlertPhotoLayout.a1 || i != 0) {
                    i3 = 1;
                }
                ge8Var.setType(i3);
                return;
            }
            ((fe8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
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
        le8 le8Var = (le8) view;
        if (this == h72Var) {
            le8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
        } else {
            if (chatAttachAlertPhotoLayout.L.o) {
                z = true;
            } else {
                z = false;
            }
            le8Var.setIsVertical(z);
        }
        if (w22Var.Z1 == 0 && !w22Var.c2 && !w22Var.I0) {
            le8Var.getCheckBox().setVisibility(0);
        } else {
            le8Var.getCheckBox().setVisibility(8);
        }
        ws6 t0 = chatAttachAlertPhotoLayout.t0(i);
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
        if (w22Var != null && w22Var.o1) {
            z5 = true;
        } else {
            z5 = false;
        }
        le8Var.e(t0, z2, z3, z4, z5);
        if ((w22Var.k1 instanceof bw1) && w22Var.X2) {
            le8Var.c(ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            le8Var.c(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && t0.b) {
            le8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.J0 && !t0.b) {
            le8Var.setAlpha(0.3f);
        } else {
            le8Var.setAlpha(1.0f);
        }
        le8Var.setUnderColor(w22Var.f4);
        le8Var.getImageView().setTag(Integer.valueOf(i));
        le8Var.setTag(Integer.valueOf(i));
        int N = N(i);
        if (this == h72Var && (N == 0 || N == chatAttachAlertPhotoLayout.Y0 - 1)) {
            le8Var.setOutlineProvider(this.w);
            le8Var.setClipToOutline(true);
            le8Var.invalidateOutline();
            return;
        }
        le8Var.setClipToOutline(false);
        le8Var.setOutlineProvider(null);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        hvb hvbVar = chatAttachAlertPhotoLayout.c;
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
                                    int i2 = lvb.aa;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    jwb.s(imageView, i2, hvbVar, mode);
                                    frameLayout.addView(imageView, j0f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    jwb.s(imageView2, lvb.ba, hvbVar, mode);
                                    frameLayout.addView(imageView2, j0f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    jwb.X(textView, lvb.ca, hvbVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, j0f.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = pl.M(80.0f);
                                    return new ue9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                frameLayout2.setLayoutParams(new ge9(-1, pl.M(56.0f)));
                                b61 b61Var = new b61(hvbVar, context, true);
                                b61Var.setUseWrapContent(true);
                                b61Var.f();
                                b61Var.setPadding(pl.M(28.0f), 0, pl.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new no2(2131230930, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ag6.M0(2131750434, null));
                                b61Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(b61Var, j0f.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new ue9(frameLayout2);
                            }
                            mw4 mw4Var = new mw4(context, w22Var.N2);
                            mw4Var.setLayoutParams(new ge9(-1, pl.M(400.0f)));
                            mw4Var.setGravity(17);
                            mw4Var.isClickable();
                            mw4Var.b.setOnClickListener(new kj3(new f62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 21));
                            mw4Var.a.setOnClickListener(new kj3(new f62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 22));
                            mw4Var.c.setOnClickListener(new ig3(mw4Var, new jg2(this, (byte) 18), (byte) 18));
                            return new ue9(mw4Var);
                        }
                        return new ue9(new View(context));
                    }
                    w22Var.getClass();
                    return new ue9(new g72(this, context));
                }
                return new ue9(new tb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = pl.M(0.0f);
            return new ue9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            dd9 dd9Var = (dd9) arrayList.get(0);
            arrayList.remove(0);
            return dd9Var;
        }
        return L();
    }

    @Override
    public final void y(ue9 ue9Var) {
        if (ue9Var.a instanceof fe8) {
            this.x.f0.j();
        }
    }
}
