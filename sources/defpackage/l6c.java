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
public final class l6c extends FrameLayout implements as7 {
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
    public a6c P;
    public p4c Q;
    public boolean R;
    public final mub S;
    public final my0 T;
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
    public final stb e;
    public float e0;
    public final dt1 f;
    public boolean f0;
    public boolean g0;
    public final sw8 h;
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
    public final mc9 r;
    public final g6c s;
    public final EditText w;
    public final Paint x;
    public float y;

    public l6c(Activity activity, int i, long j, stb stbVar, final dt1 dt1Var) {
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
        this.J = pl.M(288.0f);
        this.M = "";
        this.N = new ArrayList();
        this.U = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(pl.M(13.0f));
        textPaint.setTypeface(pl.o());
        this.m0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.n0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.o0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.p0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.q0 = textPaint5;
        textPaint2.setTextSize(pl.M(16.0f));
        textPaint2.setTypeface(pl.o());
        textPaint3.setTextSize(pl.M(13.0f));
        textPaint4.setTextSize(pl.M(15.0f));
        ep9.o(textPaint5, pl.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = stbVar;
        this.f = dt1Var;
        TLRPC.Chat M02 = ah7.s1(i).M0(Long.valueOf(-j));
        boolean p0 = oe2.p0(M02);
        this.c = p0;
        if (j == ygc.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        sw8 sw8Var = new sw8(activity, (byte) 19);
        this.h = sw8Var;
        sw8Var.setElevation(pl.M(9.0f));
        sw8Var.setOutlineProvider(new gj((byte) 19));
        sw8Var.setClipToOutline(true);
        sw8Var.setOnTouchListener(new swb((byte) 2));
        addView(sw8Var, sye.e(288, -1, 53));
        int i3 = pl.m;
        ah7 s1 = ah7.s1(i);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setRoundRadius(pl.M(20.0f));
        pc0 pc0Var = new pc0((stb) null);
        if (z) {
            pc0Var.f(1);
            pc0Var.p = 0.75f;
            bf0Var.setImageDrawable(pc0Var);
            String M03 = qf6.M0(2131745614, null);
            i2 = i3;
            M0 = qf6.G(s1.F1().j.size(), "Chats", new Object[0]);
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
                    pc0Var.p(chat);
                    bf0Var.g(chat, pc0Var);
                    str = chat.title;
                }
                M0 = qf6.M0(2131743622, null);
            } else if (M02 != null) {
                pc0Var.p(M02);
                bf0Var.g(M02, pc0Var);
                str = M02.title;
                TLRPC.ChatFull N0 = s1.N0(M02.id);
                int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                if (i4 > 0) {
                    M0 = qf6.H(',', "Members", i4);
                } else {
                    M0 = qf6.M0(2131743635, null);
                }
            } else {
                TLRPC.User X1 = s1.X1(Long.valueOf(j));
                if (X1 == null) {
                    str = "";
                } else {
                    pc0Var.q(X1);
                    bf0Var.g(X1, pc0Var);
                    str = mhc.r(X1);
                }
                M0 = qf6.M0(2131743635, null);
            }
        }
        beb bebVar = new beb(activity);
        int i5 = wtb.G6;
        boolean z4 = z2;
        boolean z5 = z3;
        bebVar.setBackground(wtb.Y(wtb.p1(0.06f, wtb.v0(i5, stbVar)), 24, 24));
        bebVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                dt1 dt1Var2 = dt1Var;
                switch (b) {
                    case 0:
                        cw1 cw1Var = dt1Var2.a;
                        cw1Var.n0.d();
                        if (cw1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", cw1Var.getUserConfig().e());
                            cw1Var.presentFragment(new eq6(bundle, null));
                            return;
                        }
                        boolean p02 = oe2.p0(cw1Var.e);
                        TLRPC.Chat chat2 = cw1Var.e;
                        if (p02) {
                            cw1Var.presentFragment(ProfileActivity.Q2(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            cw1Var.presentFragment(ProfileActivity.Q2(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = cw1Var.f;
                            if (user2 != null) {
                                cw1Var.presentFragment(ProfileActivity.Q2(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        cw1 cw1Var2 = dt1Var2.a;
                        r7 r7Var = cw1Var2.j0;
                        if (r7Var != null && cw1Var2.n0 != null) {
                            r7Var.z();
                            o7 o7Var = r7Var.R;
                            if (o7Var != null) {
                                o7Var.Z();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = cw1Var2.j0.getPopupLayout();
                            dy5 L = dy5.L(cw1Var2, view);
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
                                            drawable2 = new l79(2131623944, pl.M(24.0f), pl.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        p7 p7Var = cw1Var2.t1;
                                        if (p7Var != null && a8Var == p7Var.j) {
                                            if (cw1Var2.getMessagesController().p2(cw1Var2.l6, cw1Var2.c(), null)) {
                                                L.b(a8Var.getIconResId(), text, new no1(cw1Var2, (byte) 8), false);
                                            } else {
                                                L.b(a8Var.getIconResId(), text, new lk1(cw1Var2, L, (byte) 9), false);
                                            }
                                        } else if (a8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) a8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(a8Var.getIconResId(), drawable3, text, null, wtb.F8, wtb.E8, new xm1(cw1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof l79) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.F;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof a8) {
                                                    a8 a8Var2 = (a8) childAt2;
                                                    if (a8Var2.getImageView() instanceof o79) {
                                                        o79 o79Var = (o79) a8Var2.getImageView();
                                                        o79Var.setAnimation((l79) drawable3);
                                                        o79Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(a8Var.getIconResId(), drawable2, text, null, wtb.F8, wtb.E8, new cp1(a8Var, (byte) 1));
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
        sw8Var.addView(bebVar, sye.f(48.0f, -1, 51, pl.M(6.0f), i2 - pl.M(1.0f), pl.M(52.0f), 0));
        bebVar.addView(bf0Var, sye.f(40.0f, 40, 51, pl.M(6.0f), pl.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        int v0 = wtb.v0(i5, stbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(v0, mode));
        imageView.setBackground(wtb.f0(wtb.p1(0.06f, wtb.v0(i5, stbVar)), 1, -1));
        imageView.setContentDescription(qf6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                dt1 dt1Var2 = dt1Var;
                switch (b) {
                    case 0:
                        cw1 cw1Var = dt1Var2.a;
                        cw1Var.n0.d();
                        if (cw1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", cw1Var.getUserConfig().e());
                            cw1Var.presentFragment(new eq6(bundle, null));
                            return;
                        }
                        boolean p02 = oe2.p0(cw1Var.e);
                        TLRPC.Chat chat2 = cw1Var.e;
                        if (p02) {
                            cw1Var.presentFragment(ProfileActivity.Q2(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            cw1Var.presentFragment(ProfileActivity.Q2(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = cw1Var.f;
                            if (user2 != null) {
                                cw1Var.presentFragment(ProfileActivity.Q2(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        cw1 cw1Var2 = dt1Var2.a;
                        r7 r7Var = cw1Var2.j0;
                        if (r7Var != null && cw1Var2.n0 != null) {
                            r7Var.z();
                            o7 o7Var = r7Var.R;
                            if (o7Var != null) {
                                o7Var.Z();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = cw1Var2.j0.getPopupLayout();
                            dy5 L = dy5.L(cw1Var2, view);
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
                                            drawable2 = new l79(2131623944, pl.M(24.0f), pl.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        p7 p7Var = cw1Var2.t1;
                                        if (p7Var != null && a8Var == p7Var.j) {
                                            if (cw1Var2.getMessagesController().p2(cw1Var2.l6, cw1Var2.c(), null)) {
                                                L.b(a8Var.getIconResId(), text, new no1(cw1Var2, (byte) 8), false);
                                            } else {
                                                L.b(a8Var.getIconResId(), text, new lk1(cw1Var2, L, (byte) 9), false);
                                            }
                                        } else if (a8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) a8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(a8Var.getIconResId(), drawable3, text, null, wtb.F8, wtb.E8, new xm1(cw1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof l79) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.F;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof a8) {
                                                    a8 a8Var2 = (a8) childAt2;
                                                    if (a8Var2.getImageView() instanceof o79) {
                                                        o79 o79Var = (o79) a8Var2.getImageView();
                                                        o79Var.setAnimation((l79) drawable3);
                                                        o79Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(a8Var.getIconResId(), drawable2, text, null, wtb.F8, wtb.E8, new cp1(a8Var, (byte) 1));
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
        sw8Var.addView(imageView, sye.f(40.0f, 40, 53, 0, pl.M(3.0f) + i2, pl.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pl.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(wtb.v0(i5, stbVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        bebVar.addView(textView, sye.f(-2.0f, -1, 51, pl.M(58.0f), pl.M(7.0f), pl.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = wtb.y6;
        textView2.setTextColor(wtb.v0(i6, stbVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        bebVar.addView(textView2, sye.f(-2.0f, -1, 51, pl.M(58.0f), pl.M(26.0f), pl.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pl.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new e6c(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232506);
        imageView2.setColorFilter(new PorterDuffColorFilter(wtb.v0(i6, stbVar), mode));
        frameLayout.addView(imageView2, sye.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(qf6.M0(2131745549, null));
        editText.setHintTextColor(wtb.v0(i6, stbVar));
        editText.setTextColor(wtb.v0(i5, stbVar));
        editText.addTextChangedListener(new ql6(this, (byte) 20));
        frameLayout.addView(editText, sye.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        sw8Var.addView(frameLayout, sye.f(48.0f, -1, 51, pl.M(12.0f) - M, (pl.M(56.0f) + i2) - M, pl.M(8.0f) - M, 0));
        mc9 mc9Var = new mc9(activity, stbVar);
        this.r = mc9Var;
        mc9Var.setLayoutManager(new w86());
        mc9Var.setPadding(0, pl.M(4.0f), 0, pl.M(8.0f));
        mc9Var.setClipToPadding(false);
        mc9Var.setVerticalScrollBarEnabled(false);
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        k63 k63Var = k63.h;
        zd3Var.i = k63Var;
        zd3Var.n(350L);
        zd3Var.d = (short) 160;
        mc9Var.setItemAnimator(zd3Var);
        mc9Var.setSelectorRadius(pl.M(16.0f));
        mc9Var.setSelectorDrawableColor(wtb.p1(0.06f, wtb.v0(i5, stbVar)));
        g6c g6cVar = new g6c(this);
        this.s = g6cVar;
        mc9Var.setAdapter(g6cVar);
        mc9Var.setOnItemClickListener(new l0(this, dt1Var, (byte) 22));
        mc9Var.setOnItemLongClickListener((cc9) new k2a(this, dt1Var, (byte) 16));
        mc9Var.j(new f6c(this, i, j));
        sw8Var.addView(mc9Var, sye.f(-1.0f, -1, 119, pl.M(8.0f), pl.M(100.0f) + i2, pl.M(8.0f), 0));
        mub mubVar = new mub(activity, stbVar, (byte) 13);
        this.S = mubVar;
        mubVar.setLayoutManager(new w86(0, false));
        mubVar.setPadding(pl.M(9.0f), 0, pl.M(9.0f), 0);
        mubVar.setClipToPadding(false);
        mubVar.setHorizontalScrollBarEnabled(false);
        mubVar.setOverScrollMode(2);
        zd3 zd3Var2 = new zd3();
        zd3Var2.m = false;
        zd3Var2.C = false;
        zd3Var2.o(k63Var);
        zd3Var2.n(320L);
        mubVar.setItemAnimator(zd3Var2);
        my0 my0Var = new my0(this, (byte) 11);
        this.T = my0Var;
        mubVar.setAdapter(my0Var);
        mubVar.setOnItemClickListener(new d99(this, (byte) 26));
        mubVar.setVisibility(8);
        sw8Var.addView(mubVar, sye.f(36.0f, -1, 51, 0, pl.M(100.0f) + i2, 0, 0));
        int i7 = wtb.d6;
        int v02 = wtb.v0(i7, stbVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v02, mo2.o(v02, 0)}));
        sw8Var.addView(view, sye.f(pl.M(16.0f), -1, 51, 0, pl.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.G = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{v02, mo2.o(v02, 0)}));
        sw8Var.addView(view2, sye.e(-1, 24, 87));
        this.F = view;
        o();
        if (j > 0) {
            user = ah7.s1(i).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        if (!z4 && !z5 && ((M02 != null && oe2.w(15, M02)) || mhc.x(user))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(pl.M(25.0f));
            gradientDrawable.setColor(mo2.o(v02, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(pl.M(2.0f));
            frameLayout2.setPadding(pl.M(3.0f), pl.M(3.0f), pl.M(3.0f), pl.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(pl.o());
            int i8 = wtb.Ji;
            textView3.setTextColor(wtb.v0(i8, stbVar));
            textView3.setText(qf6.M0(2131747994, null));
            textView3.setGravity(17);
            textView3.setPadding(pl.M(20.0f), 0, pl.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(pl.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231182).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(wtb.v0(i8, stbVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(wtb.b0(pl.M(22.0f), wtb.v0(wtb.Fi, stbVar)));
            d5f.a(textView3);
            textView3.setOnClickListener(new aob(this, dt1Var, (byte) 4));
            frameLayout2.addView(textView3, sye.c(44.0f, -2));
            sw8Var.addView(frameLayout2, sye.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout2;
        }
        sw8Var.setBackgroundColor(wtb.v0(i7, stbVar));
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
        ofFloat.addUpdateListener(new y5c(this, (byte) 1));
        this.b0.addListener(new d6c(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(k63.h);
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
        ofFloat.addUpdateListener(new y5c(this, (byte) 2));
        this.K.addListener(new d6c(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > pl.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.K.setDuration(j);
        this.K.setInterpolator(k63.h);
        this.K.start();
    }

    public final void b(float f) {
        mub mubVar = this.S;
        int childCount = mubVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = mubVar.getChildAt(i);
            float T1 = pl.T1(0.6f, 1.0f, f);
            childAt.setScaleX(T1);
            childAt.setScaleY(T1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        a6c a6cVar = this.P;
        if (a6cVar != null) {
            pl.r(a6cVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        pl.v1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.t5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == es7.h3) {
            if (this.d) {
                n();
            }
        } else if (i == es7.l4) {
            pl.e0(this.r, new zm0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int p1 = wtb.p1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(p1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        dt1 dt1Var = this.f;
        if (dt1Var != null && this.y > 0.0f) {
            dt1Var.a.A6(canvas);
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

    public final TLObject e(h6c h6cVar) {
        long n;
        ah7 s1 = ah7.s1(this.a);
        wy9 wy9Var = h6cVar.b;
        if (wy9Var != null) {
            n = wy9Var.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = h6cVar.a;
            if (tL_forumTopic != null && this.c) {
                n = vh3.n(tL_forumTopic.from_id);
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
        ah7 s1 = ah7.s1(i);
        if (j == ygc.h(i).e()) {
            return qf6.M0(2131748046, null);
        }
        if (j == 2666000) {
            return qf6.M0(2131754237, null);
        }
        if (j >= 0) {
            return mhc.r(s1.X1(Long.valueOf(j)));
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
            q4c q4cVar = ah7.s1(this.a).j4;
            long j2 = -this.b;
            p4c p4cVar = this.Q;
            b6c b6cVar = new b6c(this, str, j, bool);
            q4cVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = q4cVar.getMessagesController().j1(-j2);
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
            if (p4cVar != null) {
                tL_messages_getForumTopics.offset_date = p4cVar.a;
                tL_messages_getForumTopics.offset_id = p4cVar.b;
                tL_messages_getForumTopics.offset_topic = p4cVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = q4cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new qc7(q4cVar, j2, b6cVar, (byte) 19));
        }
    }

    public final boolean k(h6c h6cVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = h6cVar.a;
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
        a6c a6cVar = new a6c(this, (byte) 0);
        this.P = a6cVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        pl.f3(a6cVar, j);
    }

    public final boolean m(h6c h6cVar) {
        String str;
        wy9 wy9Var = h6cVar.b;
        String str2 = "";
        if (wy9Var != null) {
            String f = f(wy9Var.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(h6cVar);
            if (e instanceof TLRPC.User) {
                str2 = mhc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = h6cVar.a;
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
        g6c g6cVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && g6cVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = g6cVar.c;
        String str4 = g6cVar.d;
        l6c l6cVar = g6cVar.e;
        long j = l6cVar.b;
        int i = l6cVar.a;
        String str5 = l6cVar.M;
        boolean z5 = l6cVar.d;
        if (TextUtils.equals(str4, str5) && l6cVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        g6cVar.d = l6cVar.M;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            l = null;
        } else {
            f = 0.0f;
            z2 = z;
            l = ah7.s1(i).j4.l(-j);
        }
        if (!z5) {
            my0 my0Var = l6cVar.T;
            ArrayList arrayList4 = l6cVar.U;
            if (l6cVar.g()) {
                f2 = f;
                arrayList = (ArrayList) ah7.s1(i).j4.f.f(-j);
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
            if (l6cVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && l6cVar.h()) {
                l6cVar.V = 0L;
                str = null;
                l6cVar.W = null;
                l6cVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && l6cVar.a0 > f2) {
                ja jaVar = new ja(arrayList7, arrayList5);
                z4 = true;
                b38.a(jaVar, true).c(my0Var);
            } else {
                z4 = true;
                my0Var.f();
            }
            l6cVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(l6cVar.M) && !l6cVar.h()) {
            arrayList2.add(new h6c(l6cVar));
        }
        if (z3) {
            ArrayList arrayList8 = ah7.s1(i).F1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                h6c h6cVar = new h6c(l6cVar);
                h6cVar.b = (wy9) obj4;
                if (!TextUtils.isEmpty(l6cVar.M) && !l6cVar.m(h6cVar)) {
                    TLObject e = l6cVar.e(h6cVar);
                    if (e instanceof TLRPC.User) {
                        str3 = mhc.p((TLRPC.User) e);
                    } else if (e instanceof TLRPC.Chat) {
                        str3 = oe2.K((TLRPC.Chat) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(l6cVar.M)) {
                    }
                }
                arrayList2.add(h6cVar);
            }
            g6cVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (l != null) {
                int size3 = l.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = l.get(i5);
                    i5++;
                    h6c h6cVar2 = new h6c(l6cVar);
                    h6cVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(l6cVar.M) && !l6cVar.m(h6cVar2)) {
                        TLObject e2 = l6cVar.e(h6cVar2);
                        if (e2 instanceof TLRPC.User) {
                            str2 = mhc.p((TLRPC.User) e2);
                        } else if (e2 instanceof TLRPC.Chat) {
                            str2 = oe2.K((TLRPC.Chat) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(l6cVar.M)) {
                        }
                    }
                    if (l6cVar.k(h6cVar2)) {
                        arrayList2.add(h6cVar2);
                        hashSet.add(Long.valueOf(h6cVar2.a()));
                    }
                }
            }
            if (l6cVar.i()) {
                ArrayList arrayList9 = l6cVar.N;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    h6c h6cVar3 = new h6c(l6cVar);
                    h6cVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (l6cVar.k(h6cVar3) && hashSet.add(Long.valueOf(h6cVar3.a()))) {
                        arrayList2.add(h6cVar3);
                    }
                }
            }
            g6cVar.E(arrayList3, z7);
        }
        this.r.post(new a6c(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 != null && (view = this.G) != null) {
            mc9 mc9Var = this.r;
            view2.setAlpha(Utilities.i(mc9Var.computeVerticalScrollOffset() / pl.M(16.0f), 1.0f, 0.0f));
            if (this.E != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((mc9Var.computeVerticalScrollRange() - mc9Var.computeVerticalScrollOffset()) - mc9Var.computeVerticalScrollExtent()) / pl.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        es7.f(i).a(this, es7.t5);
        es7.f(i).a(this, 2);
        es7.f(i).a(this, es7.h3);
        es7.e().a(this, es7.l4);
        if (g()) {
            q4c q4cVar = ah7.s1(i).j4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = q4cVar.n;
            long j2 = -j;
            if (!q4cVar.getMessagesController().B2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - q4cVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = q4cVar.getMessagesController().j1(j2);
                tL_messages_getForumTopics.limit = 1;
                q4cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new ww2(q4cVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        es7.f(i).n(this, es7.t5);
        es7.f(i).n(this, 2);
        es7.f(i).n(this, es7.h3);
        es7.e().n(this, es7.l4);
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
        WeakHashMap weakHashMap = knc.a;
        d9d a = dnc.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.H) {
            this.H = i5;
            mc9 mc9Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = pl.M(8.0f) + i5;
                view.getLayoutParams().height = pl.M(64.0f) + i5;
                mc9Var.setPadding(0, pl.M(4.0f), 0, pl.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = pl.M(24.0f) + i5;
                mc9Var.setPadding(0, pl.M(4.0f), 0, pl.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        cw1 cw1Var;
        r7 o7;
        a aVar;
        WeakHashMap weakHashMap = knc.a;
        d9d a = dnc.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = pl.I0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.I;
        sw8 sw8Var = this.h;
        if (i3 != i5) {
            this.I = i3;
            sw8Var.getLayoutParams().width = getPanelWidth();
            sw8Var.setPadding(0, 0, i3, 0);
            sw8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        dt1 dt1Var = this.f;
        if (dt1Var != null && (o7 = (cw1Var = dt1Var.a).o7()) != null) {
            aVar = ((e) cw1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((o7.getWidth() / 2.0f) + (o7.getX() + ((View) o7.getParent()).getX()))) + pl.M(31.0f));
        }
        int max = Math.max(pl.M(200.0f), Math.min(pl.M(288.0f), (size - this.I) - i4));
        if (max != this.J) {
            this.J = max;
            sw8Var.getLayoutParams().width = getPanelWidth();
            sw8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6c.onTouchEvent(android.view.MotionEvent):boolean");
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
                ofFloat.addUpdateListener(new y5c(this, (byte) 0));
                this.k0.addListener(new d6c(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(k63.h);
                this.k0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.c0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        dt1 dt1Var = this.f;
        if (dt1Var != null) {
            dt1Var.a.m1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= pl.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (!z) {
            pl.v1(this.w);
        }
    }
}
