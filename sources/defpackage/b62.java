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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class b62 extends z99 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList h = new ArrayList(8);
    public int n;
    public int r;
    public boolean s;
    public final ChatAttachAlertPhotoLayout w;

    public b62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.w = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override
    public final boolean E(ra9 ra9Var) {
        lu4 lu4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.y1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        if ((!isEmpty || ((lu4Var = chatAttachAlertPhotoLayout.U0) != null && lu4Var.e.length > 0)) && chatAttachAlertPhotoLayout.b.L1 && b() > 30) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        uq6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.y1;
                if (!arrayList.isEmpty()) {
                    M = (uq6) arrayList.get(0);
                } else {
                    lu4 lu4Var = chatAttachAlertPhotoLayout.U0;
                    if (lu4Var != null) {
                        ou4[] ou4VarArr = lu4Var.e;
                        if (ou4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.C1.M(ou4VarArr[0]);
                        }
                    }
                }
            } else {
                lu4 lu4Var2 = chatAttachAlertPhotoLayout.U0;
                if (lu4Var2 != null) {
                    ou4[] ou4VarArr2 = lu4Var2.e;
                    if (ou4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.C1.M(ou4VarArr2[ou4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (M != null) {
            long j = M.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return xd6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int measuredHeight = ra9Var.getChildAt(0).getMeasuredHeight();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.N0) * measuredHeight)) - (ra9Var.getMeasuredHeight() - currentActionBarHeight)) * f;
        float f2 = measuredHeight;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.N0;
        int paddingTop = ra9Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * currentActionBarHeight));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + currentActionBarHeight;
        }
    }

    @Override
    public final float H(ra9 ra9Var) {
        byte b = this.w.N0;
        int ceil = (int) Math.ceil(this.n / b);
        if (ra9Var.getChildCount() != 0) {
            int measuredHeight = ra9Var.getChildAt(0).getMeasuredHeight();
            View childAt = ra9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                return Utilities.i((((S / b) * measuredHeight) - childAt.getTop()) / ((ceil * measuredHeight) - (ra9Var.getMeasuredHeight() - a.getCurrentActionBarHeight())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(ra9 ra9Var) {
        uq6 uq6Var;
        this.s = false;
        int childCount = ra9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ra9Var.getChildAt(i);
            if (childAt instanceof ib8) {
                ib8 ib8Var = (ib8) childAt;
                if (ib8Var.s && (uq6Var = ib8Var.I) != null) {
                    uq6Var.j(ib8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.s = true;
    }

    public final ba9 L() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        ib8 ib8Var = new ib8(this.c, chatAttachAlertPhotoLayout.a);
        if (this == chatAttachAlertPhotoLayout.H) {
            ib8Var.setOutlineProvider(new dl0(this, (byte) 5));
            ib8Var.setClipToOutline(true);
        }
        ib8Var.setFastScrollDelegate(new ce1(this, (byte) 17));
        ib8Var.setDelegate(new i01(this, ib8Var, (byte) 26));
        return new ub9(ib8Var);
    }

    public final uq6 M(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        if (z && i > chatAttachAlertPhotoLayout.N0) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.x1;
        return chatAttachAlertPhotoLayout.e0(i);
    }

    public final java.lang.Object[] N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b62.N():java.lang.Object[]");
    }

    @Override
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        b62 b62Var = chatAttachAlertPhotoLayout.H;
        if (!chatAttachAlertPhotoLayout.w0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.Q0;
        if (z && this == b62Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.l1) {
            i++;
        }
        if (z && this == b62Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.y1.size();
            lu4 lu4Var = chatAttachAlertPhotoLayout.U0;
            if (lu4Var != null) {
                i += lu4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.N0 && !chatAttachAlertPhotoLayout.P0) {
            this.f = true;
            i++;
        }
        if (this == b62Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    @Override
    public final int d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b62.d(int):int");
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        if (this == chatAttachAlertPhotoLayout.H) {
            n34 n34Var = chatAttachAlertPhotoLayout.I;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.Q0 && chatAttachAlertPhotoLayout.U0 == null) || !chatAttachAlertPhotoLayout.w0) {
                i = 0;
            } else {
                i = 4;
            }
            n34Var.setVisibility(i);
        }
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((nu4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.l1);
                        return;
                    }
                    return;
                }
                db8 db8Var = (db8) view;
                db8Var.setItemSize(chatAttachAlertPhotoLayout.L0);
                if (!z6 || !chatAttachAlertPhotoLayout.P0 || i != 0) {
                    i3 = 1;
                }
                db8Var.setType(i3);
                return;
            }
            ((cb8) view).setItemSize(chatAttachAlertPhotoLayout.L0);
            return;
        }
        if (this.f && i > chatAttachAlertPhotoLayout.N0) {
            i--;
        }
        if (z6 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            i--;
        }
        if (chatAttachAlertPhotoLayout.l1) {
            i--;
        }
        ib8 ib8Var = (ib8) view;
        if (this == chatAttachAlertPhotoLayout.H) {
            ib8Var.setItemSize(chatAttachAlertPhotoLayout.L0);
        } else {
            if (chatAttachAlertPhotoLayout.s.o) {
                z = true;
            } else {
                z = false;
            }
            ib8Var.setIsVertical(z);
        }
        if (s12Var.N2 == 0 && !s12Var.Q2 && !s12Var.B1) {
            ib8Var.getCheckBox().setVisibility(0);
        } else {
            ib8Var.getCheckBox().setVisibility(8);
        }
        uq6 e0 = chatAttachAlertPhotoLayout.e0(i);
        if (e0 == null) {
            return;
        }
        int i4 = e0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
        if (hashMap.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z6 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i == b() - 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (s12Var != null && s12Var.c2) {
            z5 = true;
        } else {
            z5 = false;
        }
        ib8Var.d(e0, z2, z3, z4, z5);
        if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
            ib8Var.b(ChatAttachAlertPhotoLayout.A1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            ib8Var.b(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.x0 && e0.b) {
            ib8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.y0 && !e0.b) {
            ib8Var.setAlpha(0.3f);
        } else {
            ib8Var.setAlpha(1.0f);
        }
        ib8Var.getImageView().setTag(Integer.valueOf(i));
        ib8Var.setTag(Integer.valueOf(i));
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        trb trbVar = chatAttachAlertPhotoLayout.a;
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
                                    int i2 = xrb.aa;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    vsb.s(imageView, i2, trbVar, mode);
                                    frameLayout.addView(imageView, rwe.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    vsb.s(imageView2, xrb.ba, trbVar, mode);
                                    frameLayout.addView(imageView2, rwe.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    vsb.X(textView, xrb.ca, trbVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, rwe.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = hl.M(80.0f);
                                    return new ub9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                frameLayout2.setLayoutParams(new gb9(-1, hl.M(56.0f)));
                                d51 d51Var = new d51(trbVar, context, true);
                                d51Var.setUseWrapContent(true);
                                d51Var.f();
                                d51Var.setPadding(hl.M(28.0f), 0, hl.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new gn2(2131230930, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) xd6.M0(2131750434, null));
                                d51Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(d51Var, rwe.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new ub9(frameLayout2);
                            }
                            nu4 nu4Var = new nu4(context, s12Var.G3);
                            nu4Var.setLayoutParams(new gb9(-1, hl.M(400.0f)));
                            nu4Var.setGravity(17);
                            nu4Var.isClickable();
                            nu4Var.b.setOnClickListener(new yh3(new e52(chatAttachAlertPhotoLayout, (byte) 6), (byte) 21));
                            nu4Var.a.setOnClickListener(new yh3(new e52(chatAttachAlertPhotoLayout, (byte) 7), (byte) 22));
                            nu4Var.c.setOnClickListener(new ve3(nu4Var, new df2(this, (byte) 18), (byte) 17));
                            return new ub9(nu4Var);
                        }
                        return new ub9(new View(context));
                    }
                    s12Var.getClass();
                    return new ub9(new a62(this, context));
                }
                return new ub9(new tb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = hl.M(0.0f);
            return new ub9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            ba9 ba9Var = (ba9) arrayList.get(0);
            arrayList.remove(0);
            return ba9Var;
        }
        return L();
    }

    @Override
    public final void y(ub9 ub9Var) {
        if (ub9Var.a instanceof cb8) {
            this.w.R.i();
        }
    }
}
