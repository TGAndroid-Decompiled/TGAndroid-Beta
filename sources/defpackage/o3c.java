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
public final class o3c extends FrameLayout implements kp7 {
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
    public d3c P;
    public r1c Q;
    public boolean R;
    public final srb S;
    public final ny0 T;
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
    public final wqb e;
    public float e0;
    public final ct1 f;
    public boolean f0;
    public boolean g0;
    public final xt8 h;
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
    public final u99 r;
    public final j3c s;
    public final EditText w;
    public final Paint x;
    public float y;

    public o3c(Activity activity, int i, long j, wqb wqbVar, final ct1 ct1Var) {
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
        this.J = hm.L(288.0f);
        this.M = "";
        this.N = new ArrayList();
        this.U = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(hm.L(13.0f));
        textPaint.setTypeface(hm.o());
        this.m0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.n0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.o0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.p0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.q0 = textPaint5;
        textPaint2.setTextSize(hm.L(16.0f));
        textPaint2.setTypeface(hm.o());
        textPaint3.setTextSize(hm.L(13.0f));
        textPaint4.setTextSize(hm.L(15.0f));
        mk9.p(textPaint5, hm.L(12.0f));
        this.a = i;
        this.b = j;
        this.e = wqbVar;
        this.f = ct1Var;
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
        boolean p0 = de2.p0(N0);
        this.c = p0;
        if (j == aec.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        xt8 xt8Var = new xt8(activity, (byte) 19);
        this.h = xt8Var;
        xt8Var.setElevation(hm.L(9.0f));
        xt8Var.setOutlineProvider(new yj((byte) 19));
        xt8Var.setClipToOutline(true);
        xt8Var.setOnTouchListener(new ytb((byte) 2));
        addView(xt8Var, dve.e(288, -1, 53));
        int i3 = hm.m;
        ye7 t1 = ye7.t1(i);
        df0 df0Var = new df0(activity);
        df0Var.setRoundRadius(hm.L(20.0f));
        rc0 rc0Var = new rc0((wqb) null);
        if (z) {
            rc0Var.f(1);
            rc0Var.p = 0.75f;
            df0Var.setImageDrawable(rc0Var);
            String M02 = nd6.M0(2131745597, null);
            i2 = i3;
            M0 = nd6.G(t1.G1().j.size(), "Chats", new Object[0]);
            z2 = p0;
            z3 = z;
            str = M02;
        } else {
            i2 = i3;
            z2 = p0;
            z3 = z;
            if (p0) {
                if (N0 != null) {
                    chat = t1.N0(Long.valueOf(N0.linked_monoforum_id));
                } else {
                    chat = null;
                }
                chat = chat == null ? N0 : chat;
                if (chat == null) {
                    str = "";
                } else {
                    rc0Var.p(chat);
                    df0Var.g(chat, rc0Var);
                    str = chat.title;
                }
                M0 = nd6.M0(2131743606, null);
            } else if (N0 != null) {
                rc0Var.p(N0);
                df0Var.g(N0, rc0Var);
                str = N0.title;
                TLRPC.ChatFull O0 = t1.O0(N0.id);
                int i4 = (O0 == null || (i4 = O0.participants_count) <= 0) ? N0.participants_count : i4;
                if (i4 > 0) {
                    M0 = nd6.H(',', "Members", i4);
                } else {
                    M0 = nd6.M0(2131743619, null);
                }
            } else {
                TLRPC.User Y1 = t1.Y1(Long.valueOf(j));
                if (Y1 == null) {
                    str = "";
                } else {
                    rc0Var.q(Y1);
                    df0Var.g(Y1, rc0Var);
                    str = nec.r(Y1);
                }
                M0 = nd6.M0(2131743619, null);
            }
        }
        ebb ebbVar = new ebb(activity);
        int i5 = brb.G6;
        boolean z4 = z2;
        boolean z5 = z3;
        ebbVar.setBackground(brb.Y(brb.p1(0.06f, brb.v0(i5, wqbVar)), 24, 24));
        ebbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                ct1 ct1Var2 = ct1Var;
                switch (b) {
                    case 0:
                        zv1 zv1Var = ct1Var2.a;
                        zv1Var.n0.d();
                        if (zv1Var.d8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", zv1Var.getUserConfig().e());
                            zv1Var.presentFragment(new co6(bundle, null));
                            return;
                        }
                        boolean p02 = de2.p0(zv1Var.e);
                        TLRPC.Chat chat2 = zv1Var.e;
                        if (p02) {
                            zv1Var.presentFragment(ProfileActivity.S2(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            zv1Var.presentFragment(ProfileActivity.S2(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = zv1Var.f;
                            if (user2 != null) {
                                zv1Var.presentFragment(ProfileActivity.S2(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        zv1 zv1Var2 = ct1Var2.a;
                        r7 r7Var = zv1Var2.j0;
                        if (r7Var != null && zv1Var2.n0 != null) {
                            r7Var.z();
                            o7 o7Var = r7Var.R;
                            if (o7Var != null) {
                                o7Var.L();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = zv1Var2.j0.getPopupLayout();
                            bw5 J = bw5.J(zv1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof j8) {
                                        if (!z6) {
                                            J.j();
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
                                            drawable2 = new q49(2131623944, hm.L(24.0f), hm.L(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        p7 p7Var = zv1Var2.t1;
                                        if (p7Var != null && a8Var == p7Var.j) {
                                            if (zv1Var2.getMessagesController().q2(zv1Var2.l6, zv1Var2.c(), null)) {
                                                J.b(a8Var.getIconResId(), text, new go1(zv1Var2, (byte) 8), false);
                                            } else {
                                                J.b(a8Var.getIconResId(), text, new vj1(zv1Var2, J, (byte) 11), false);
                                            }
                                        } else if (a8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) a8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            J.a(a8Var.getIconResId(), drawable3, text, null, brb.F8, brb.E8, new um1(zv1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof q49) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) J.A;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof a8) {
                                                    a8 a8Var2 = (a8) childAt2;
                                                    if (a8Var2.getImageView() instanceof t49) {
                                                        t49 t49Var = (t49) a8Var2.getImageView();
                                                        t49Var.setAnimation((q49) drawable3);
                                                        t49Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            J.a(a8Var.getIconResId(), drawable2, text, null, brb.F8, brb.E8, new zo1(a8Var, (byte) 1));
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            J.W(5);
                            J.b0(0.0f, -view.getHeight());
                            J.a0();
                            return;
                        }
                        return;
                }
            }
        });
        xt8Var.addView(ebbVar, dve.f(48.0f, -1, 51, hm.L(6.0f), i2 - hm.L(1.0f), hm.L(52.0f), 0));
        ebbVar.addView(df0Var, dve.f(40.0f, 40, 51, hm.L(6.0f), hm.L(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231248);
        int v0 = brb.v0(i5, wqbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(v0, mode));
        imageView.setBackground(brb.f0(brb.p1(0.06f, brb.v0(i5, wqbVar)), 1, -1));
        imageView.setContentDescription(nd6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                ct1 ct1Var2 = ct1Var;
                switch (b) {
                    case 0:
                        zv1 zv1Var = ct1Var2.a;
                        zv1Var.n0.d();
                        if (zv1Var.d8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", zv1Var.getUserConfig().e());
                            zv1Var.presentFragment(new co6(bundle, null));
                            return;
                        }
                        boolean p02 = de2.p0(zv1Var.e);
                        TLRPC.Chat chat2 = zv1Var.e;
                        if (p02) {
                            zv1Var.presentFragment(ProfileActivity.S2(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            zv1Var.presentFragment(ProfileActivity.S2(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = zv1Var.f;
                            if (user2 != null) {
                                zv1Var.presentFragment(ProfileActivity.S2(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        zv1 zv1Var2 = ct1Var2.a;
                        r7 r7Var = zv1Var2.j0;
                        if (r7Var != null && zv1Var2.n0 != null) {
                            r7Var.z();
                            o7 o7Var = r7Var.R;
                            if (o7Var != null) {
                                o7Var.L();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = zv1Var2.j0.getPopupLayout();
                            bw5 J = bw5.J(zv1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof j8) {
                                        if (!z6) {
                                            J.j();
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
                                            drawable2 = new q49(2131623944, hm.L(24.0f), hm.L(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        p7 p7Var = zv1Var2.t1;
                                        if (p7Var != null && a8Var == p7Var.j) {
                                            if (zv1Var2.getMessagesController().q2(zv1Var2.l6, zv1Var2.c(), null)) {
                                                J.b(a8Var.getIconResId(), text, new go1(zv1Var2, (byte) 8), false);
                                            } else {
                                                J.b(a8Var.getIconResId(), text, new vj1(zv1Var2, J, (byte) 11), false);
                                            }
                                        } else if (a8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) a8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            J.a(a8Var.getIconResId(), drawable3, text, null, brb.F8, brb.E8, new um1(zv1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof q49) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) J.A;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof a8) {
                                                    a8 a8Var2 = (a8) childAt2;
                                                    if (a8Var2.getImageView() instanceof t49) {
                                                        t49 t49Var = (t49) a8Var2.getImageView();
                                                        t49Var.setAnimation((q49) drawable3);
                                                        t49Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            J.a(a8Var.getIconResId(), drawable2, text, null, brb.F8, brb.E8, new zo1(a8Var, (byte) 1));
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            J.W(5);
                            J.b0(0.0f, -view.getHeight());
                            J.a0();
                            return;
                        }
                        return;
                }
            }
        });
        xt8Var.addView(imageView, dve.f(40.0f, 40, 53, 0, hm.L(3.0f) + i2, hm.L(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(hm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(brb.v0(i5, wqbVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        ebbVar.addView(textView, dve.f(-2.0f, -1, 51, hm.L(58.0f), hm.L(7.0f), hm.L(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = brb.y6;
        textView2.setTextColor(brb.v0(i6, wqbVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        ebbVar.addView(textView2, dve.f(-2.0f, -1, 51, hm.L(58.0f), hm.L(26.0f), hm.L(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int L = hm.L(4.0f);
        frameLayout.setPadding(L, L, L, L);
        frameLayout.setBackground(new h3c(this, L));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232503);
        imageView2.setColorFilter(new PorterDuffColorFilter(brb.v0(i6, wqbVar), mode));
        frameLayout.addView(imageView2, dve.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(nd6.M0(2131745532, null));
        editText.setHintTextColor(brb.v0(i6, wqbVar));
        editText.setTextColor(brb.v0(i5, wqbVar));
        editText.addTextChangedListener(new ti6(this, (byte) 21));
        frameLayout.addView(editText, dve.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        xt8Var.addView(frameLayout, dve.f(48.0f, -1, 51, hm.L(12.0f) - L, (hm.L(56.0f) + i2) - L, hm.L(8.0f) - L, 0));
        u99 u99Var = new u99(activity, wqbVar);
        this.r = u99Var;
        u99Var.setLayoutManager(new v66());
        u99Var.setPadding(0, hm.L(4.0f), 0, hm.L(8.0f));
        u99Var.setClipToPadding(false);
        u99Var.setVerticalScrollBarEnabled(false);
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        r53 r53Var = r53.h;
        hd3Var.i = r53Var;
        hd3Var.n(350L);
        hd3Var.d = (short) 160;
        u99Var.setItemAnimator(hd3Var);
        u99Var.setSelectorRadius(hm.L(16.0f));
        u99Var.setSelectorDrawableColor(brb.p1(0.06f, brb.v0(i5, wqbVar)));
        j3c j3cVar = new j3c(this);
        this.s = j3cVar;
        u99Var.setAdapter(j3cVar);
        u99Var.setOnItemClickListener(new l0(this, ct1Var, (byte) 22));
        u99Var.setOnItemLongClickListener((k99) new sz9(this, ct1Var, (byte) 16));
        u99Var.j(new i3c(this, i, j));
        xt8Var.addView(u99Var, dve.f(-1.0f, -1, 119, hm.L(8.0f), hm.L(100.0f) + i2, hm.L(8.0f), 0));
        srb srbVar = new srb(activity, wqbVar, (byte) 13);
        this.S = srbVar;
        srbVar.setLayoutManager(new v66(0, false));
        srbVar.setPadding(hm.L(9.0f), 0, hm.L(9.0f), 0);
        srbVar.setClipToPadding(false);
        srbVar.setHorizontalScrollBarEnabled(false);
        srbVar.setOverScrollMode(2);
        hd3 hd3Var2 = new hd3();
        hd3Var2.m = false;
        hd3Var2.C = false;
        hd3Var2.o(r53Var);
        hd3Var2.n(320L);
        srbVar.setItemAnimator(hd3Var2);
        ny0 ny0Var = new ny0(this, (byte) 11);
        this.T = ny0Var;
        srbVar.setAdapter(ny0Var);
        srbVar.setOnItemClickListener(new u59(this, (byte) 27));
        srbVar.setVisibility(8);
        xt8Var.addView(srbVar, dve.f(36.0f, -1, 51, 0, hm.L(100.0f) + i2, 0, 0));
        int i7 = brb.d6;
        int v02 = brb.v0(i7, wqbVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v02, co2.p(v02, 0)}));
        xt8Var.addView(view, dve.f(hm.L(16.0f), -1, 51, 0, hm.L(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.G = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{v02, co2.p(v02, 0)}));
        xt8Var.addView(view2, dve.e(-1, 24, 87));
        this.F = view;
        o();
        if (j > 0) {
            user = ye7.t1(i).Y1(Long.valueOf(j));
        } else {
            user = null;
        }
        if (!z4 && !z5 && ((N0 != null && de2.w(15, N0)) || nec.x(user))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(hm.L(25.0f));
            gradientDrawable.setColor(co2.p(v02, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(hm.L(2.0f));
            frameLayout2.setPadding(hm.L(3.0f), hm.L(3.0f), hm.L(3.0f), hm.L(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(hm.o());
            int i8 = brb.Ji;
            textView3.setTextColor(brb.v0(i8, wqbVar));
            textView3.setText(nd6.M0(2131747973, null));
            textView3.setGravity(17);
            textView3.setPadding(hm.L(20.0f), 0, hm.L(22.0f), 0);
            textView3.setCompoundDrawablePadding(hm.L(8.0f));
            Drawable mutate = activity.getDrawable(2131231180).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(brb.v0(i8, wqbVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(brb.b0(hm.L(22.0f), brb.v0(brb.Fi, wqbVar)));
            s1f.a(textView3);
            textView3.setOnClickListener(new jmb(this, ct1Var, (byte) 2));
            frameLayout2.addView(textView3, dve.c(44.0f, -2));
            xt8Var.addView(frameLayout2, dve.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout2;
        }
        xt8Var.setBackgroundColor(brb.v0(i7, wqbVar));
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
        ofFloat.addUpdateListener(new b3c(this, (byte) 1));
        this.b0.addListener(new g3c(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(r53.h);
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
        ofFloat.addUpdateListener(new b3c(this, (byte) 2));
        this.K.addListener(new g3c(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > hm.L(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.K.setDuration(j);
        this.K.setInterpolator(r53.h);
        this.K.start();
    }

    public final void b(float f) {
        srb srbVar = this.S;
        int childCount = srbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = srbVar.getChildAt(i);
            float R1 = hm.R1(0.6f, 1.0f, f);
            childAt.setScaleX(R1);
            childAt.setScaleY(R1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        d3c d3cVar = this.P;
        if (d3cVar != null) {
            hm.r(d3cVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        hm.t1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.t5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == op7.h3) {
            if (this.d) {
                n();
            }
        } else if (i == op7.l4) {
            hm.d0(this.r, new bn0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int p1 = brb.p1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(p1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        ct1 ct1Var = this.f;
        if (ct1Var != null && this.y > 0.0f) {
            ct1Var.a.A6(canvas);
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

    public final TLObject e(k3c k3cVar) {
        long n;
        ye7 t1 = ye7.t1(this.a);
        fw9 fw9Var = k3cVar.b;
        if (fw9Var != null) {
            n = fw9Var.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = k3cVar.a;
            if (tL_forumTopic != null && this.c) {
                n = fh3.n(tL_forumTopic.from_id);
            } else {
                return null;
            }
        }
        if (n >= 0) {
            return t1.Y1(Long.valueOf(n));
        }
        return t1.N0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        ye7 t1 = ye7.t1(i);
        if (j == aec.h(i).e()) {
            return nd6.M0(2131748025, null);
        }
        if (j == 2666000) {
            return nd6.M0(2131754213, null);
        }
        if (j >= 0) {
            return nec.r(t1.Y1(Long.valueOf(j)));
        }
        TLRPC.Chat N0 = t1.N0(Long.valueOf(-j));
        if (N0 != null) {
            return N0.title;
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
            s1c s1cVar = ye7.t1(this.a).h4;
            long j2 = -this.b;
            r1c r1cVar = this.Q;
            e3c e3cVar = new e3c(this, str, j, bool);
            s1cVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = s1cVar.getMessagesController().k1(-j2);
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
            if (r1cVar != null) {
                tL_messages_getForumTopics.offset_date = r1cVar.a;
                tL_messages_getForumTopics.offset_id = r1cVar.b;
                tL_messages_getForumTopics.offset_topic = r1cVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = s1cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new ta7(s1cVar, j2, e3cVar, (byte) 19));
        }
    }

    public final boolean k(k3c k3cVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = k3cVar.a;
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
        d3c d3cVar = new d3c(this, (byte) 0);
        this.P = d3cVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        hm.d3(d3cVar, j);
    }

    public final boolean m(k3c k3cVar) {
        String str;
        fw9 fw9Var = k3cVar.b;
        String str2 = "";
        if (fw9Var != null) {
            String f = f(fw9Var.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(k3cVar);
            if (e instanceof TLRPC.User) {
                str2 = nec.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = k3cVar.a;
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
        j3c j3cVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && j3cVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = j3cVar.c;
        String str4 = j3cVar.d;
        o3c o3cVar = j3cVar.e;
        long j = o3cVar.b;
        int i = o3cVar.a;
        String str5 = o3cVar.M;
        boolean z5 = o3cVar.d;
        if (TextUtils.equals(str4, str5) && o3cVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        j3cVar.d = o3cVar.M;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            l = null;
        } else {
            f = 0.0f;
            z2 = z;
            l = ye7.t1(i).h4.l(-j);
        }
        if (!z5) {
            ny0 ny0Var = o3cVar.T;
            ArrayList arrayList4 = o3cVar.U;
            if (o3cVar.g()) {
                f2 = f;
                arrayList = (ArrayList) ye7.t1(i).h4.f.f(-j);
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
            if (o3cVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && o3cVar.h()) {
                o3cVar.V = 0L;
                str = null;
                o3cVar.W = null;
                o3cVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && o3cVar.a0 > f2) {
                ja jaVar = new ja(arrayList7, arrayList5);
                z4 = true;
                l08.a(jaVar, true).c(ny0Var);
            } else {
                z4 = true;
                ny0Var.f();
            }
            o3cVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(o3cVar.M) && !o3cVar.h()) {
            arrayList2.add(new k3c(o3cVar));
        }
        if (z3) {
            ArrayList arrayList8 = ye7.t1(i).G1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                k3c k3cVar = new k3c(o3cVar);
                k3cVar.b = (fw9) obj4;
                if (!TextUtils.isEmpty(o3cVar.M) && !o3cVar.m(k3cVar)) {
                    TLObject e = o3cVar.e(k3cVar);
                    if (e instanceof TLRPC.User) {
                        str3 = nec.p((TLRPC.User) e);
                    } else if (e instanceof TLRPC.Chat) {
                        str3 = de2.K((TLRPC.Chat) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(o3cVar.M)) {
                    }
                }
                arrayList2.add(k3cVar);
            }
            j3cVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (l != null) {
                int size3 = l.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = l.get(i5);
                    i5++;
                    k3c k3cVar2 = new k3c(o3cVar);
                    k3cVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(o3cVar.M) && !o3cVar.m(k3cVar2)) {
                        TLObject e2 = o3cVar.e(k3cVar2);
                        if (e2 instanceof TLRPC.User) {
                            str2 = nec.p((TLRPC.User) e2);
                        } else if (e2 instanceof TLRPC.Chat) {
                            str2 = de2.K((TLRPC.Chat) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(o3cVar.M)) {
                        }
                    }
                    if (o3cVar.k(k3cVar2)) {
                        arrayList2.add(k3cVar2);
                        hashSet.add(Long.valueOf(k3cVar2.a()));
                    }
                }
            }
            if (o3cVar.i()) {
                ArrayList arrayList9 = o3cVar.N;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    k3c k3cVar3 = new k3c(o3cVar);
                    k3cVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (o3cVar.k(k3cVar3) && hashSet.add(Long.valueOf(k3cVar3.a()))) {
                        arrayList2.add(k3cVar3);
                    }
                }
            }
            j3cVar.E(arrayList3, z7);
        }
        this.r.post(new d3c(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 != null && (view = this.G) != null) {
            u99 u99Var = this.r;
            view2.setAlpha(Utilities.i(u99Var.computeVerticalScrollOffset() / hm.L(16.0f), 1.0f, 0.0f));
            if (this.E != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((u99Var.computeVerticalScrollRange() - u99Var.computeVerticalScrollOffset()) - u99Var.computeVerticalScrollExtent()) / hm.L(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        op7.f(i).a(this, op7.t5);
        op7.f(i).a(this, 2);
        op7.f(i).a(this, op7.h3);
        op7.e().a(this, op7.l4);
        if (g()) {
            s1c s1cVar = ye7.t1(i).h4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = s1cVar.n;
            long j2 = -j;
            if (!s1cVar.getMessagesController().C2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - s1cVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = s1cVar.getMessagesController().k1(j2);
                tL_messages_getForumTopics.limit = 1;
                s1cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new ew2(s1cVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        op7.f(i).n(this, op7.t5);
        op7.f(i).n(this, 2);
        op7.f(i).n(this, op7.h3);
        op7.e().n(this, op7.l4);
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
        WeakHashMap weakHashMap = lkc.a;
        t5d a = ekc.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.H) {
            this.H = i5;
            u99 u99Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = hm.L(8.0f) + i5;
                view.getLayoutParams().height = hm.L(64.0f) + i5;
                u99Var.setPadding(0, hm.L(4.0f), 0, hm.L(66.0f) + i5);
            } else {
                view.getLayoutParams().height = hm.L(24.0f) + i5;
                u99Var.setPadding(0, hm.L(4.0f), 0, hm.L(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        zv1 zv1Var;
        r7 p7;
        a aVar;
        WeakHashMap weakHashMap = lkc.a;
        t5d a = ekc.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = hm.H0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.I;
        xt8 xt8Var = this.h;
        if (i3 != i5) {
            this.I = i3;
            xt8Var.getLayoutParams().width = getPanelWidth();
            xt8Var.setPadding(0, 0, i3, 0);
            xt8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        ct1 ct1Var = this.f;
        if (ct1Var != null && (p7 = (zv1Var = ct1Var.a).p7()) != null) {
            aVar = ((e) zv1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((p7.getWidth() / 2.0f) + (p7.getX() + ((View) p7.getParent()).getX()))) + hm.L(31.0f));
        }
        int max = Math.max(hm.L(200.0f), Math.min(hm.L(288.0f), (size - this.I) - i4));
        if (max != this.J) {
            this.J = max;
            xt8Var.getLayoutParams().width = getPanelWidth();
            xt8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3c.onTouchEvent(android.view.MotionEvent):boolean");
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
                ofFloat.addUpdateListener(new b3c(this, (byte) 0));
                this.k0.addListener(new g3c(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(r53.h);
                this.k0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.c0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        ct1 ct1Var = this.f;
        if (ct1Var != null) {
            ct1Var.a.m1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= hm.L(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (!z) {
            hm.t1(this.w);
        }
    }
}
