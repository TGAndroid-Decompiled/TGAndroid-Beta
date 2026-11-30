package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class l4c extends FrameLayout implements hq7 {
    public static final int r0 = 0;
    public final FrameLayout E;
    public final View F;
    public final View G;
    public int H;
    public int I;
    public int J;
    public ValueAnimator K;
    public long L;
    public String M;
    public final ArrayList N;
    public int O;
    public a4c P;
    public o2c Q;
    public boolean R;
    public final nsb S;
    public final ox0 T;
    public final ArrayList U;
    public long V;
    public Boolean W;
    public final int a;
    public float a0;
    public final long b;
    public ValueAnimator b0;
    public final boolean c;
    public boolean c0;
    public final boolean d;
    public float d0;
    public final trb e;
    public float e0;
    public final es1 f;
    public boolean f0;
    public boolean g0;
    public final xu8 h;
    public float h0;
    public VelocityTracker i0;
    public boolean j0;
    public ValueAnimator k0;
    public final TextPaint l0;
    public final HashMap m0;
    public final ImageView n;
    public final TextPaint n0;
    public final TextPaint o0;
    public final TextPaint p0;
    public final TextPaint q0;
    public final ra9 r;
    public final g4c s;
    public final EditText w;
    public final Paint x;
    public float y;

    public l4c(Activity activity, int i, long j, trb trbVar, final es1 es1Var) {
        super(activity);
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        String str;
        String M0;
        TLRPC.Chat chat;
        TLRPC.User user;
        this.x = new Paint();
        this.H = -1;
        this.J = hl.M(288.0f);
        this.M = "";
        this.N = new ArrayList();
        this.U = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(hl.M(13.0f));
        textPaint.setTypeface(hl.o());
        this.m0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.n0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.o0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.p0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.q0 = textPaint5;
        textPaint2.setTextSize(hl.M(16.0f));
        textPaint2.setTypeface(hl.o());
        textPaint3.setTextSize(hl.M(13.0f));
        textPaint4.setTextSize(hl.M(15.0f));
        jl9.o(textPaint5, hl.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = trbVar;
        this.f = es1Var;
        TLRPC.Chat M02 = ef7.s1(i).M0(Long.valueOf(-j));
        boolean p0 = gd2.p0(M02);
        this.c = p0;
        if (j == wec.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        xu8 xu8Var = new xu8(activity, (byte) 19);
        this.h = xu8Var;
        xu8Var.setElevation(hl.M(9.0f));
        xu8Var.setOutlineProvider(new yi((byte) 19));
        xu8Var.setClipToOutline(true);
        xu8Var.setOnTouchListener(new tub((byte) 2));
        addView(xu8Var, rwe.e(288, -1, 53));
        int i3 = hl.m;
        ef7 s1 = ef7.s1(i);
        de0 de0Var = new de0(activity);
        de0Var.setRoundRadius(hl.M(20.0f));
        rb0 rb0Var = new rb0((trb) null);
        if (z) {
            rb0Var.f(1);
            rb0Var.p = 0.75f;
            de0Var.setImageDrawable(rb0Var);
            String M03 = xd6.M0(2131745621, null);
            i2 = i3;
            M0 = xd6.G(s1.F1().j.size(), "Chats", new Object[0]);
            z2 = p0;
            z3 = z;
            str = M03;
        } else {
            i2 = i3;
            z2 = p0;
            z3 = z;
            if (p0) {
                if (M02 != null) {
                    chat = s1.M0(Long.valueOf(M02.linked_monoforum_id));
                } else {
                    chat = null;
                }
                chat = chat == null ? M02 : chat;
                if (chat == null) {
                    str = "";
                } else {
                    rb0Var.p(chat);
                    de0Var.g(chat, rb0Var);
                    str = chat.title;
                }
                M0 = xd6.M0(2131743630, null);
            } else if (M02 != null) {
                rb0Var.p(M02);
                de0Var.g(M02, rb0Var);
                str = M02.title;
                TLRPC.ChatFull N0 = s1.N0(M02.id);
                int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                if (i4 > 0) {
                    M0 = xd6.H(',', "Members", i4);
                } else {
                    M0 = xd6.M0(2131743643, null);
                }
            } else {
                TLRPC.User X1 = s1.X1(Long.valueOf(j));
                if (X1 == null) {
                    str = "";
                } else {
                    rb0Var.q(X1);
                    de0Var.g(X1, rb0Var);
                    str = jfc.r(X1);
                }
                M0 = xd6.M0(2131743643, null);
            }
        }
        ecb ecbVar = new ecb(activity);
        int i5 = xrb.G6;
        boolean z4 = z2;
        boolean z5 = z3;
        ecbVar.setBackground(xrb.Y(xrb.p1(0.06f, xrb.v0(i5, trbVar)), 24, 24));
        ecbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                es1 es1Var2 = es1Var;
                switch (b) {
                    case 0:
                        cv1 cv1Var = es1Var2.a;
                        cv1Var.n0.d();
                        if (cv1Var.b8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", cv1Var.getUserConfig().e());
                            cv1Var.presentFragment(new lo6(bundle, null));
                            return;
                        }
                        boolean p02 = gd2.p0(cv1Var.e);
                        TLRPC.Chat chat2 = cv1Var.e;
                        if (p02) {
                            cv1Var.presentFragment(ProfileActivity.P2(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            cv1Var.presentFragment(ProfileActivity.P2(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = cv1Var.f;
                            if (user2 != null) {
                                cv1Var.presentFragment(ProfileActivity.P2(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        cv1 cv1Var2 = es1Var2.a;
                        r7 r7Var = cv1Var2.j0;
                        if (r7Var != null && cv1Var2.n0 != null) {
                            r7Var.z();
                            o7 o7Var = r7Var.R;
                            if (o7Var != null) {
                                o7Var.L();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = cv1Var2.j0.getPopupLayout();
                            jw5 L = jw5.L(cv1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof j8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof a8) {
                                        a8 a8Var = (a8) childAt;
                                        CharSequence text = a8Var.getTextView().getText();
                                        if (a8Var.getIconResId() == 0) {
                                            drawable = a8Var.getImageView().getDrawable();
                                        } else {
                                            drawable = null;
                                        }
                                        if ((a8Var.getTag() instanceof Integer) && ((Integer) a8Var.getTag()).intValue() == 29) {
                                            drawable2 = new p59(2131623944, hl.M(24.0f), hl.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        p7 p7Var = cv1Var2.t1;
                                        if (p7Var != null && a8Var == p7Var.j) {
                                            if (cv1Var2.getMessagesController().p2(cv1Var2.l6, cv1Var2.c(), null)) {
                                                L.b(a8Var.getIconResId(), text, new in1(cv1Var2, (byte) 8), false);
                                            } else {
                                                L.b(a8Var.getIconResId(), text, new lj1(cv1Var2, L, (byte) 10), false);
                                            }
                                        } else if (a8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) a8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(a8Var.getIconResId(), drawable3, text, null, xrb.F8, xrb.E8, new wl1(cv1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof p59) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.F;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof a8) {
                                                    a8 a8Var2 = (a8) childAt2;
                                                    if (a8Var2.getImageView() instanceof s59) {
                                                        s59 s59Var = (s59) a8Var2.getImageView();
                                                        s59Var.setAnimation((p59) drawable3);
                                                        s59Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(a8Var.getIconResId(), drawable2, text, null, xrb.F8, xrb.E8, new fv0(a8Var, (byte) 29));
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            L.Y(5);
                            L.d0(0.0f, -view.getHeight());
                            L.c0();
                            return;
                        }
                        return;
                }
            }
        });
        xu8Var.addView(ecbVar, rwe.f(48.0f, -1, 51, hl.M(6.0f), i2 - hl.M(1.0f), hl.M(52.0f), 0));
        ecbVar.addView(de0Var, rwe.f(40.0f, 40, 51, hl.M(6.0f), hl.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        int v0 = xrb.v0(i5, trbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(v0, mode));
        imageView.setBackground(xrb.f0(xrb.p1(0.06f, xrb.v0(i5, trbVar)), 1, -1));
        imageView.setContentDescription(xd6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                es1 es1Var2 = es1Var;
                switch (b) {
                    case 0:
                        cv1 cv1Var = es1Var2.a;
                        cv1Var.n0.d();
                        if (cv1Var.b8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", cv1Var.getUserConfig().e());
                            cv1Var.presentFragment(new lo6(bundle, null));
                            return;
                        }
                        boolean p02 = gd2.p0(cv1Var.e);
                        TLRPC.Chat chat2 = cv1Var.e;
                        if (p02) {
                            cv1Var.presentFragment(ProfileActivity.P2(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            cv1Var.presentFragment(ProfileActivity.P2(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = cv1Var.f;
                            if (user2 != null) {
                                cv1Var.presentFragment(ProfileActivity.P2(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        cv1 cv1Var2 = es1Var2.a;
                        r7 r7Var = cv1Var2.j0;
                        if (r7Var != null && cv1Var2.n0 != null) {
                            r7Var.z();
                            o7 o7Var = r7Var.R;
                            if (o7Var != null) {
                                o7Var.L();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = cv1Var2.j0.getPopupLayout();
                            jw5 L = jw5.L(cv1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof j8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof a8) {
                                        a8 a8Var = (a8) childAt;
                                        CharSequence text = a8Var.getTextView().getText();
                                        if (a8Var.getIconResId() == 0) {
                                            drawable = a8Var.getImageView().getDrawable();
                                        } else {
                                            drawable = null;
                                        }
                                        if ((a8Var.getTag() instanceof Integer) && ((Integer) a8Var.getTag()).intValue() == 29) {
                                            drawable2 = new p59(2131623944, hl.M(24.0f), hl.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        p7 p7Var = cv1Var2.t1;
                                        if (p7Var != null && a8Var == p7Var.j) {
                                            if (cv1Var2.getMessagesController().p2(cv1Var2.l6, cv1Var2.c(), null)) {
                                                L.b(a8Var.getIconResId(), text, new in1(cv1Var2, (byte) 8), false);
                                            } else {
                                                L.b(a8Var.getIconResId(), text, new lj1(cv1Var2, L, (byte) 10), false);
                                            }
                                        } else if (a8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) a8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(a8Var.getIconResId(), drawable3, text, null, xrb.F8, xrb.E8, new wl1(cv1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof p59) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.F;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof a8) {
                                                    a8 a8Var2 = (a8) childAt2;
                                                    if (a8Var2.getImageView() instanceof s59) {
                                                        s59 s59Var = (s59) a8Var2.getImageView();
                                                        s59Var.setAnimation((p59) drawable3);
                                                        s59Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(a8Var.getIconResId(), drawable2, text, null, xrb.F8, xrb.E8, new fv0(a8Var, (byte) 29));
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            L.Y(5);
                            L.d0(0.0f, -view.getHeight());
                            L.c0();
                            return;
                        }
                        return;
                }
            }
        });
        xu8Var.addView(imageView, rwe.f(40.0f, 40, 53, 0, hl.M(3.0f) + i2, hl.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(hl.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(xrb.v0(i5, trbVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        ecbVar.addView(textView, rwe.f(-2.0f, -1, 51, hl.M(58.0f), hl.M(7.0f), hl.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = xrb.y6;
        textView2.setTextColor(xrb.v0(i6, trbVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        ecbVar.addView(textView2, rwe.f(-2.0f, -1, 51, hl.M(58.0f), hl.M(26.0f), hl.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = hl.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new e4c(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232505);
        imageView2.setColorFilter(new PorterDuffColorFilter(xrb.v0(i6, trbVar), mode));
        frameLayout.addView(imageView2, rwe.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(xd6.M0(2131745556, null));
        editText.setHintTextColor(xrb.v0(i6, trbVar));
        editText.setTextColor(xrb.v0(i5, trbVar));
        editText.addTextChangedListener(new xj6(this, (byte) 20));
        frameLayout.addView(editText, rwe.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        xu8Var.addView(frameLayout, rwe.f(48.0f, -1, 51, hl.M(12.0f) - M, (hl.M(56.0f) + i2) - M, hl.M(8.0f) - M, 0));
        ra9 ra9Var = new ra9(activity, trbVar);
        this.r = ra9Var;
        ra9Var.setLayoutManager(new e76());
        ra9Var.setPadding(0, hl.M(4.0f), 0, hl.M(8.0f));
        ra9Var.setClipToPadding(false);
        ra9Var.setVerticalScrollBarEnabled(false);
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        v43 v43Var = v43.h;
        lc3Var.i = v43Var;
        lc3Var.n(350L);
        lc3Var.d = (short) 160;
        ra9Var.setItemAnimator(lc3Var);
        ra9Var.setSelectorRadius(hl.M(16.0f));
        ra9Var.setSelectorDrawableColor(xrb.p1(0.06f, xrb.v0(i5, trbVar)));
        g4c g4cVar = new g4c(this);
        this.s = g4cVar;
        ra9Var.setAdapter(g4cVar);
        ra9Var.setOnItemClickListener(new l0(this, es1Var, (byte) 22));
        ra9Var.setOnItemLongClickListener((ha9) new r0a(this, es1Var, (byte) 16));
        ra9Var.j(new f4c(this, i, j));
        xu8Var.addView(ra9Var, rwe.f(-1.0f, -1, 119, hl.M(8.0f), hl.M(100.0f) + i2, hl.M(8.0f), 0));
        nsb nsbVar = new nsb(activity, trbVar, (byte) 13);
        this.S = nsbVar;
        nsbVar.setLayoutManager(new e76(0, false));
        nsbVar.setPadding(hl.M(9.0f), 0, hl.M(9.0f), 0);
        nsbVar.setClipToPadding(false);
        nsbVar.setHorizontalScrollBarEnabled(false);
        nsbVar.setOverScrollMode(2);
        lc3 lc3Var2 = new lc3();
        lc3Var2.m = false;
        lc3Var2.C = false;
        lc3Var2.o(v43Var);
        lc3Var2.n(320L);
        nsbVar.setItemAnimator(lc3Var2);
        ox0 ox0Var = new ox0(this, (byte) 11);
        this.T = ox0Var;
        nsbVar.setAdapter(ox0Var);
        nsbVar.setOnItemClickListener(new h79(this, (byte) 26));
        nsbVar.setVisibility(8);
        xu8Var.addView(nsbVar, rwe.f(36.0f, -1, 51, 0, hl.M(100.0f) + i2, 0, 0));
        int i7 = xrb.d6;
        int v02 = xrb.v0(i7, trbVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v02, fn2.o(v02, 0)}));
        xu8Var.addView(view, rwe.f(hl.M(16.0f), -1, 51, 0, hl.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.G = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{v02, fn2.o(v02, 0)}));
        xu8Var.addView(view2, rwe.e(-1, 24, 87));
        this.F = view;
        o();
        if (j > 0) {
            user = ef7.s1(i).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        if (!z4 && !z5 && ((M02 != null && gd2.w(15, M02)) || jfc.x(user))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(hl.M(25.0f));
            gradientDrawable.setColor(fn2.o(v02, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(hl.M(2.0f));
            frameLayout2.setPadding(hl.M(3.0f), hl.M(3.0f), hl.M(3.0f), hl.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(hl.o());
            int i8 = xrb.Ji;
            textView3.setTextColor(xrb.v0(i8, trbVar));
            textView3.setText(xd6.M0(2131747997, null));
            textView3.setGravity(17);
            textView3.setPadding(hl.M(20.0f), 0, hl.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(hl.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231182).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(xrb.v0(i8, trbVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(xrb.b0(hl.M(22.0f), xrb.v0(xrb.Fi, trbVar)));
            c3f.a(textView3);
            textView3.setOnClickListener(new anb(this, es1Var, (byte) 3));
            frameLayout2.addView(textView3, rwe.c(44.0f, -2));
            xu8Var.addView(frameLayout2, rwe.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout2;
        }
        xu8Var.setBackgroundColor(xrb.v0(i7, trbVar));
        setProgress(0.0f);
    }

    private int getPanelWidth() {
        return this.J + this.I;
    }

    private void setTagsShown(boolean z) {
        float f;
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        ValueAnimator valueAnimator = this.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b0 = null;
        }
        float f2 = this.a0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.b0 = ofFloat;
        ofFloat.addUpdateListener(new y3c(this, (byte) 1));
        this.b0.addListener(new d4c(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(v43.h);
        this.b0.start();
    }

    public final void a(float f, float f2) {
        long j;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        float f3 = this.y;
        if (f3 == f) {
            setProgress(f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new y3c(this, (byte) 2));
        this.K.addListener(new d4c(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > hl.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.K.setDuration(j);
        this.K.setInterpolator(v43.h);
        this.K.start();
    }

    public final void b(float f) {
        nsb nsbVar = this.S;
        int childCount = nsbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = nsbVar.getChildAt(i);
            float S1 = hl.S1(0.6f, 1.0f, f);
            childAt.setScaleX(S1);
            childAt.setScaleY(S1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        a4c a4cVar = this.P;
        if (a4cVar != null) {
            hl.r(a4cVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        hl.u1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.t5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == lq7.h3) {
            if (this.d) {
                n();
            }
        } else if (i == lq7.l4) {
            hl.e0(this.r, new bm0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int p1 = xrb.p1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(p1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        es1 es1Var = this.f;
        if (es1Var != null && this.y > 0.0f) {
            es1Var.a.z6(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c0 = true;
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked != 1 && actionMasked != 3) {
            return dispatchTouchEvent;
        }
        int i = 0;
        this.c0 = false;
        if (this.y <= 0.0f) {
            i = 8;
        }
        setVisibility(i);
        return dispatchTouchEvent;
    }

    public final TLObject e(h4c h4cVar) {
        long n;
        ef7 s1 = ef7.s1(this.a);
        dx9 dx9Var = h4cVar.b;
        if (dx9Var != null) {
            n = dx9Var.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = h4cVar.a;
            if (tL_forumTopic != null && this.c) {
                n = ig3.n(tL_forumTopic.from_id);
            } else {
                return null;
            }
        }
        if (n >= 0) {
            return s1.X1(Long.valueOf(n));
        }
        return s1.M0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        ef7 s1 = ef7.s1(i);
        if (j == wec.h(i).e()) {
            return xd6.M0(2131748049, null);
        }
        if (j == 2666000) {
            return xd6.M0(2131754237, null);
        }
        if (j >= 0) {
            return jfc.r(s1.X1(Long.valueOf(j)));
        }
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        if (M0 != null) {
            return M0.title;
        }
        return "";
    }

    public final boolean g() {
        if (!this.d && !this.c && this.b < 0) {
            return true;
        }
        return false;
    }

    public int getContentWidth() {
        return this.J;
    }

    public float getProgress() {
        return this.y;
    }

    public final boolean h() {
        if (this.V == 0 && this.W == null) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        if (!this.d && !this.c) {
            if (!TextUtils.isEmpty(this.M) || h()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j() {
        if (this.P == null && this.O == 0 && !this.R && i()) {
            String str = this.M;
            long j = this.V;
            Boolean bool = this.W;
            p2c p2cVar = ef7.s1(this.a).h4;
            long j2 = -this.b;
            o2c o2cVar = this.Q;
            b4c b4cVar = new b4c(this, str, j, bool);
            p2cVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = p2cVar.getMessagesController().j1(-j2);
            Long l = null;
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            tL_messages_getForumTopics.q = str;
            if (j != 0) {
                l = Long.valueOf(j);
            }
            tL_messages_getForumTopics.icon_emoji_id = l;
            tL_messages_getForumTopics.closed = bool;
            if (o2cVar != null) {
                tL_messages_getForumTopics.offset_date = o2cVar.a;
                tL_messages_getForumTopics.offset_id = o2cVar.b;
                tL_messages_getForumTopics.offset_topic = o2cVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = p2cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new za7(p2cVar, j2, b4cVar, (byte) 19));
        }
    }

    public final boolean k(h4c h4cVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = h4cVar.a;
            if (tL_forumTopic != null) {
                long j = this.V;
                if (j == 0 || tL_forumTopic.icon_emoji_id == j) {
                    Boolean bool = this.W;
                    if (bool != null && tL_forumTopic.closed != bool.booleanValue()) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void l(boolean z) {
        long j;
        c();
        this.N.clear();
        this.Q = null;
        this.R = false;
        if (!i()) {
            return;
        }
        a4c a4cVar = new a4c(this, (byte) 0);
        this.P = a4cVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        hl.e3(a4cVar, j);
    }

    public final boolean m(h4c h4cVar) {
        String str;
        dx9 dx9Var = h4cVar.b;
        String str2 = "";
        if (dx9Var != null) {
            String f = f(dx9Var.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(h4cVar);
            if (e instanceof TLRPC.User) {
                str2 = jfc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = h4cVar.a;
                if (tL_forumTopic != null && (str = tL_forumTopic.title) != null) {
                    str2 = str;
                }
            }
        }
        return str2.toLowerCase().contains(this.M);
    }

    public final void n() {
        boolean z;
        float f;
        boolean z2;
        ArrayList l;
        boolean z3;
        String str;
        String str2;
        String str3;
        float f2;
        ArrayList arrayList;
        boolean z4;
        int visibility = getVisibility();
        g4c g4cVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && g4cVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = g4cVar.c;
        String str4 = g4cVar.d;
        l4c l4cVar = g4cVar.e;
        long j = l4cVar.b;
        int i = l4cVar.a;
        String str5 = l4cVar.M;
        boolean z5 = l4cVar.d;
        if (TextUtils.equals(str4, str5) && l4cVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        g4cVar.d = l4cVar.M;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            l = null;
        } else {
            f = 0.0f;
            z2 = z;
            l = ef7.s1(i).h4.l(-j);
        }
        if (!z5) {
            ox0 ox0Var = l4cVar.T;
            ArrayList arrayList4 = l4cVar.U;
            if (l4cVar.g()) {
                f2 = f;
                arrayList = (ArrayList) ef7.s1(i).h4.f.f(-j);
            } else {
                f2 = f;
                arrayList = null;
            }
            ArrayList arrayList5 = new ArrayList();
            z3 = z5;
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    long longValue = ((Long) obj).longValue();
                    if (longValue != 0) {
                        ArrayList arrayList6 = arrayList;
                        ?? obj2 = new Object();
                        obj2.a = longValue;
                        arrayList5.add(obj2);
                        arrayList = arrayList6;
                    }
                }
            }
            if (l4cVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && l4cVar.h()) {
                l4cVar.V = 0L;
                str = null;
                l4cVar.W = null;
                l4cVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && l4cVar.a0 > f2) {
                ja jaVar = new ja(arrayList7, arrayList5);
                z4 = true;
                g18.a(jaVar, true).c(ox0Var);
            } else {
                z4 = true;
                ox0Var.f();
            }
            l4cVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(l4cVar.M) && !l4cVar.h()) {
            arrayList2.add(new h4c(l4cVar));
        }
        if (z3) {
            ArrayList arrayList8 = ef7.s1(i).F1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                h4c h4cVar = new h4c(l4cVar);
                h4cVar.b = (dx9) obj4;
                if (!TextUtils.isEmpty(l4cVar.M) && !l4cVar.m(h4cVar)) {
                    TLObject e = l4cVar.e(h4cVar);
                    if (e instanceof TLRPC.User) {
                        str3 = jfc.p((TLRPC.User) e);
                    } else if (e instanceof TLRPC.Chat) {
                        str3 = gd2.K((TLRPC.Chat) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(l4cVar.M)) {
                    }
                }
                arrayList2.add(h4cVar);
            }
            g4cVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (l != null) {
                int size3 = l.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = l.get(i5);
                    i5++;
                    h4c h4cVar2 = new h4c(l4cVar);
                    h4cVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(l4cVar.M) && !l4cVar.m(h4cVar2)) {
                        TLObject e2 = l4cVar.e(h4cVar2);
                        if (e2 instanceof TLRPC.User) {
                            str2 = jfc.p((TLRPC.User) e2);
                        } else if (e2 instanceof TLRPC.Chat) {
                            str2 = gd2.K((TLRPC.Chat) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(l4cVar.M)) {
                        }
                    }
                    if (l4cVar.k(h4cVar2)) {
                        arrayList2.add(h4cVar2);
                        hashSet.add(Long.valueOf(h4cVar2.a()));
                    }
                }
            }
            if (l4cVar.i()) {
                ArrayList arrayList9 = l4cVar.N;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    h4c h4cVar3 = new h4c(l4cVar);
                    h4cVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (l4cVar.k(h4cVar3) && hashSet.add(Long.valueOf(h4cVar3.a()))) {
                        arrayList2.add(h4cVar3);
                    }
                }
            }
            g4cVar.E(arrayList3, z7);
        }
        this.r.post(new a4c(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 != null && (view = this.G) != null) {
            ra9 ra9Var = this.r;
            view2.setAlpha(Utilities.i(ra9Var.computeVerticalScrollOffset() / hl.M(16.0f), 1.0f, 0.0f));
            if (this.E != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((ra9Var.computeVerticalScrollRange() - ra9Var.computeVerticalScrollOffset()) - ra9Var.computeVerticalScrollExtent()) / hl.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        lq7.f(i).a(this, lq7.t5);
        lq7.f(i).a(this, 2);
        lq7.f(i).a(this, lq7.h3);
        lq7.e().a(this, lq7.l4);
        if (g()) {
            p2c p2cVar = ef7.s1(i).h4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = p2cVar.n;
            long j2 = -j;
            if (!p2cVar.getMessagesController().B2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - p2cVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = p2cVar.getMessagesController().j1(j2);
                tL_messages_getForumTopics.limit = 1;
                p2cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new jv2(p2cVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        lq7.f(i).n(this, lq7.t5);
        lq7.f(i).n(this, 2);
        lq7.f(i).n(this, lq7.h3);
        lq7.e().n(this, lq7.l4);
        c();
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
            this.f0 = false;
            this.g0 = true;
            this.h0 = this.y;
            VelocityTracker velocityTracker = this.i0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker obtain = VelocityTracker.obtain();
            this.i0 = obtain;
            obtain.addMovement(motionEvent);
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && this.g0) {
            VelocityTracker velocityTracker2 = this.i0;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            float x = motionEvent.getX() - this.d0;
            float y = motionEvent.getY() - this.e0;
            if (x > ViewConfiguration.get(getContext()).getScaledTouchSlop() && Math.abs(x) > Math.abs(y) * 1.5f) {
                this.f0 = true;
                this.d0 = motionEvent.getX();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        WeakHashMap weakHashMap = hlc.a;
        a7d a = alc.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.H) {
            this.H = i5;
            ra9 ra9Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = hl.M(8.0f) + i5;
                view.getLayoutParams().height = hl.M(64.0f) + i5;
                ra9Var.setPadding(0, hl.M(4.0f), 0, hl.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = hl.M(24.0f) + i5;
                ra9Var.setPadding(0, hl.M(4.0f), 0, hl.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        cv1 cv1Var;
        r7 n7;
        a aVar;
        WeakHashMap weakHashMap = hlc.a;
        a7d a = alc.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = hl.I0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.I;
        xu8 xu8Var = this.h;
        if (i3 != i5) {
            this.I = i3;
            xu8Var.getLayoutParams().width = getPanelWidth();
            xu8Var.setPadding(0, 0, i3, 0);
            xu8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        es1 es1Var = this.f;
        if (es1Var != null && (n7 = (cv1Var = es1Var.a).n7()) != null) {
            aVar = ((e) cv1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((n7.getWidth() / 2.0f) + (n7.getX() + ((View) n7.getParent()).getX()))) + hl.M(31.0f));
        }
        int max = Math.max(hl.M(200.0f), Math.min(hl.M(288.0f), (size - this.I) - i4));
        if (max != this.J) {
            this.J = max;
            xu8Var.getLayoutParams().width = getPanelWidth();
            xu8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4c.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCurrentTopic(long j) {
        this.L = j;
        this.s.f();
    }

    public void setMenuAvailable(boolean z) {
        int i;
        ImageView imageView = this.n;
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    public void setProgress(float f) {
        boolean z;
        int i = 0;
        if (this.y <= 0.0f && f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.y = Utilities.l(f);
        if (z && this.S != null) {
            ValueAnimator valueAnimator = this.k0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.j0 && this.b0 == null) {
                b(0.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.k0 = ofFloat;
                ofFloat.addUpdateListener(new y3c(this, (byte) 0));
                this.k0.addListener(new d4c(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(v43.h);
                this.k0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.c0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        es1 es1Var = this.f;
        if (es1Var != null) {
            es1Var.a.m1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= hl.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (!z) {
            hl.u1(this.w);
        }
    }
}
