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
public final class lac extends FrameLayout implements kv7 {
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
    public bac P;
    public r8c Q;
    public boolean R;
    public final lyb S;
    public final wy0 T;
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
    public final rxb e;
    public float e0;
    public final kt1 f;
    public boolean f0;
    public boolean g0;
    public final e09 h;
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
    public final ag9 r;
    public final gac s;
    public final EditText w;
    public final Paint x;
    public float y;

    public lac(Activity activity, int i, long j, rxb rxbVar, final kt1 kt1Var) {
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
        this.J = bm.M(288.0f);
        this.M = "";
        this.N = new ArrayList();
        this.U = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setTypeface(bm.o());
        this.m0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.n0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.o0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.p0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.q0 = textPaint5;
        textPaint2.setTextSize(bm.M(16.0f));
        textPaint2.setTypeface(bm.o());
        textPaint3.setTextSize(bm.M(13.0f));
        textPaint4.setTextSize(bm.M(15.0f));
        ms9.o(textPaint5, bm.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = rxbVar;
        this.f = kt1Var;
        TLRPC.Chat M02 = ij7.s1(i).M0(Long.valueOf(-j));
        boolean p0 = bf2.p0(M02);
        this.c = p0;
        if (j == wkc.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        e09 e09Var = new e09(activity, (byte) 19);
        this.h = e09Var;
        e09Var.setElevation(bm.M(9.0f));
        e09Var.setOutlineProvider(new sj((byte) 19));
        e09Var.setClipToOutline(true);
        e09Var.setOnTouchListener(new y52((byte) 28));
        addView(e09Var, x2f.e(288, -1, 53));
        int i3 = bm.m;
        ij7 s1 = ij7.s1(i);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(20.0f));
        ad0 ad0Var = new ad0((rxb) null);
        if (z) {
            ad0Var.f(1);
            ad0Var.p = 0.75f;
            mf0Var.setImageDrawable(ad0Var);
            String M03 = fi6.M0(2131745541, null);
            i2 = i3;
            M0 = fi6.G(s1.F1().j.size(), "Chats", new Object[0]);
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
                    ad0Var.p(chat);
                    mf0Var.g(chat, ad0Var);
                    str = chat.title;
                }
                M0 = fi6.M0(2131743541, null);
            } else if (M02 != null) {
                ad0Var.p(M02);
                mf0Var.g(M02, ad0Var);
                str = M02.title;
                TLRPC.ChatFull N0 = s1.N0(M02.id);
                int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                if (i4 > 0) {
                    M0 = fi6.H(',', "Members", i4);
                } else {
                    M0 = fi6.M0(2131743554, null);
                }
            } else {
                TLRPC.User X1 = s1.X1(Long.valueOf(j));
                if (X1 == null) {
                    str = "";
                } else {
                    ad0Var.q(X1);
                    mf0Var.g(X1, ad0Var);
                    str = klc.r(X1);
                }
                M0 = fi6.M0(2131743554, null);
            }
        }
        bib bibVar = new bib(activity);
        int i5 = vxb.A6;
        boolean z4 = z2;
        boolean z5 = z3;
        bibVar.setBackground(vxb.V(vxb.p1(0.06f, vxb.u0(i5, rxbVar)), 24, 24));
        bibVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                kt1 kt1Var2 = kt1Var;
                switch (b) {
                    case 0:
                        gw1 gw1Var = kt1Var2.a;
                        gw1Var.n0.d();
                        if (gw1Var.Z7()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", gw1Var.getUserConfig().e());
                            gw1Var.presentFragment(new us6(bundle, null));
                            return;
                        }
                        boolean p02 = bf2.p0(gw1Var.e);
                        TLRPC.Chat chat2 = gw1Var.e;
                        if (p02) {
                            gw1Var.presentFragment(ProfileActivity.b3(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            gw1Var.presentFragment(ProfileActivity.b3(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = gw1Var.f;
                            if (user2 != null) {
                                gw1Var.presentFragment(ProfileActivity.b3(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        gw1 gw1Var2 = kt1Var2.a;
                        t7 t7Var = gw1Var2.j0;
                        if (t7Var != null && gw1Var2.n0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.R;
                            if (q7Var != null) {
                                q7Var.B();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = gw1Var2.j0.getPopupLayout();
                            q06 L = q06.L(gw1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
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
                                            drawable2 = new ab9(2131623944, bm.M(24.0f), bm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = gw1Var2.t1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (gw1Var2.getMessagesController().p2(gw1Var2.l6, gw1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new oo1(gw1Var2, (byte) 9), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new hk1(gw1Var2, L, (byte) 8), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, vxb.z8, vxb.y8, new dn1(gw1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof ab9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof db9) {
                                                        db9 db9Var = (db9) c8Var2.getImageView();
                                                        db9Var.setAnimation((ab9) drawable3);
                                                        db9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, vxb.z8, vxb.y8, new hp1(c8Var, (byte) 1));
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
        e09Var.addView(bibVar, x2f.f(48.0f, -1, 51, bm.M(6.0f), i2 - bm.M(1.0f), bm.M(52.0f), 0));
        bibVar.addView(mf0Var, x2f.f(40.0f, 40, 51, bm.M(6.0f), bm.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        int u0 = vxb.u0(i5, rxbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        imageView.setBackground(vxb.c0(vxb.p1(0.06f, vxb.u0(i5, rxbVar)), 1, -1));
        imageView.setContentDescription(fi6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                kt1 kt1Var2 = kt1Var;
                switch (b) {
                    case 0:
                        gw1 gw1Var = kt1Var2.a;
                        gw1Var.n0.d();
                        if (gw1Var.Z7()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", gw1Var.getUserConfig().e());
                            gw1Var.presentFragment(new us6(bundle, null));
                            return;
                        }
                        boolean p02 = bf2.p0(gw1Var.e);
                        TLRPC.Chat chat2 = gw1Var.e;
                        if (p02) {
                            gw1Var.presentFragment(ProfileActivity.b3(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            gw1Var.presentFragment(ProfileActivity.b3(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = gw1Var.f;
                            if (user2 != null) {
                                gw1Var.presentFragment(ProfileActivity.b3(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        gw1 gw1Var2 = kt1Var2.a;
                        t7 t7Var = gw1Var2.j0;
                        if (t7Var != null && gw1Var2.n0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.R;
                            if (q7Var != null) {
                                q7Var.B();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = gw1Var2.j0.getPopupLayout();
                            q06 L = q06.L(gw1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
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
                                            drawable2 = new ab9(2131623944, bm.M(24.0f), bm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = gw1Var2.t1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (gw1Var2.getMessagesController().p2(gw1Var2.l6, gw1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new oo1(gw1Var2, (byte) 9), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new hk1(gw1Var2, L, (byte) 8), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, vxb.z8, vxb.y8, new dn1(gw1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof ab9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof db9) {
                                                        db9 db9Var = (db9) c8Var2.getImageView();
                                                        db9Var.setAnimation((ab9) drawable3);
                                                        db9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, vxb.z8, vxb.y8, new hp1(c8Var, (byte) 1));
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
        e09Var.addView(imageView, x2f.f(40.0f, 40, 53, 0, bm.M(3.0f) + i2, bm.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(vxb.u0(i5, rxbVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        bibVar.addView(textView, x2f.f(-2.0f, -1, 51, bm.M(58.0f), bm.M(7.0f), bm.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = vxb.s6;
        textView2.setTextColor(vxb.u0(i6, rxbVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        bibVar.addView(textView2, x2f.f(-2.0f, -1, 51, bm.M(58.0f), bm.M(26.0f), bm.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new eac(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232512);
        imageView2.setColorFilter(new PorterDuffColorFilter(vxb.u0(i6, rxbVar), mode));
        frameLayout.addView(imageView2, x2f.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(fi6.M0(2131745476, null));
        editText.setHintTextColor(vxb.u0(i6, rxbVar));
        editText.setTextColor(vxb.u0(i5, rxbVar));
        editText.addTextChangedListener(new nm6(this, (byte) 22));
        frameLayout.addView(editText, x2f.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        e09Var.addView(frameLayout, x2f.f(48.0f, -1, 51, bm.M(12.0f) - M, (bm.M(56.0f) + i2) - M, bm.M(8.0f) - M, 0));
        ag9 ag9Var = new ag9(activity, rxbVar);
        this.r = ag9Var;
        ag9Var.setLayoutManager(new lb6());
        ag9Var.setPadding(0, bm.M(4.0f), 0, bm.M(8.0f));
        ag9Var.setClipToPadding(false);
        ag9Var.setVerticalScrollBarEnabled(false);
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        f73 f73Var = f73.h;
        ve3Var.i = f73Var;
        ve3Var.n(350L);
        ve3Var.d = (short) 160;
        ag9Var.setItemAnimator(ve3Var);
        ag9Var.setSelectorRadius(bm.M(16.0f));
        ag9Var.setSelectorDrawableColor(vxb.p1(0.06f, vxb.u0(i5, rxbVar)));
        gac gacVar = new gac(this);
        this.s = gacVar;
        ag9Var.setAdapter(gacVar);
        ag9Var.setOnItemClickListener(new l0(this, kt1Var, (byte) 22));
        ag9Var.setOnItemLongClickListener((qf9) new u0a(this, kt1Var, (byte) 19));
        ag9Var.k(new fac(this, i, j));
        e09Var.addView(ag9Var, x2f.f(-1.0f, -1, 119, bm.M(8.0f), bm.M(100.0f) + i2, bm.M(8.0f), 0));
        lyb lybVar = new lyb(activity, rxbVar, (byte) 13);
        this.S = lybVar;
        lybVar.setLayoutManager(new lb6(0, false));
        lybVar.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        lybVar.setClipToPadding(false);
        lybVar.setHorizontalScrollBarEnabled(false);
        lybVar.setOverScrollMode(2);
        ve3 ve3Var2 = new ve3();
        ve3Var2.m = false;
        ve3Var2.C = false;
        ve3Var2.o(f73Var);
        ve3Var2.n(320L);
        lybVar.setItemAnimator(ve3Var2);
        wy0 wy0Var = new wy0(this, (byte) 11);
        this.T = wy0Var;
        lybVar.setAdapter(wy0Var);
        lybVar.setOnItemClickListener(new dc9(this, (byte) 27));
        lybVar.setVisibility(8);
        e09Var.addView(lybVar, x2f.f(36.0f, -1, 51, 0, bm.M(100.0f) + i2, 0, 0));
        int i7 = vxb.X5;
        int u02 = vxb.u0(i7, rxbVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u02, hp2.o(u02, 0)}));
        e09Var.addView(view, x2f.f(bm.M(16.0f), -1, 51, 0, bm.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.G = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{u02, hp2.o(u02, 0)}));
        e09Var.addView(view2, x2f.e(-1, 24, 87));
        this.F = view;
        o();
        if (j > 0) {
            user = ij7.s1(i).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        if (!z4 && !z5 && ((M02 != null && bf2.w(15, M02)) || klc.x(user))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(bm.M(25.0f));
            gradientDrawable.setColor(hp2.o(u02, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(bm.M(2.0f));
            frameLayout2.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(bm.o());
            int i8 = vxb.Bi;
            textView3.setTextColor(vxb.u0(i8, rxbVar));
            textView3.setText(fi6.M0(2131747962, null));
            textView3.setGravity(17);
            textView3.setPadding(bm.M(20.0f), 0, bm.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(bm.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231182).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(vxb.u0(i8, rxbVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(vxb.Y(bm.M(22.0f), vxb.u0(vxb.xi, rxbVar)));
            h9f.a(textView3);
            textView3.setOnClickListener(new yrb(this, kt1Var, (byte) 5));
            frameLayout2.addView(textView3, x2f.c(44.0f, -2));
            e09Var.addView(frameLayout2, x2f.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout2;
        }
        e09Var.setBackgroundColor(vxb.u0(i7, rxbVar));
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
        ofFloat.addUpdateListener(new z9c(this, (byte) 1));
        this.b0.addListener(new dac(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(f73.h);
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
        ofFloat.addUpdateListener(new z9c(this, (byte) 2));
        this.K.addListener(new dac(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > bm.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.K.setDuration(j);
        this.K.setInterpolator(f73.h);
        this.K.start();
    }

    public final void b(float f) {
        lyb lybVar = this.S;
        int childCount = lybVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = lybVar.getChildAt(i);
            float U1 = bm.U1(0.6f, 1.0f, f);
            childAt.setScaleX(U1);
            childAt.setScaleY(U1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        bac bacVar = this.P;
        if (bacVar != null) {
            bm.r(bacVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        bm.w1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.v5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == ov7.j3) {
            if (this.d) {
                n();
            }
        } else if (i == ov7.n4) {
            bm.e0(this.r, new jn0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int p1 = vxb.p1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(p1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        kt1 kt1Var = this.f;
        if (kt1Var != null && this.y > 0.0f) {
            kt1Var.a.z6(canvas);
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

    public final TLObject e(hac hacVar) {
        long n;
        ij7 s1 = ij7.s1(this.a);
        g2a g2aVar = hacVar.b;
        if (g2aVar != null) {
            n = g2aVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = hacVar.a;
            if (tL_forumTopic != null && this.c) {
                n = ri3.n(tL_forumTopic.from_id);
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
        ij7 s1 = ij7.s1(i);
        if (j == wkc.h(i).e()) {
            return fi6.M0(2131748014, null);
        }
        if (j == 2666000) {
            return fi6.M0(2131754237, null);
        }
        if (j >= 0) {
            return klc.r(s1.X1(Long.valueOf(j)));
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
            s8c s8cVar = ij7.s1(this.a).j4;
            long j2 = -this.b;
            r8c r8cVar = this.Q;
            aac aacVar = new aac(this, str, j, bool);
            s8cVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = s8cVar.getMessagesController().j1(-j2);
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
            if (r8cVar != null) {
                tL_messages_getForumTopics.offset_date = r8cVar.a;
                tL_messages_getForumTopics.offset_id = r8cVar.b;
                tL_messages_getForumTopics.offset_topic = r8cVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = s8cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new af7(s8cVar, j2, aacVar, (byte) 19));
        }
    }

    public final boolean k(hac hacVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = hacVar.a;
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
        bac bacVar = new bac(this, (byte) 0);
        this.P = bacVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        bm.g3(bacVar, j);
    }

    public final boolean m(hac hacVar) {
        String str;
        g2a g2aVar = hacVar.b;
        String str2 = "";
        if (g2aVar != null) {
            String f = f(g2aVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(hacVar);
            if (e instanceof TLRPC.User) {
                str2 = klc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = hacVar.a;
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
        gac gacVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && gacVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = gacVar.c;
        String str4 = gacVar.d;
        lac lacVar = gacVar.e;
        long j = lacVar.b;
        int i = lacVar.a;
        String str5 = lacVar.M;
        boolean z5 = lacVar.d;
        if (TextUtils.equals(str4, str5) && lacVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        gacVar.d = lacVar.M;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            l = null;
        } else {
            f = 0.0f;
            z2 = z;
            l = ij7.s1(i).j4.l(-j);
        }
        if (!z5) {
            wy0 wy0Var = lacVar.T;
            ArrayList arrayList4 = lacVar.U;
            if (lacVar.g()) {
                f2 = f;
                arrayList = (ArrayList) ij7.s1(i).j4.f.f(-j);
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
            if (lacVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && lacVar.h()) {
                lacVar.V = 0L;
                str = null;
                lacVar.W = null;
                lacVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && lacVar.a0 > f2) {
                ma maVar = new ma(arrayList7, arrayList5);
                z4 = true;
                n68.a(maVar, true).c(wy0Var);
            } else {
                z4 = true;
                wy0Var.f();
            }
            lacVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(lacVar.M) && !lacVar.h()) {
            arrayList2.add(new hac(lacVar));
        }
        if (z3) {
            ArrayList arrayList8 = ij7.s1(i).F1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                hac hacVar = new hac(lacVar);
                hacVar.b = (g2a) obj4;
                if (!TextUtils.isEmpty(lacVar.M) && !lacVar.m(hacVar)) {
                    TLObject e = lacVar.e(hacVar);
                    if (e instanceof TLRPC.User) {
                        str3 = klc.p((TLRPC.User) e);
                    } else if (e instanceof TLRPC.Chat) {
                        str3 = bf2.K((TLRPC.Chat) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(lacVar.M)) {
                    }
                }
                arrayList2.add(hacVar);
            }
            gacVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (l != null) {
                int size3 = l.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = l.get(i5);
                    i5++;
                    hac hacVar2 = new hac(lacVar);
                    hacVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(lacVar.M) && !lacVar.m(hacVar2)) {
                        TLObject e2 = lacVar.e(hacVar2);
                        if (e2 instanceof TLRPC.User) {
                            str2 = klc.p((TLRPC.User) e2);
                        } else if (e2 instanceof TLRPC.Chat) {
                            str2 = bf2.K((TLRPC.Chat) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(lacVar.M)) {
                        }
                    }
                    if (lacVar.k(hacVar2)) {
                        arrayList2.add(hacVar2);
                        hashSet.add(Long.valueOf(hacVar2.a()));
                    }
                }
            }
            if (lacVar.i()) {
                ArrayList arrayList9 = lacVar.N;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    hac hacVar3 = new hac(lacVar);
                    hacVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (lacVar.k(hacVar3) && hashSet.add(Long.valueOf(hacVar3.a()))) {
                        arrayList2.add(hacVar3);
                    }
                }
            }
            gacVar.E(arrayList3, z7);
        }
        this.r.post(new bac(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 != null && (view = this.G) != null) {
            ag9 ag9Var = this.r;
            view2.setAlpha(Utilities.i(ag9Var.computeVerticalScrollOffset() / bm.M(16.0f), 1.0f, 0.0f));
            if (this.E != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((ag9Var.computeVerticalScrollRange() - ag9Var.computeVerticalScrollOffset()) - ag9Var.computeVerticalScrollExtent()) / bm.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ov7.f(i).a(this, ov7.v5);
        ov7.f(i).a(this, 2);
        ov7.f(i).a(this, ov7.j3);
        ov7.e().a(this, ov7.n4);
        if (g()) {
            s8c s8cVar = ij7.s1(i).j4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = s8cVar.n;
            long j2 = -j;
            if (!s8cVar.getMessagesController().B2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - s8cVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = s8cVar.getMessagesController().j1(j2);
                tL_messages_getForumTopics.limit = 1;
                s8cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new qx2(s8cVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ov7.f(i).n(this, ov7.v5);
        ov7.f(i).n(this, 2);
        ov7.f(i).n(this, ov7.j3);
        ov7.e().n(this, ov7.n4);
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
        WeakHashMap weakHashMap = jrc.a;
        edd a = crc.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.H) {
            this.H = i5;
            ag9 ag9Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = bm.M(8.0f) + i5;
                view.getLayoutParams().height = bm.M(64.0f) + i5;
                ag9Var.setPadding(0, bm.M(4.0f), 0, bm.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = bm.M(24.0f) + i5;
                ag9Var.setPadding(0, bm.M(4.0f), 0, bm.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        gw1 gw1Var;
        t7 m7;
        a aVar;
        WeakHashMap weakHashMap = jrc.a;
        edd a = crc.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = bm.I0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.I;
        e09 e09Var = this.h;
        if (i3 != i5) {
            this.I = i3;
            e09Var.getLayoutParams().width = getPanelWidth();
            e09Var.setPadding(0, 0, i3, 0);
            e09Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        kt1 kt1Var = this.f;
        if (kt1Var != null && (m7 = (gw1Var = kt1Var.a).m7()) != null) {
            aVar = ((e) gw1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((m7.getWidth() / 2.0f) + (m7.getX() + ((View) m7.getParent()).getX()))) + bm.M(31.0f));
        }
        int max = Math.max(bm.M(200.0f), Math.min(bm.M(288.0f), (size - this.I) - i4));
        if (max != this.J) {
            this.J = max;
            e09Var.getLayoutParams().width = getPanelWidth();
            e09Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lac.onTouchEvent(android.view.MotionEvent):boolean");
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
                ofFloat.addUpdateListener(new z9c(this, (byte) 0));
                this.k0.addListener(new dac(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(f73.h);
                this.k0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.c0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        kt1 kt1Var = this.f;
        if (kt1Var != null) {
            kt1Var.a.m1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= bm.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (!z) {
            bm.w1(this.w);
        }
    }
}
