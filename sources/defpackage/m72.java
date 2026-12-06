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
public final class m72 extends kd9 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public int n;
    public int r;
    public boolean s;
    public final ChatAttachAlertPhotoLayout x;
    public final ArrayList h = new ArrayList(8);
    public final fm0 w = new fm0(this, (byte) 5);

    public m72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.x = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override
    public final boolean E(ce9 ce9Var) {
        pw4 pw4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.K1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if ((!isEmpty || ((pw4Var = chatAttachAlertPhotoLayout.f1) != null && pw4Var.e.length > 0)) && chatAttachAlertPhotoLayout.d.S0 && b() > 30) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        ct6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
                if (!arrayList.isEmpty()) {
                    M = (ct6) arrayList.get(0);
                } else {
                    pw4 pw4Var = chatAttachAlertPhotoLayout.f1;
                    if (pw4Var != null) {
                        sw4[] sw4VarArr = pw4Var.e;
                        if (sw4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.O1.a(sw4VarArr[0]);
                        }
                    }
                }
            } else {
                pw4 pw4Var2 = chatAttachAlertPhotoLayout.f1;
                if (pw4Var2 != null) {
                    sw4[] sw4VarArr2 = pw4Var2.e;
                    if (sw4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.O1.a(sw4VarArr2[sw4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (M != null) {
            long j = M.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return fg6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        int measuredHeight;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        int N0 = chatAttachAlertPhotoLayout.d.N0();
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.Y0) * measuredHeight)) - (ce9Var.getMeasuredHeight() - N0)) * f;
        float measuredHeight2 = ce9Var.getChildAt(0).getMeasuredHeight();
        iArr[0] = ((int) (ceil / measuredHeight2)) * chatAttachAlertPhotoLayout.Y0;
        int paddingTop = ce9Var.getPaddingTop() + ((int) (ceil % measuredHeight2)) + ((int) ((1.0f - f) * N0));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + N0;
        }
    }

    @Override
    public final float H(ce9 ce9Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        byte b = chatAttachAlertPhotoLayout.Y0;
        int ceil = (int) Math.ceil(this.n / b);
        if (ce9Var.getChildCount() != 0) {
            int measuredHeight = ce9Var.getChildAt(0).getMeasuredHeight();
            View childAt = ce9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                return Utilities.i((((S / b) * measuredHeight) - childAt.getTop()) / ((ceil * measuredHeight) - (ce9Var.getMeasuredHeight() - chatAttachAlertPhotoLayout.d.N0())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(ce9 ce9Var) {
        ct6 ct6Var;
        this.s = false;
        int childCount = ce9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ce9Var.getChildAt(i);
            if (childAt instanceof se8) {
                se8 se8Var = (se8) childAt;
                if (se8Var.s && (ct6Var = se8Var.I) != null) {
                    ct6Var.j(se8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.s = true;
    }

    public final md9 L() {
        se8 se8Var = new se8(this.c, this.x.c);
        se8Var.setFastScrollDelegate(new gf1(this, (byte) 17));
        se8Var.setDelegate(new l11(this, se8Var, (byte) 26));
        return new ef9(se8Var);
    }

    public final ct6 M(int i) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m72.O():java.lang.Object[]");
    }

    @Override
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        m72 m72Var = chatAttachAlertPhotoLayout.S;
        if (!chatAttachAlertPhotoLayout.H0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.b1;
        if (z && this == m72Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.v1) {
            i++;
        }
        if (z && this == m72Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.K1.size();
            pw4 pw4Var = chatAttachAlertPhotoLayout.f1;
            if (pw4Var != null) {
                i += pw4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.Y0 && !chatAttachAlertPhotoLayout.a1) {
            this.f = true;
            i++;
        }
        if (this == m72Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    @Override
    public final int d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m72.d(int):int");
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        if (this == chatAttachAlertPhotoLayout.S) {
            j54 j54Var = chatAttachAlertPhotoLayout.T;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.b1 && chatAttachAlertPhotoLayout.f1 == null) || !chatAttachAlertPhotoLayout.H0) {
                i = 0;
            } else {
                i = 4;
            }
            j54Var.setVisibility(i);
        }
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        m72 m72Var = chatAttachAlertPhotoLayout.S;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((rw4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.v1);
                        return;
                    }
                    return;
                }
                ne8 ne8Var = (ne8) view;
                ne8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
                if (!z6 || !chatAttachAlertPhotoLayout.a1 || i != 0) {
                    i3 = 1;
                }
                ne8Var.setType(i3);
                return;
            }
            ((me8) view).setItemSize(chatAttachAlertPhotoLayout.W0);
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
        se8 se8Var = (se8) view;
        if (this == m72Var) {
            se8Var.setItemSize(chatAttachAlertPhotoLayout.W0);
        } else {
            if (chatAttachAlertPhotoLayout.L.o) {
                z = true;
            } else {
                z = false;
            }
            se8Var.setIsVertical(z);
        }
        if (b32Var.Z1 == 0 && !b32Var.c2 && !b32Var.I0) {
            se8Var.getCheckBox().setVisibility(0);
        } else {
            se8Var.getCheckBox().setVisibility(8);
        }
        ct6 t0 = chatAttachAlertPhotoLayout.t0(i);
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
        se8Var.e(t0, z2, z3, z4, z5);
        if ((b32Var.k1 instanceof gw1) && b32Var.X2) {
            se8Var.c(ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            se8Var.c(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.I0 && t0.b) {
            se8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.J0 && !t0.b) {
            se8Var.setAlpha(0.3f);
        } else {
            se8Var.setAlpha(1.0f);
        }
        se8Var.setUnderColor(b32Var.f4);
        se8Var.getImageView().setTag(Integer.valueOf(i));
        se8Var.setTag(Integer.valueOf(i));
        int N = N(i);
        if (this == m72Var && (N == 0 || N == chatAttachAlertPhotoLayout.Y0 - 1)) {
            se8Var.setOutlineProvider(this.w);
            se8Var.setClipToOutline(true);
            se8Var.invalidateOutline();
            return;
        }
        se8Var.setClipToOutline(false);
        se8Var.setOutlineProvider(null);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.x;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        nvb nvbVar = chatAttachAlertPhotoLayout.c;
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
                                    int i2 = svb.aa;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    qwb.s(imageView, i2, nvbVar, mode);
                                    frameLayout.addView(imageView, n0f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    qwb.s(imageView2, svb.ba, nvbVar, mode);
                                    frameLayout.addView(imageView2, n0f.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    qwb.X(textView, svb.ca, nvbVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, n0f.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = ul.M(80.0f);
                                    return new ef9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                frameLayout2.setLayoutParams(new qe9(-1, ul.M(56.0f)));
                                g61 g61Var = new g61(nvbVar, context, true);
                                g61Var.setUseWrapContent(true);
                                g61Var.f();
                                g61Var.setPadding(ul.M(28.0f), 0, ul.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new ro2(2131230930, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) fg6.M0(2131750435, null));
                                g61Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(g61Var, n0f.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new ef9(frameLayout2);
                            }
                            rw4 rw4Var = new rw4(context, b32Var.N2);
                            rw4Var.setLayoutParams(new qe9(-1, ul.M(400.0f)));
                            rw4Var.setGravity(17);
                            rw4Var.isClickable();
                            rw4Var.b.setOnClickListener(new qj3(new k62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 21));
                            rw4Var.a.setOnClickListener(new qj3(new k62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 22));
                            rw4Var.c.setOnClickListener(new og3(rw4Var, new og2(this, (byte) 18), (byte) 18));
                            return new ef9(rw4Var);
                        }
                        return new ef9(new View(context));
                    }
                    b32Var.getClass();
                    return new ef9(new l72(this, context));
                }
                return new ef9(new vb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = ul.M(0.0f);
            return new ef9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            md9 md9Var = (md9) arrayList.get(0);
            arrayList.remove(0);
            return md9Var;
        }
        return L();
    }

    @Override
    public final void y(ef9 ef9Var) {
        if (ef9Var.a instanceof me8) {
            this.x.f0.j();
        }
    }
}
