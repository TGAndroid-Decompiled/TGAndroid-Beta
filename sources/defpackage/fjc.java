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
public final class fjc extends FrameLayout implements r18 {
    public static final int u0 = 0;
    public final FrameLayout H;
    public final View I;
    public final View J;
    public int K;
    public int L;
    public int M;
    public ValueAnimator N;
    public long O;
    public String P;
    public final ArrayList Q;
    public int R;
    public vic S;
    public jhc T;
    public boolean U;
    public final a7c V;
    public final kz0 W;
    public final int a;
    public final ArrayList a0;
    public final long b;
    public long b0;
    public final boolean c;
    public Boolean c0;
    public final boolean d;
    public float d0;
    public final f6c e;
    public ValueAnimator e0;
    public final cu1 f;
    public boolean f0;
    public float g0;
    public final d79 h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public VelocityTracker l0;
    public boolean m0;
    public final ImageView n;
    public ValueAnimator n0;
    public final TextPaint o0;
    public final HashMap p0;
    public final TextPaint q0;
    public final bn9 r;
    public final TextPaint r0;
    public final ajc s;
    public final TextPaint s0;
    public final TextPaint t0;
    public final EditText w;
    public final Paint x;
    public float y;

    public fjc(Activity activity, int i, long j, f6c f6cVar, final cu1 cu1Var) {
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
        this.K = -1;
        this.M = cm.M(288.0f);
        this.P = "";
        this.Q = new ArrayList();
        this.a0 = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.o0 = textPaint;
        textPaint.setTextSize(cm.M(13.0f));
        textPaint.setTypeface(cm.o());
        this.p0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.q0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.r0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.s0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.t0 = textPaint5;
        textPaint2.setTextSize(cm.M(16.0f));
        textPaint2.setTypeface(cm.o());
        textPaint3.setTextSize(cm.M(13.0f));
        textPaint4.setTextSize(cm.M(15.0f));
        le9.p(textPaint5, cm.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = f6cVar;
        this.f = cu1Var;
        TLRPC.Chat M02 = ep7.s1(i).M0(Long.valueOf(-j));
        boolean p0 = dg2.p0(M02);
        this.c = p0;
        if (j == ztc.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        d79 d79Var = new d79(activity, (byte) 18);
        this.h = d79Var;
        d79Var.setElevation(cm.M(9.0f));
        d79Var.setOutlineProvider(new tj((byte) 17));
        d79Var.setClipToOutline(true);
        d79Var.setOnTouchListener(new a72((byte) 28));
        addView(d79Var, zdf.e(288, -1, 53));
        int i3 = cm.m;
        ep7 s1 = ep7.s1(i);
        xf0 xf0Var = new xf0(activity);
        xf0Var.setRoundRadius(cm.M(20.0f));
        ld0 ld0Var = new ld0((f6c) null);
        if (z) {
            ld0Var.f(1);
            ld0Var.p = 0.75f;
            xf0Var.setImageDrawable(ld0Var);
            String M03 = on6.M0(2131745505, null);
            i2 = i3;
            M0 = on6.G(s1.F1().j.size(), "Chats", new Object[0]);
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
                    ld0Var.p(chat);
                    xf0Var.g(chat, ld0Var);
                    str = chat.title;
                }
                M0 = on6.M0(2131743505, null);
            } else if (M02 != null) {
                ld0Var.p(M02);
                xf0Var.g(M02, ld0Var);
                str = M02.title;
                TLRPC.ChatFull N0 = s1.N0(M02.id);
                int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                if (i4 > 0) {
                    M0 = on6.H(',', "Members", i4);
                } else {
                    M0 = on6.M0(2131743518, null);
                }
            } else {
                TLRPC.User X1 = s1.X1(Long.valueOf(j));
                if (X1 == null) {
                    str = "";
                } else {
                    ld0Var.q(X1);
                    xf0Var.g(X1, ld0Var);
                    str = muc.r(X1);
                }
                M0 = on6.M0(2131743518, null);
            }
        }
        ylb ylbVar = new ylb(activity);
        int i5 = j6c.A6;
        boolean z4 = z2;
        boolean z5 = z3;
        ylbVar.setBackground(j6c.V(j6c.p1(0.06f, j6c.u0(i5, f6cVar)), 24, 24));
        ylbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                cu1 cu1Var2 = cu1Var;
                switch (b) {
                    case 0:
                        zw1 zw1Var = cu1Var2.a;
                        zw1Var.q0.d();
                        if (zw1Var.g8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", zw1Var.getUserConfig().e());
                            zw1Var.presentFragment(new uy6(bundle, null));
                            return;
                        }
                        boolean p02 = dg2.p0(zw1Var.e);
                        TLRPC.Chat chat2 = zw1Var.e;
                        if (p02) {
                            zw1Var.presentFragment(ProfileActivity.i3(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            zw1Var.presentFragment(ProfileActivity.i3(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = zw1Var.f;
                            if (user2 != null) {
                                zw1Var.presentFragment(ProfileActivity.i3(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        zw1 zw1Var2 = cu1Var2.a;
                        t7 t7Var = zw1Var2.m0;
                        if (t7Var != null && zw1Var2.q0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.U();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = zw1Var2.m0.getPopupLayout();
                            y56 L = y56.L(zw1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.P.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof l8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof c8) {
                                        c8 c8Var = (c8) childAt;
                                        CharSequence text = c8Var.getTextView().getText();
                                        if (c8Var.getIconResId() == 0) {
                                            drawable = c8Var.getImageView().getDrawable();
                                        } else {
                                            drawable = null;
                                        }
                                        if ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) {
                                            drawable2 = new bi9(2131623944, cm.M(24.0f), cm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = zw1Var2.w1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (zw1Var2.getMessagesController().p2(zw1Var2.o6, zw1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new jp1(zw1Var2, (byte) 9), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new bl1(zw1Var2, L, (byte) 9), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, j6c.z8, j6c.y8, new yn1(zw1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof bi9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof ei9) {
                                                        ei9 ei9Var = (ei9) c8Var2.getImageView();
                                                        ei9Var.setAnimation((bi9) drawable3);
                                                        ei9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, j6c.z8, j6c.y8, new fq1(c8Var, (byte) 0));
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
        d79Var.addView(ylbVar, zdf.f(48.0f, -1, 51, cm.M(6.0f), i2 - cm.M(1.0f), cm.M(52.0f), 0));
        ylbVar.addView(xf0Var, zdf.f(40.0f, 40, 51, cm.M(6.0f), cm.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231252);
        int u02 = j6c.u0(i5, f6cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u02, mode));
        imageView.setBackground(j6c.c0(j6c.p1(0.06f, j6c.u0(i5, f6cVar)), 1, -1));
        imageView.setContentDescription(on6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                cu1 cu1Var2 = cu1Var;
                switch (b) {
                    case 0:
                        zw1 zw1Var = cu1Var2.a;
                        zw1Var.q0.d();
                        if (zw1Var.g8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", zw1Var.getUserConfig().e());
                            zw1Var.presentFragment(new uy6(bundle, null));
                            return;
                        }
                        boolean p02 = dg2.p0(zw1Var.e);
                        TLRPC.Chat chat2 = zw1Var.e;
                        if (p02) {
                            zw1Var.presentFragment(ProfileActivity.i3(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            zw1Var.presentFragment(ProfileActivity.i3(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = zw1Var.f;
                            if (user2 != null) {
                                zw1Var.presentFragment(ProfileActivity.i3(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        zw1 zw1Var2 = cu1Var2.a;
                        t7 t7Var = zw1Var2.m0;
                        if (t7Var != null && zw1Var2.q0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.U();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = zw1Var2.m0.getPopupLayout();
                            y56 L = y56.L(zw1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.P.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof l8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof c8) {
                                        c8 c8Var = (c8) childAt;
                                        CharSequence text = c8Var.getTextView().getText();
                                        if (c8Var.getIconResId() == 0) {
                                            drawable = c8Var.getImageView().getDrawable();
                                        } else {
                                            drawable = null;
                                        }
                                        if ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) {
                                            drawable2 = new bi9(2131623944, cm.M(24.0f), cm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = zw1Var2.w1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (zw1Var2.getMessagesController().p2(zw1Var2.o6, zw1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new jp1(zw1Var2, (byte) 9), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new bl1(zw1Var2, L, (byte) 9), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, j6c.z8, j6c.y8, new yn1(zw1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof bi9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof ei9) {
                                                        ei9 ei9Var = (ei9) c8Var2.getImageView();
                                                        ei9Var.setAnimation((bi9) drawable3);
                                                        ei9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, j6c.z8, j6c.y8, new fq1(c8Var, (byte) 0));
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
        d79Var.addView(imageView, zdf.f(40.0f, 40, 53, 0, cm.M(3.0f) + i2, cm.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(cm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(j6c.u0(i5, f6cVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        ylbVar.addView(textView, zdf.f(-2.0f, -1, 51, cm.M(58.0f), cm.M(7.0f), cm.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = j6c.s6;
        textView2.setTextColor(j6c.u0(i6, f6cVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        ylbVar.addView(textView2, zdf.f(-2.0f, -1, 51, cm.M(58.0f), cm.M(26.0f), cm.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = cm.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new yic(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232516);
        imageView2.setColorFilter(new PorterDuffColorFilter(j6c.u0(i6, f6cVar), mode));
        frameLayout.addView(imageView2, zdf.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(on6.M0(2131745440, null));
        editText.setHintTextColor(j6c.u0(i6, f6cVar));
        editText.setTextColor(j6c.u0(i5, f6cVar));
        editText.addTextChangedListener(new xr6(this, (byte) 22));
        frameLayout.addView(editText, zdf.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        d79Var.addView(frameLayout, zdf.f(48.0f, -1, 51, cm.M(12.0f) - M, (cm.M(56.0f) + i2) - M, cm.M(8.0f) - M, 0));
        bn9 bn9Var = new bn9(activity, f6cVar);
        this.r = bn9Var;
        bn9Var.setLayoutManager(new ug6());
        bn9Var.setPadding(0, cm.M(4.0f), 0, cm.M(8.0f));
        bn9Var.setClipToPadding(false);
        bn9Var.setVerticalScrollBarEnabled(false);
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        i83 i83Var = i83.h;
        pg3Var.i = i83Var;
        pg3Var.n(350L);
        pg3Var.d = (short) 160;
        bn9Var.setItemAnimator(pg3Var);
        bn9Var.setSelectorRadius(cm.M(16.0f));
        bn9Var.setSelectorDrawableColor(j6c.p1(0.06f, j6c.u0(i5, f6cVar)));
        ajc ajcVar = new ajc(this);
        this.s = ajcVar;
        bn9Var.setAdapter(ajcVar);
        bn9Var.setOnItemClickListener(new k0(this, cu1Var, (byte) 22));
        bn9Var.setOnItemLongClickListener((rm9) new g8a(this, cu1Var, (byte) 20));
        bn9Var.l(new zic(this, i, j));
        d79Var.addView(bn9Var, zdf.f(-1.0f, -1, 119, cm.M(8.0f), cm.M(100.0f) + i2, cm.M(8.0f), 0));
        a7c a7cVar = new a7c(activity, f6cVar, (byte) 13);
        this.V = a7cVar;
        a7cVar.setLayoutManager(new ug6(0, false));
        a7cVar.setPadding(cm.M(9.0f), 0, cm.M(9.0f), 0);
        a7cVar.setClipToPadding(false);
        a7cVar.setHorizontalScrollBarEnabled(false);
        a7cVar.setOverScrollMode(2);
        pg3 pg3Var2 = new pg3();
        pg3Var2.m = false;
        pg3Var2.C = false;
        pg3Var2.o(i83Var);
        pg3Var2.n(320L);
        a7cVar.setItemAnimator(pg3Var2);
        kz0 kz0Var = new kz0(this, (byte) 11);
        this.W = kz0Var;
        a7cVar.setAdapter(kz0Var);
        a7cVar.setOnItemClickListener(new fj9(this, (byte) 27));
        a7cVar.setVisibility(8);
        d79Var.addView(a7cVar, zdf.f(36.0f, -1, 51, 0, cm.M(100.0f) + i2, 0, 0));
        int i7 = j6c.X5;
        int u03 = j6c.u0(i7, f6cVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u03, lq2.o(u03, 0)}));
        d79Var.addView(view, zdf.f(cm.M(16.0f), -1, 51, 0, cm.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.J = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{u03, lq2.o(u03, 0)}));
        d79Var.addView(view2, zdf.e(-1, 24, 87));
        this.I = view;
        o();
        if (j > 0) {
            user = ep7.s1(i).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        if (!z4 && !z5 && ((M02 != null && dg2.w(15, M02)) || muc.x(user))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(cm.M(25.0f));
            gradientDrawable.setColor(lq2.o(u03, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(cm.M(2.0f));
            frameLayout2.setPadding(cm.M(3.0f), cm.M(3.0f), cm.M(3.0f), cm.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(cm.o());
            int i8 = j6c.Bi;
            textView3.setTextColor(j6c.u0(i8, f6cVar));
            textView3.setText(on6.M0(2131747926, null));
            textView3.setGravity(17);
            textView3.setPadding(cm.M(20.0f), 0, cm.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(cm.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231182).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(j6c.u0(i8, f6cVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(j6c.Y(cm.M(22.0f), j6c.u0(j6c.xi, f6cVar)));
            nkf.a(textView3);
            textView3.setOnClickListener(new n0c(this, cu1Var, (byte) 5));
            frameLayout2.addView(textView3, zdf.c(44.0f, -2));
            d79Var.addView(frameLayout2, zdf.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.H = frameLayout2;
        }
        d79Var.setBackgroundColor(j6c.u0(i7, f6cVar));
        setProgress(0.0f);
    }

    private int getPanelWidth() {
        return this.M + this.L;
    }

    private void setTagsShown(boolean z) {
        float f;
        if (this.m0 == z) {
            return;
        }
        this.m0 = z;
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e0 = null;
        }
        float f2 = this.d0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new tic(this, (byte) 1));
        this.e0.addListener(new xic(this, (byte) 0));
        this.e0.setDuration(320L);
        this.e0.setInterpolator(i83.h);
        this.e0.start();
    }

    public final void a(float f, float f2) {
        long j;
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.N = null;
        }
        float f3 = this.y;
        if (f3 == f) {
            setProgress(f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new tic(this, (byte) 2));
        this.N.addListener(new xic(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > cm.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.N.setDuration(j);
        this.N.setInterpolator(i83.h);
        this.N.start();
    }

    public final void b(float f) {
        a7c a7cVar = this.V;
        int childCount = a7cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a7cVar.getChildAt(i);
            float U1 = cm.U1(0.6f, 1.0f, f);
            childAt.setScaleX(U1);
            childAt.setScaleY(U1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        vic vicVar = this.S;
        if (vicVar != null) {
            cm.r(vicVar);
            this.S = null;
        }
        if (this.R != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.R, true);
            this.R = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        cm.w1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.v5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == v18.j3) {
            if (this.d) {
                n();
            }
        } else if (i == v18.n4) {
            cm.e0(this.r, new ao0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int p1 = j6c.p1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(p1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        cu1 cu1Var = this.f;
        if (cu1Var != null && this.y > 0.0f) {
            cu1Var.a.G6(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f0 = true;
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked != 1 && actionMasked != 3) {
            return dispatchTouchEvent;
        }
        int i = 0;
        this.f0 = false;
        if (this.y <= 0.0f) {
            i = 8;
        }
        setVisibility(i);
        return dispatchTouchEvent;
    }

    public final TLObject e(bjc bjcVar) {
        long n;
        ep7 s1 = ep7.s1(this.a);
        baa baaVar = bjcVar.b;
        if (baaVar != null) {
            n = baaVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = bjcVar.a;
            if (tL_forumTopic != null && this.c) {
                n = gl3.n(tL_forumTopic.from_id);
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
        ep7 s1 = ep7.s1(i);
        if (j == ztc.h(i).e()) {
            return on6.M0(2131747978, null);
        }
        if (j == 2666000) {
            return on6.M0(2131754237, null);
        }
        if (j >= 0) {
            return muc.r(s1.X1(Long.valueOf(j)));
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
        return this.M;
    }

    public float getProgress() {
        return this.y;
    }

    public final boolean h() {
        if (this.b0 == 0 && this.c0 == null) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        if (!this.d && !this.c) {
            if (!TextUtils.isEmpty(this.P) || h()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j() {
        if (this.S == null && this.R == 0 && !this.U && i()) {
            String str = this.P;
            long j = this.b0;
            Boolean bool = this.c0;
            khc khcVar = ep7.s1(this.a).m4;
            long j2 = -this.b;
            jhc jhcVar = this.T;
            uic uicVar = new uic(this, str, j, bool);
            khcVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = khcVar.getMessagesController().j1(-j2);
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
            if (jhcVar != null) {
                tL_messages_getForumTopics.offset_date = jhcVar.a;
                tL_messages_getForumTopics.offset_id = jhcVar.b;
                tL_messages_getForumTopics.offset_topic = jhcVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.R = khcVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new vk7(khcVar, j2, uicVar, (byte) 19));
        }
    }

    public final boolean k(bjc bjcVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = bjcVar.a;
            if (tL_forumTopic != null) {
                long j = this.b0;
                if (j == 0 || tL_forumTopic.icon_emoji_id == j) {
                    Boolean bool = this.c0;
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
        this.Q.clear();
        this.T = null;
        this.U = false;
        if (!i()) {
            return;
        }
        vic vicVar = new vic(this, (byte) 0);
        this.S = vicVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        cm.g3(vicVar, j);
    }

    public final boolean m(bjc bjcVar) {
        String str;
        baa baaVar = bjcVar.b;
        String str2 = "";
        if (baaVar != null) {
            String f = f(baaVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(bjcVar);
            if (e instanceof TLRPC.User) {
                str2 = muc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = bjcVar.a;
                if (tL_forumTopic != null && (str = tL_forumTopic.title) != null) {
                    str2 = str;
                }
            }
        }
        return str2.toLowerCase().contains(this.P);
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
        ajc ajcVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && ajcVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = ajcVar.c;
        String str4 = ajcVar.d;
        fjc fjcVar = ajcVar.e;
        long j = fjcVar.b;
        int i = fjcVar.a;
        String str5 = fjcVar.P;
        boolean z5 = fjcVar.d;
        if (TextUtils.equals(str4, str5) && fjcVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ajcVar.d = fjcVar.P;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            l = null;
        } else {
            f = 0.0f;
            z2 = z;
            l = ep7.s1(i).m4.l(-j);
        }
        if (!z5) {
            kz0 kz0Var = fjcVar.W;
            ArrayList arrayList4 = fjcVar.a0;
            if (fjcVar.g()) {
                f2 = f;
                arrayList = (ArrayList) ep7.s1(i).m4.f.f(-j);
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
            if (fjcVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && fjcVar.h()) {
                fjcVar.b0 = 0L;
                str = null;
                fjcVar.c0 = null;
                fjcVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && fjcVar.d0 > f2) {
                ma maVar = new ma(arrayList7, arrayList5);
                z4 = true;
                h18.a(maVar, true).c(kz0Var);
            } else {
                z4 = true;
                kz0Var.f();
            }
            fjcVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(fjcVar.P) && !fjcVar.h()) {
            arrayList2.add(new bjc(fjcVar));
        }
        if (z3) {
            ArrayList arrayList8 = ep7.s1(i).F1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                bjc bjcVar = new bjc(fjcVar);
                bjcVar.b = (baa) obj4;
                if (!TextUtils.isEmpty(fjcVar.P) && !fjcVar.m(bjcVar)) {
                    TLObject e = fjcVar.e(bjcVar);
                    if (e instanceof TLRPC.User) {
                        str3 = muc.p((TLRPC.User) e);
                    } else if (e instanceof TLRPC.Chat) {
                        str3 = dg2.K((TLRPC.Chat) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(fjcVar.P)) {
                    }
                }
                arrayList2.add(bjcVar);
            }
            ajcVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (l != null) {
                int size3 = l.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = l.get(i5);
                    i5++;
                    bjc bjcVar2 = new bjc(fjcVar);
                    bjcVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(fjcVar.P) && !fjcVar.m(bjcVar2)) {
                        TLObject e2 = fjcVar.e(bjcVar2);
                        if (e2 instanceof TLRPC.User) {
                            str2 = muc.p((TLRPC.User) e2);
                        } else if (e2 instanceof TLRPC.Chat) {
                            str2 = dg2.K((TLRPC.Chat) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(fjcVar.P)) {
                        }
                    }
                    if (fjcVar.k(bjcVar2)) {
                        arrayList2.add(bjcVar2);
                        hashSet.add(Long.valueOf(bjcVar2.a()));
                    }
                }
            }
            if (fjcVar.i()) {
                ArrayList arrayList9 = fjcVar.Q;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    bjc bjcVar3 = new bjc(fjcVar);
                    bjcVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (fjcVar.k(bjcVar3) && hashSet.add(Long.valueOf(bjcVar3.a()))) {
                        arrayList2.add(bjcVar3);
                    }
                }
            }
            ajcVar.E(arrayList3, z7);
        }
        this.r.post(new vic(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.I;
        if (view2 != null && (view = this.J) != null) {
            bn9 bn9Var = this.r;
            view2.setAlpha(Utilities.i(bn9Var.computeVerticalScrollOffset() / cm.M(16.0f), 1.0f, 0.0f));
            if (this.H != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((bn9Var.computeVerticalScrollRange() - bn9Var.computeVerticalScrollOffset()) - bn9Var.computeVerticalScrollExtent()) / cm.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        v18.f(i).a(this, v18.v5);
        v18.f(i).a(this, 2);
        v18.f(i).a(this, v18.j3);
        v18.e().a(this, v18.n4);
        if (g()) {
            khc khcVar = ep7.s1(i).m4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = khcVar.n;
            long j2 = -j;
            if (!khcVar.getMessagesController().B2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - khcVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = khcVar.getMessagesController().j1(j2);
                tL_messages_getForumTopics.limit = 1;
                khcVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new uy2(khcVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        v18.f(i).n(this, v18.v5);
        v18.f(i).n(this, 2);
        v18.f(i).n(this, v18.j3);
        v18.e().n(this, v18.n4);
        c();
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.g0 = motionEvent.getX();
            this.h0 = motionEvent.getY();
            this.i0 = false;
            this.j0 = true;
            this.k0 = this.y;
            VelocityTracker velocityTracker = this.l0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker obtain = VelocityTracker.obtain();
            this.l0 = obtain;
            obtain.addMovement(motionEvent);
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && this.j0) {
            VelocityTracker velocityTracker2 = this.l0;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            float x = motionEvent.getX() - this.g0;
            float y = motionEvent.getY() - this.h0;
            if (x > ViewConfiguration.get(getContext()).getScaledTouchSlop() && Math.abs(x) > Math.abs(y) * 1.5f) {
                this.i0 = true;
                this.g0 = motionEvent.getX();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        WeakHashMap weakHashMap = c2d.a;
        cod a = v1d.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.K) {
            this.K = i5;
            bn9 bn9Var = this.r;
            View view = this.J;
            FrameLayout frameLayout = this.H;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = cm.M(8.0f) + i5;
                view.getLayoutParams().height = cm.M(64.0f) + i5;
                bn9Var.setPadding(0, cm.M(4.0f), 0, cm.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = cm.M(24.0f) + i5;
                bn9Var.setPadding(0, cm.M(4.0f), 0, cm.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        zw1 zw1Var;
        t7 t7;
        a aVar;
        WeakHashMap weakHashMap = c2d.a;
        cod a = v1d.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = cm.I0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.L;
        d79 d79Var = this.h;
        if (i3 != i5) {
            this.L = i3;
            d79Var.getLayoutParams().width = getPanelWidth();
            d79Var.setPadding(0, 0, i3, 0);
            d79Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        cu1 cu1Var = this.f;
        if (cu1Var != null && (t7 = (zw1Var = cu1Var.a).t7()) != null) {
            aVar = ((e) zw1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((t7.getWidth() / 2.0f) + (t7.getX() + ((View) t7.getParent()).getX()))) + cm.M(31.0f));
        }
        int max = Math.max(cm.M(200.0f), Math.min(cm.M(288.0f), (size - this.L) - i4));
        if (max != this.M) {
            this.M = max;
            d79Var.getLayoutParams().width = getPanelWidth();
            d79Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fjc.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCurrentTopic(long j) {
        this.O = j;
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
        if (z && this.V != null) {
            ValueAnimator valueAnimator = this.n0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.m0 && this.e0 == null) {
                b(0.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.n0 = ofFloat;
                ofFloat.addUpdateListener(new tic(this, (byte) 0));
                this.n0.addListener(new xic(this, (byte) 1));
                this.n0.setDuration(320L);
                this.n0.setInterpolator(i83.h);
                this.n0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.f0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        cu1 cu1Var = this.f;
        if (cu1Var != null) {
            cu1Var.a.p1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= cm.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (!z) {
            cm.w1(this.w);
        }
    }
}
