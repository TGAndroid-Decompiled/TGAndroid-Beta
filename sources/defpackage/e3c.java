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
public final class e3c extends FrameLayout implements ap7 {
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
    public t2c P;
    public g1c Q;
    public boolean R;
    public final frb S;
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
    public final kqb e;
    public float e0;
    public final es1 f;
    public boolean f0;
    public boolean g0;
    public final ot8 h;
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
    public final l99 r;
    public final z2c s;
    public final EditText w;
    public final Paint x;
    public float y;

    public e3c(Activity activity, int i, long j, kqb kqbVar, final es1 es1Var) {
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
        this.J = gl.M(288.0f);
        this.M = "";
        this.N = new ArrayList();
        this.U = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(gl.M(13.0f));
        textPaint.setTypeface(gl.o());
        this.m0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.n0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.o0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.p0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.q0 = textPaint5;
        textPaint2.setTextSize(gl.M(16.0f));
        textPaint2.setTypeface(gl.o());
        textPaint3.setTextSize(gl.M(13.0f));
        textPaint4.setTextSize(gl.M(15.0f));
        ck9.p(textPaint5, gl.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = kqbVar;
        this.f = es1Var;
        TLRPC.Chat M02 = ce7.s1(i).M0(Long.valueOf(-j));
        boolean p0 = fd2.p0(M02);
        this.c = p0;
        if (j == pdc.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        ot8 ot8Var = new ot8(activity, (byte) 19);
        this.h = ot8Var;
        ot8Var.setElevation(gl.M(9.0f));
        ot8Var.setOutlineProvider(new xi((byte) 19));
        ot8Var.setClipToOutline(true);
        ot8Var.setOnTouchListener(new ltb((byte) 2));
        addView(ot8Var, que.e(288, -1, 53));
        int i3 = gl.m;
        ce7 s1 = ce7.s1(i);
        de0 de0Var = new de0(activity);
        de0Var.setRoundRadius(gl.M(20.0f));
        rb0 rb0Var = new rb0((kqb) null);
        if (z) {
            rb0Var.f(1);
            rb0Var.p = 0.75f;
            de0Var.setImageDrawable(rb0Var);
            String M03 = sc6.M0(2131745621, null);
            i2 = i3;
            M0 = sc6.G(s1.F1().j.size(), "Chats", new Object[0]);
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
                M0 = sc6.M0(2131743630, null);
            } else if (M02 != null) {
                rb0Var.p(M02);
                de0Var.g(M02, rb0Var);
                str = M02.title;
                TLRPC.ChatFull N0 = s1.N0(M02.id);
                int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                if (i4 > 0) {
                    M0 = sc6.H(',', "Members", i4);
                } else {
                    M0 = sc6.M0(2131743643, null);
                }
            } else {
                TLRPC.User X1 = s1.X1(Long.valueOf(j));
                if (X1 == null) {
                    str = "";
                } else {
                    rb0Var.q(X1);
                    de0Var.g(X1, rb0Var);
                    str = cec.r(X1);
                }
                M0 = sc6.M0(2131743643, null);
            }
        }
        wab wabVar = new wab(activity);
        int i5 = pqb.G6;
        boolean z4 = z2;
        boolean z5 = z3;
        wabVar.setBackground(pqb.Y(pqb.p1(0.06f, pqb.v0(i5, kqbVar)), 24, 24));
        wabVar.setOnClickListener(new View.OnClickListener() {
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
                        if (cv1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", cv1Var.getUserConfig().e());
                            cv1Var.presentFragment(new jn6(bundle, null));
                            return;
                        }
                        boolean p02 = fd2.p0(cv1Var.e);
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
                                o7Var.W();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = cv1Var2.j0.getPopupLayout();
                            gv5 L = gv5.L(cv1Var2, view);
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
                                            drawable2 = new j49(2131623944, gl.M(24.0f), gl.M(24.0f));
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
                                            L.a(a8Var.getIconResId(), drawable3, text, null, pqb.F8, pqb.E8, new wl1(cv1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof j49) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.F;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof a8) {
                                                    a8 a8Var2 = (a8) childAt2;
                                                    if (a8Var2.getImageView() instanceof m49) {
                                                        m49 m49Var = (m49) a8Var2.getImageView();
                                                        m49Var.setAnimation((j49) drawable3);
                                                        m49Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(a8Var.getIconResId(), drawable2, text, null, pqb.F8, pqb.E8, new fv0(a8Var, (byte) 29));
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
        ot8Var.addView(wabVar, que.f(48.0f, -1, 51, gl.M(6.0f), i2 - gl.M(1.0f), gl.M(52.0f), 0));
        wabVar.addView(de0Var, que.f(40.0f, 40, 51, gl.M(6.0f), gl.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        int v0 = pqb.v0(i5, kqbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(v0, mode));
        imageView.setBackground(pqb.f0(pqb.p1(0.06f, pqb.v0(i5, kqbVar)), 1, -1));
        imageView.setContentDescription(sc6.M0(2131754834, null));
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
                        if (cv1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", cv1Var.getUserConfig().e());
                            cv1Var.presentFragment(new jn6(bundle, null));
                            return;
                        }
                        boolean p02 = fd2.p0(cv1Var.e);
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
                                o7Var.W();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = cv1Var2.j0.getPopupLayout();
                            gv5 L = gv5.L(cv1Var2, view);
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
                                            drawable2 = new j49(2131623944, gl.M(24.0f), gl.M(24.0f));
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
                                            L.a(a8Var.getIconResId(), drawable3, text, null, pqb.F8, pqb.E8, new wl1(cv1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof j49) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.F;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof a8) {
                                                    a8 a8Var2 = (a8) childAt2;
                                                    if (a8Var2.getImageView() instanceof m49) {
                                                        m49 m49Var = (m49) a8Var2.getImageView();
                                                        m49Var.setAnimation((j49) drawable3);
                                                        m49Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(a8Var.getIconResId(), drawable2, text, null, pqb.F8, pqb.E8, new fv0(a8Var, (byte) 29));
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
        ot8Var.addView(imageView, que.f(40.0f, 40, 53, 0, gl.M(3.0f) + i2, gl.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(gl.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(pqb.v0(i5, kqbVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        wabVar.addView(textView, que.f(-2.0f, -1, 51, gl.M(58.0f), gl.M(7.0f), gl.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = pqb.y6;
        textView2.setTextColor(pqb.v0(i6, kqbVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        wabVar.addView(textView2, que.f(-2.0f, -1, 51, gl.M(58.0f), gl.M(26.0f), gl.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = gl.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new x2c(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232505);
        imageView2.setColorFilter(new PorterDuffColorFilter(pqb.v0(i6, kqbVar), mode));
        frameLayout.addView(imageView2, que.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(sc6.M0(2131745556, null));
        editText.setHintTextColor(pqb.v0(i6, kqbVar));
        editText.setTextColor(pqb.v0(i5, kqbVar));
        editText.addTextChangedListener(new si6(this, (byte) 20));
        frameLayout.addView(editText, que.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        ot8Var.addView(frameLayout, que.f(48.0f, -1, 51, gl.M(12.0f) - M, (gl.M(56.0f) + i2) - M, gl.M(8.0f) - M, 0));
        l99 l99Var = new l99(activity, kqbVar);
        this.r = l99Var;
        l99Var.setLayoutManager(new a66());
        l99Var.setPadding(0, gl.M(4.0f), 0, gl.M(8.0f));
        l99Var.setClipToPadding(false);
        l99Var.setVerticalScrollBarEnabled(false);
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        t43 t43Var = t43.h;
        ic3Var.i = t43Var;
        ic3Var.n(350L);
        ic3Var.d = (short) 160;
        l99Var.setItemAnimator(ic3Var);
        l99Var.setSelectorRadius(gl.M(16.0f));
        l99Var.setSelectorDrawableColor(pqb.p1(0.06f, pqb.v0(i5, kqbVar)));
        z2c z2cVar = new z2c(this);
        this.s = z2cVar;
        l99Var.setAdapter(z2cVar);
        l99Var.setOnItemClickListener(new l0(this, es1Var, (byte) 22));
        l99Var.setOnItemLongClickListener((b99) new kz9(this, es1Var, (byte) 16));
        l99Var.j(new y2c(this, i, j));
        ot8Var.addView(l99Var, que.f(-1.0f, -1, 119, gl.M(8.0f), gl.M(100.0f) + i2, gl.M(8.0f), 0));
        frb frbVar = new frb(activity, kqbVar, (byte) 13);
        this.S = frbVar;
        frbVar.setLayoutManager(new a66(0, false));
        frbVar.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        frbVar.setClipToPadding(false);
        frbVar.setHorizontalScrollBarEnabled(false);
        frbVar.setOverScrollMode(2);
        ic3 ic3Var2 = new ic3();
        ic3Var2.m = false;
        ic3Var2.C = false;
        ic3Var2.o(t43Var);
        ic3Var2.n(320L);
        frbVar.setItemAnimator(ic3Var2);
        ox0 ox0Var = new ox0(this, (byte) 11);
        this.T = ox0Var;
        frbVar.setAdapter(ox0Var);
        frbVar.setOnItemClickListener(new b69(this, (byte) 26));
        frbVar.setVisibility(8);
        ot8Var.addView(frbVar, que.f(36.0f, -1, 51, 0, gl.M(100.0f) + i2, 0, 0));
        int i7 = pqb.d6;
        int v02 = pqb.v0(i7, kqbVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v02, en2.o(v02, 0)}));
        ot8Var.addView(view, que.f(gl.M(16.0f), -1, 51, 0, gl.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.G = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{v02, en2.o(v02, 0)}));
        ot8Var.addView(view2, que.e(-1, 24, 87));
        this.F = view;
        o();
        if (j > 0) {
            user = ce7.s1(i).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        if (!z4 && !z5 && ((M02 != null && fd2.w(15, M02)) || cec.x(user))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(gl.M(25.0f));
            gradientDrawable.setColor(en2.o(v02, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(gl.M(2.0f));
            frameLayout2.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(gl.o());
            int i8 = pqb.Ji;
            textView3.setTextColor(pqb.v0(i8, kqbVar));
            textView3.setText(sc6.M0(2131747997, null));
            textView3.setGravity(17);
            textView3.setPadding(gl.M(20.0f), 0, gl.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(gl.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231182).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(pqb.v0(i8, kqbVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(pqb.b0(gl.M(22.0f), pqb.v0(pqb.Fi, kqbVar)));
            g1f.a(textView3);
            textView3.setOnClickListener(new slb(this, es1Var, (byte) 3));
            frameLayout2.addView(textView3, que.c(44.0f, -2));
            ot8Var.addView(frameLayout2, que.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout2;
        }
        ot8Var.setBackgroundColor(pqb.v0(i7, kqbVar));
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
        ofFloat.addUpdateListener(new r2c(this, (byte) 1));
        this.b0.addListener(new w2c(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(t43.h);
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
        ofFloat.addUpdateListener(new r2c(this, (byte) 2));
        this.K.addListener(new w2c(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > gl.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.K.setDuration(j);
        this.K.setInterpolator(t43.h);
        this.K.start();
    }

    public final void b(float f) {
        frb frbVar = this.S;
        int childCount = frbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = frbVar.getChildAt(i);
            float S1 = gl.S1(0.6f, 1.0f, f);
            childAt.setScaleX(S1);
            childAt.setScaleY(S1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        t2c t2cVar = this.P;
        if (t2cVar != null) {
            gl.r(t2cVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        gl.u1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.t5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == ep7.i3) {
            if (this.d) {
                n();
            }
        } else if (i == ep7.l4) {
            gl.e0(this.r, new bm0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int p1 = pqb.p1(this.y, 687865856);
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

    public final TLObject e(a3c a3cVar) {
        long n;
        ce7 s1 = ce7.s1(this.a);
        vv9 vv9Var = a3cVar.b;
        if (vv9Var != null) {
            n = vv9Var.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = a3cVar.a;
            if (tL_forumTopic != null && this.c) {
                n = fg3.n(tL_forumTopic.from_id);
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
        ce7 s1 = ce7.s1(i);
        if (j == pdc.h(i).e()) {
            return sc6.M0(2131748049, null);
        }
        if (j == 2666000) {
            return sc6.M0(2131754237, null);
        }
        if (j >= 0) {
            return cec.r(s1.X1(Long.valueOf(j)));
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
            h1c h1cVar = ce7.s1(this.a).h4;
            long j2 = -this.b;
            g1c g1cVar = this.Q;
            u2c u2cVar = new u2c(this, str, j, bool);
            h1cVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = h1cVar.getMessagesController().j1(-j2);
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
            if (g1cVar != null) {
                tL_messages_getForumTopics.offset_date = g1cVar.a;
                tL_messages_getForumTopics.offset_id = g1cVar.b;
                tL_messages_getForumTopics.offset_topic = g1cVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = h1cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new w97(h1cVar, j2, u2cVar, (byte) 19));
        }
    }

    public final boolean k(a3c a3cVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = a3cVar.a;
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
        t2c t2cVar = new t2c(this, (byte) 0);
        this.P = t2cVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        gl.e3(t2cVar, j);
    }

    public final boolean m(a3c a3cVar) {
        String str;
        vv9 vv9Var = a3cVar.b;
        String str2 = "";
        if (vv9Var != null) {
            String f = f(vv9Var.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(a3cVar);
            if (e instanceof TLRPC.User) {
                str2 = cec.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = a3cVar.a;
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
        z2c z2cVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && z2cVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = z2cVar.c;
        String str4 = z2cVar.d;
        e3c e3cVar = z2cVar.e;
        long j = e3cVar.b;
        int i = e3cVar.a;
        String str5 = e3cVar.M;
        boolean z5 = e3cVar.d;
        if (TextUtils.equals(str4, str5) && e3cVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        z2cVar.d = e3cVar.M;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            l = null;
        } else {
            f = 0.0f;
            z2 = z;
            l = ce7.s1(i).h4.l(-j);
        }
        if (!z5) {
            ox0 ox0Var = e3cVar.T;
            ArrayList arrayList4 = e3cVar.U;
            if (e3cVar.g()) {
                f2 = f;
                arrayList = (ArrayList) ce7.s1(i).h4.f.f(-j);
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
            if (e3cVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && e3cVar.h()) {
                e3cVar.V = 0L;
                str = null;
                e3cVar.W = null;
                e3cVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && e3cVar.a0 > f2) {
                ia iaVar = new ia(arrayList7, arrayList5);
                z4 = true;
                zz7.a(iaVar, true).c(ox0Var);
            } else {
                z4 = true;
                ox0Var.f();
            }
            e3cVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(e3cVar.M) && !e3cVar.h()) {
            arrayList2.add(new a3c(e3cVar));
        }
        if (z3) {
            ArrayList arrayList8 = ce7.s1(i).F1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                a3c a3cVar = new a3c(e3cVar);
                a3cVar.b = (vv9) obj4;
                if (!TextUtils.isEmpty(e3cVar.M) && !e3cVar.m(a3cVar)) {
                    TLObject e = e3cVar.e(a3cVar);
                    if (e instanceof TLRPC.User) {
                        str3 = cec.p((TLRPC.User) e);
                    } else if (e instanceof TLRPC.Chat) {
                        str3 = fd2.K((TLRPC.Chat) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(e3cVar.M)) {
                    }
                }
                arrayList2.add(a3cVar);
            }
            z2cVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (l != null) {
                int size3 = l.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = l.get(i5);
                    i5++;
                    a3c a3cVar2 = new a3c(e3cVar);
                    a3cVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(e3cVar.M) && !e3cVar.m(a3cVar2)) {
                        TLObject e2 = e3cVar.e(a3cVar2);
                        if (e2 instanceof TLRPC.User) {
                            str2 = cec.p((TLRPC.User) e2);
                        } else if (e2 instanceof TLRPC.Chat) {
                            str2 = fd2.K((TLRPC.Chat) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(e3cVar.M)) {
                        }
                    }
                    if (e3cVar.k(a3cVar2)) {
                        arrayList2.add(a3cVar2);
                        hashSet.add(Long.valueOf(a3cVar2.a()));
                    }
                }
            }
            if (e3cVar.i()) {
                ArrayList arrayList9 = e3cVar.N;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    a3c a3cVar3 = new a3c(e3cVar);
                    a3cVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (e3cVar.k(a3cVar3) && hashSet.add(Long.valueOf(a3cVar3.a()))) {
                        arrayList2.add(a3cVar3);
                    }
                }
            }
            z2cVar.E(arrayList3, z7);
        }
        this.r.post(new t2c(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 != null && (view = this.G) != null) {
            l99 l99Var = this.r;
            view2.setAlpha(Utilities.i(l99Var.computeVerticalScrollOffset() / gl.M(16.0f), 1.0f, 0.0f));
            if (this.E != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((l99Var.computeVerticalScrollRange() - l99Var.computeVerticalScrollOffset()) - l99Var.computeVerticalScrollExtent()) / gl.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ep7.f(i).a(this, ep7.t5);
        ep7.f(i).a(this, 2);
        ep7.f(i).a(this, ep7.i3);
        ep7.e().a(this, ep7.l4);
        if (g()) {
            h1c h1cVar = ce7.s1(i).h4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = h1cVar.n;
            long j2 = -j;
            if (!h1cVar.getMessagesController().B2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - h1cVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = h1cVar.getMessagesController().j1(j2);
                tL_messages_getForumTopics.limit = 1;
                h1cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new hv2(h1cVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ep7.f(i).n(this, ep7.t5);
        ep7.f(i).n(this, 2);
        ep7.f(i).n(this, ep7.i3);
        ep7.e().n(this, ep7.l4);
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
        WeakHashMap weakHashMap = zjc.a;
        i5d a = sjc.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.H) {
            this.H = i5;
            l99 l99Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = gl.M(8.0f) + i5;
                view.getLayoutParams().height = gl.M(64.0f) + i5;
                l99Var.setPadding(0, gl.M(4.0f), 0, gl.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = gl.M(24.0f) + i5;
                l99Var.setPadding(0, gl.M(4.0f), 0, gl.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        cv1 cv1Var;
        r7 o7;
        a aVar;
        WeakHashMap weakHashMap = zjc.a;
        i5d a = sjc.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = gl.I0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.I;
        ot8 ot8Var = this.h;
        if (i3 != i5) {
            this.I = i3;
            ot8Var.getLayoutParams().width = getPanelWidth();
            ot8Var.setPadding(0, 0, i3, 0);
            ot8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        es1 es1Var = this.f;
        if (es1Var != null && (o7 = (cv1Var = es1Var.a).o7()) != null) {
            aVar = ((e) cv1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((o7.getWidth() / 2.0f) + (o7.getX() + ((View) o7.getParent()).getX()))) + gl.M(31.0f));
        }
        int max = Math.max(gl.M(200.0f), Math.min(gl.M(288.0f), (size - this.I) - i4));
        if (max != this.J) {
            this.J = max;
            ot8Var.getLayoutParams().width = getPanelWidth();
            ot8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e3c.onTouchEvent(android.view.MotionEvent):boolean");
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
                ofFloat.addUpdateListener(new r2c(this, (byte) 0));
                this.k0.addListener(new w2c(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(t43.h);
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
        if (Math.abs(f) <= gl.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (!z) {
            gl.u1(this.w);
        }
    }
}
