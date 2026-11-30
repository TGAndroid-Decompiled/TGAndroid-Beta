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
public final class a62 extends t89 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList h = new ArrayList(8);
    public int n;
    public int r;
    public boolean s;
    public final ChatAttachAlertPhotoLayout w;

    public a62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.w = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override
    public final boolean E(l99 l99Var) {
        hp6 hp6Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.u1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        if ((!isEmpty || ((hp6Var = chatAttachAlertPhotoLayout.U0) != null && !hp6Var.e.isEmpty())) && chatAttachAlertPhotoLayout.b.L1 && b() > 30) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        rp6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.u1;
                if (!arrayList.isEmpty()) {
                    M = (rp6) arrayList.get(0);
                } else {
                    hp6 hp6Var = chatAttachAlertPhotoLayout.U0;
                    if (hp6Var != null) {
                        M = (rp6) hp6Var.e.get(0);
                    }
                }
            } else if (!chatAttachAlertPhotoLayout.U0.e.isEmpty()) {
                M = (rp6) b00.g(1, chatAttachAlertPhotoLayout.U0.e);
            }
        }
        if (M != null) {
            long j = M.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return sc6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(l99 l99Var, float f, int[] iArr) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int measuredHeight = l99Var.getChildAt(0).getMeasuredHeight();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.N0) * measuredHeight)) - (l99Var.getMeasuredHeight() - currentActionBarHeight)) * f;
        float f2 = measuredHeight;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.N0;
        int paddingTop = l99Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * currentActionBarHeight));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + currentActionBarHeight;
        }
    }

    @Override
    public final float H(l99 l99Var) {
        byte b = this.w.N0;
        int ceil = (int) Math.ceil(this.n / b);
        if (l99Var.getChildCount() != 0) {
            int measuredHeight = l99Var.getChildAt(0).getMeasuredHeight();
            View childAt = l99Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                return Utilities.i((((S / b) * measuredHeight) - childAt.getTop()) / ((ceil * measuredHeight) - (l99Var.getMeasuredHeight() - a.getCurrentActionBarHeight())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(l99 l99Var) {
        rp6 rp6Var;
        this.s = false;
        int childCount = l99Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = l99Var.getChildAt(i);
            if (childAt instanceof ba8) {
                ba8 ba8Var = (ba8) childAt;
                if (ba8Var.s && (rp6Var = ba8Var.I) != null) {
                    rp6Var.k(ba8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.s = true;
    }

    public final v89 L() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        ba8 ba8Var = new ba8(this.c, chatAttachAlertPhotoLayout.a);
        if (this == chatAttachAlertPhotoLayout.H) {
            ba8Var.setOutlineProvider(new dl0(this, (byte) 5));
            ba8Var.setClipToOutline(true);
        }
        ba8Var.setFastScrollDelegate(new td1(this, (byte) 18));
        ba8Var.setDelegate(new i01(this, ba8Var, (byte) 26));
        return new na9(ba8Var);
    }

    public final rp6 M(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        if (z && i > chatAttachAlertPhotoLayout.N0) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.t1;
        return chatAttachAlertPhotoLayout.c0(i);
    }

    @Override
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        a62 a62Var = chatAttachAlertPhotoLayout.H;
        if (!chatAttachAlertPhotoLayout.w0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.Q0;
        if (z && this == a62Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.h1) {
            i++;
        }
        if (z && this == a62Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.u1.size();
            hp6 hp6Var = chatAttachAlertPhotoLayout.U0;
            if (hp6Var != null) {
                i += hp6Var.e.size();
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.N0 && !chatAttachAlertPhotoLayout.P0) {
            this.f = true;
            i++;
        }
        if (this == a62Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    @Override
    public final int d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a62.d(int):int");
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        if (this == chatAttachAlertPhotoLayout.H) {
            k34 k34Var = chatAttachAlertPhotoLayout.I;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.Q0 && chatAttachAlertPhotoLayout.U0 == null) || !chatAttachAlertPhotoLayout.w0) {
                i = 0;
            } else {
                i = 4;
            }
            k34Var.setVisibility(i);
        }
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        int i2 = na9Var.f;
        View view = na9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((gu4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.h1);
                        return;
                    }
                    return;
                }
                w98 w98Var = (w98) view;
                w98Var.setItemSize(chatAttachAlertPhotoLayout.L0);
                if (!z6 || !chatAttachAlertPhotoLayout.P0 || i != 0) {
                    i3 = 1;
                }
                w98Var.setType(i3);
                return;
            }
            ((v98) view).setItemSize(chatAttachAlertPhotoLayout.L0);
            return;
        }
        if (this.f && i > chatAttachAlertPhotoLayout.N0) {
            i--;
        }
        if (z6 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            i--;
        }
        if (chatAttachAlertPhotoLayout.h1) {
            i--;
        }
        ba8 ba8Var = (ba8) view;
        if (this == chatAttachAlertPhotoLayout.H) {
            ba8Var.setItemSize(chatAttachAlertPhotoLayout.L0);
        } else {
            if (chatAttachAlertPhotoLayout.s.o) {
                z = true;
            } else {
                z = false;
            }
            ba8Var.setIsVertical(z);
        }
        if (s12Var.N2 == 0 && !s12Var.Q2 && !s12Var.B1) {
            ba8Var.getCheckBox().setVisibility(0);
        } else {
            ba8Var.getCheckBox().setVisibility(8);
        }
        rp6 c0 = chatAttachAlertPhotoLayout.c0(i);
        if (c0 == null) {
            return;
        }
        int i4 = c0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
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
        ba8Var.d(c0, z2, z3, z4, z5);
        if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
            ba8Var.b(ChatAttachAlertPhotoLayout.w1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            ba8Var.b(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.x0 && c0.b) {
            ba8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.y0 && !c0.b) {
            ba8Var.setAlpha(0.3f);
        } else {
            ba8Var.setAlpha(1.0f);
        }
        ba8Var.getImageView().setTag(Integer.valueOf(i));
        ba8Var.setTag(Integer.valueOf(i));
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        kqb kqbVar = chatAttachAlertPhotoLayout.a;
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
                                    int i2 = pqb.aa;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    nrb.s(imageView, i2, kqbVar, mode);
                                    frameLayout.addView(imageView, que.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    nrb.s(imageView2, pqb.ba, kqbVar, mode);
                                    frameLayout.addView(imageView2, que.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    nrb.X(textView, pqb.ca, kqbVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, que.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = gl.M(80.0f);
                                    return new na9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                frameLayout2.setLayoutParams(new z99(-1, gl.M(56.0f)));
                                d51 d51Var = new d51(kqbVar, context, true);
                                d51Var.setUseWrapContent(true);
                                d51Var.f();
                                d51Var.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new fn2(2131230930, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) sc6.M0(2131750434, null));
                                d51Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(d51Var, que.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new na9(frameLayout2);
                            }
                            gu4 gu4Var = new gu4(context, s12Var.G3);
                            gu4Var.setLayoutParams(new z99(-1, gl.M(400.0f)));
                            gu4Var.setGravity(17);
                            gu4Var.isClickable();
                            gu4Var.b.setOnClickListener(new vh3(new e52(chatAttachAlertPhotoLayout, (byte) 5), (byte) 21));
                            gu4Var.a.setOnClickListener(new vh3(new e52(chatAttachAlertPhotoLayout, (byte) 6), (byte) 22));
                            gu4Var.c.setOnClickListener(new se3(gu4Var, new cf2(this, (byte) 18), (byte) 17));
                            return new na9(gu4Var);
                        }
                        return new na9(new View(context));
                    }
                    s12Var.getClass();
                    return new na9(new z52(this, context));
                }
                return new na9(new sb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = gl.M(0.0f);
            return new na9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            v89 v89Var = (v89) arrayList.get(0);
            arrayList.remove(0);
            return v89Var;
        }
        return L();
    }

    @Override
    public final void y(na9 na9Var) {
        if (na9Var.a instanceof v98) {
            this.w.R.i();
        }
    }
}
