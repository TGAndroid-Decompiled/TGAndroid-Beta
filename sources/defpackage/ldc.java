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
public final class ldc extends FrameLayout implements tw7 {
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
    public bdc P;
    public rbc Q;
    public boolean R;
    public final f1c S;
    public final sy0 T;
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
    public final k0c e;
    public float e0;
    public final et1 f;
    public boolean f0;
    public boolean g0;
    public final y19 h;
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
    public final bi9 r;
    public final gdc s;
    public final EditText w;
    public final Paint x;
    public float y;

    public ldc(Activity activity, int i, long j, k0c k0cVar, final et1 et1Var) {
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
        nu9.p(textPaint5, bm.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = k0cVar;
        this.f = et1Var;
        TLRPC.Chat M02 = pk7.u1(i).M0(Long.valueOf(-j));
        boolean p0 = bf2.p0(M02);
        this.c = p0;
        if (j == znc.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        y19 y19Var = new y19(activity, (byte) 18);
        this.h = y19Var;
        y19Var.setElevation(bm.M(9.0f));
        y19Var.setOutlineProvider(new sj((byte) 19));
        y19Var.setClipToOutline(true);
        y19Var.setOnTouchListener(new s52((byte) 28));
        addView(y19Var, o6f.e(288, -1, 53));
        int i3 = bm.m;
        pk7 u1 = pk7.u1(i);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(20.0f));
        ad0 ad0Var = new ad0((k0c) null);
        if (z) {
            ad0Var.f(1);
            ad0Var.p = 0.75f;
            mf0Var.setImageDrawable(ad0Var);
            String M03 = wi6.M0(2131745491, null);
            i2 = i3;
            M0 = wi6.G(u1.H1().j.size(), "Chats", new Object[0]);
            z2 = p0;
            z3 = z;
            str = M03;
        } else {
            i2 = i3;
            z2 = p0;
            z3 = z;
            if (p0) {
                if (M02 != null) {
                    chat = u1.M0(Long.valueOf(M02.linked_monoforum_id));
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
                M0 = wi6.M0(2131743460, null);
            } else if (M02 != null) {
                ad0Var.p(M02);
                mf0Var.g(M02, ad0Var);
                str = M02.title;
                TLRPC.ChatFull N0 = u1.N0(M02.id);
                int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                if (i4 > 0) {
                    M0 = wi6.H(',', "Members", i4);
                } else {
                    M0 = wi6.M0(2131743473, null);
                }
            } else {
                TLRPC.User Z1 = u1.Z1(Long.valueOf(j));
                if (Z1 == null) {
                    str = "";
                } else {
                    ad0Var.q(Z1);
                    mf0Var.g(Z1, ad0Var);
                    str = moc.r(Z1);
                }
                M0 = wi6.M0(2131743473, null);
            }
        }
        lnb lnbVar = new lnb(activity);
        int i5 = p0c.A6;
        boolean z4 = z2;
        boolean z5 = z3;
        lnbVar.setBackground(p0c.W(p0c.p1(0.06f, p0c.u0(i5, k0cVar)), 24, 24));
        lnbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                et1 et1Var2 = et1Var;
                switch (b) {
                    case 0:
                        zv1 zv1Var = et1Var2.a;
                        zv1Var.o0.d();
                        if (zv1Var.b8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", zv1Var.getUserConfig().e());
                            zv1Var.presentFragment(new bu6(bundle, null));
                            return;
                        }
                        boolean p02 = bf2.p0(zv1Var.e);
                        TLRPC.Chat chat2 = zv1Var.e;
                        if (p02) {
                            zv1Var.presentFragment(ProfileActivity.d3(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            zv1Var.presentFragment(ProfileActivity.d3(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = zv1Var.f;
                            if (user2 != null) {
                                zv1Var.presentFragment(ProfileActivity.d3(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        zv1 zv1Var2 = et1Var2.a;
                        t7 t7Var = zv1Var2.k0;
                        if (t7Var != null && zv1Var2.o0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.R;
                            if (q7Var != null) {
                                q7Var.N();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = zv1Var2.k0.getPopupLayout();
                            g16 L = g16.L(zv1Var2, view);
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
                                            drawable2 = new cd9(2131623944, bm.M(24.0f), bm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = zv1Var2.u1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (zv1Var2.getMessagesController().r2(zv1Var2.m6, zv1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new ko1(zv1Var2, (byte) 10), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new ek1(zv1Var2, L, (byte) 8), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, p0c.z8, p0c.y8, new zm1(zv1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof cd9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof fd9) {
                                                        fd9 fd9Var = (fd9) c8Var2.getImageView();
                                                        fd9Var.setAnimation((cd9) drawable3);
                                                        fd9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, p0c.z8, p0c.y8, new ep1(c8Var, (byte) 1));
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
        y19Var.addView(lnbVar, o6f.f(48.0f, -1, 51, bm.M(6.0f), i2 - bm.M(1.0f), bm.M(52.0f), 0));
        lnbVar.addView(mf0Var, o6f.f(40.0f, 40, 51, bm.M(6.0f), bm.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231252);
        int u0 = p0c.u0(i5, k0cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        imageView.setBackground(p0c.d0(p0c.p1(0.06f, p0c.u0(i5, k0cVar)), 1, -1));
        imageView.setContentDescription(wi6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                et1 et1Var2 = et1Var;
                switch (b) {
                    case 0:
                        zv1 zv1Var = et1Var2.a;
                        zv1Var.o0.d();
                        if (zv1Var.b8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", zv1Var.getUserConfig().e());
                            zv1Var.presentFragment(new bu6(bundle, null));
                            return;
                        }
                        boolean p02 = bf2.p0(zv1Var.e);
                        TLRPC.Chat chat2 = zv1Var.e;
                        if (p02) {
                            zv1Var.presentFragment(ProfileActivity.d3(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            zv1Var.presentFragment(ProfileActivity.d3(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = zv1Var.f;
                            if (user2 != null) {
                                zv1Var.presentFragment(ProfileActivity.d3(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        zv1 zv1Var2 = et1Var2.a;
                        t7 t7Var = zv1Var2.k0;
                        if (t7Var != null && zv1Var2.o0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.R;
                            if (q7Var != null) {
                                q7Var.N();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = zv1Var2.k0.getPopupLayout();
                            g16 L = g16.L(zv1Var2, view);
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
                                            drawable2 = new cd9(2131623944, bm.M(24.0f), bm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = zv1Var2.u1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (zv1Var2.getMessagesController().r2(zv1Var2.m6, zv1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new ko1(zv1Var2, (byte) 10), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new ek1(zv1Var2, L, (byte) 8), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, p0c.z8, p0c.y8, new zm1(zv1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof cd9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof fd9) {
                                                        fd9 fd9Var = (fd9) c8Var2.getImageView();
                                                        fd9Var.setAnimation((cd9) drawable3);
                                                        fd9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, p0c.z8, p0c.y8, new ep1(c8Var, (byte) 1));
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
        y19Var.addView(imageView, o6f.f(40.0f, 40, 53, 0, bm.M(3.0f) + i2, bm.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(p0c.u0(i5, k0cVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        lnbVar.addView(textView, o6f.f(-2.0f, -1, 51, bm.M(58.0f), bm.M(7.0f), bm.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = p0c.s6;
        textView2.setTextColor(p0c.u0(i6, k0cVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        lnbVar.addView(textView2, o6f.f(-2.0f, -1, 51, bm.M(58.0f), bm.M(26.0f), bm.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new edc(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232516);
        imageView2.setColorFilter(new PorterDuffColorFilter(p0c.u0(i6, k0cVar), mode));
        frameLayout.addView(imageView2, o6f.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(wi6.M0(2131745426, null));
        editText.setHintTextColor(p0c.u0(i6, k0cVar));
        editText.setTextColor(p0c.u0(i5, k0cVar));
        editText.addTextChangedListener(new fn6(this, (byte) 22));
        frameLayout.addView(editText, o6f.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        y19Var.addView(frameLayout, o6f.f(48.0f, -1, 51, bm.M(12.0f) - M, (bm.M(56.0f) + i2) - M, bm.M(8.0f) - M, 0));
        bi9 bi9Var = new bi9(activity, k0cVar);
        this.r = bi9Var;
        bi9Var.setLayoutManager(new cc6());
        bi9Var.setPadding(0, bm.M(4.0f), 0, bm.M(8.0f));
        bi9Var.setClipToPadding(false);
        bi9Var.setVerticalScrollBarEnabled(false);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        a73 a73Var = a73.h;
        qe3Var.i = a73Var;
        qe3Var.n(350L);
        qe3Var.d = (short) 160;
        bi9Var.setItemAnimator(qe3Var);
        bi9Var.setSelectorRadius(bm.M(16.0f));
        bi9Var.setSelectorDrawableColor(p0c.p1(0.06f, p0c.u0(i5, k0cVar)));
        gdc gdcVar = new gdc(this);
        this.s = gdcVar;
        bi9Var.setAdapter(gdcVar);
        bi9Var.setOnItemClickListener(new l0(this, et1Var, (byte) 22));
        bi9Var.setOnItemLongClickListener((rh9) new n2a(this, et1Var, (byte) 19));
        bi9Var.l(new fdc(this, i, j));
        y19Var.addView(bi9Var, o6f.f(-1.0f, -1, 119, bm.M(8.0f), bm.M(100.0f) + i2, bm.M(8.0f), 0));
        f1c f1cVar = new f1c(activity, k0cVar, (byte) 13);
        this.S = f1cVar;
        f1cVar.setLayoutManager(new cc6(0, false));
        f1cVar.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        f1cVar.setClipToPadding(false);
        f1cVar.setHorizontalScrollBarEnabled(false);
        f1cVar.setOverScrollMode(2);
        qe3 qe3Var2 = new qe3();
        qe3Var2.m = false;
        qe3Var2.C = false;
        qe3Var2.o(a73Var);
        qe3Var2.n(320L);
        f1cVar.setItemAnimator(qe3Var2);
        sy0 sy0Var = new sy0(this, (byte) 11);
        this.T = sy0Var;
        f1cVar.setAdapter(sy0Var);
        f1cVar.setOnItemClickListener(new fe9(this, (byte) 27));
        f1cVar.setVisibility(8);
        y19Var.addView(f1cVar, o6f.f(36.0f, -1, 51, 0, bm.M(100.0f) + i2, 0, 0));
        int i7 = p0c.X5;
        int u02 = p0c.u0(i7, k0cVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u02, fp2.p(u02, 0)}));
        y19Var.addView(view, o6f.f(bm.M(16.0f), -1, 51, 0, bm.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.G = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{u02, fp2.p(u02, 0)}));
        y19Var.addView(view2, o6f.e(-1, 24, 87));
        this.F = view;
        o();
        if (j > 0) {
            user = pk7.u1(i).Z1(Long.valueOf(j));
        } else {
            user = null;
        }
        if (!z4 && !z5 && ((M02 != null && bf2.w(15, M02)) || moc.x(user))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(bm.M(25.0f));
            gradientDrawable.setColor(fp2.p(u02, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(bm.M(2.0f));
            frameLayout2.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(bm.o());
            int i8 = p0c.Bi;
            textView3.setTextColor(p0c.u0(i8, k0cVar));
            textView3.setText(wi6.M0(2131747913, null));
            textView3.setGravity(17);
            textView3.setPadding(bm.M(20.0f), 0, bm.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(bm.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231182).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(p0c.u0(i8, k0cVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(p0c.Z(bm.M(22.0f), p0c.u0(p0c.xi, k0cVar)));
            cdf.a(textView3);
            textView3.setOnClickListener(new sub(this, et1Var, (byte) 5));
            frameLayout2.addView(textView3, o6f.c(44.0f, -2));
            y19Var.addView(frameLayout2, o6f.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout2;
        }
        y19Var.setBackgroundColor(p0c.u0(i7, k0cVar));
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
        ofFloat.addUpdateListener(new zcc(this, (byte) 1));
        this.b0.addListener(new ddc(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(a73.h);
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
        ofFloat.addUpdateListener(new zcc(this, (byte) 2));
        this.K.addListener(new ddc(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > bm.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.K.setDuration(j);
        this.K.setInterpolator(a73.h);
        this.K.start();
    }

    public final void b(float f) {
        f1c f1cVar = this.S;
        int childCount = f1cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = f1cVar.getChildAt(i);
            float V1 = bm.V1(0.6f, 1.0f, f);
            childAt.setScaleX(V1);
            childAt.setScaleY(V1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        bdc bdcVar = this.P;
        if (bdcVar != null) {
            bm.r(bdcVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        bm.x1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.y5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == xw7.m3) {
            if (this.d) {
                n();
            }
        } else if (i == xw7.q4) {
            bm.e0(this.r, new hn0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int p1 = p0c.p1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(p1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        et1 et1Var = this.f;
        if (et1Var != null && this.y > 0.0f) {
            et1Var.a.z6(canvas);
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

    public final TLObject e(hdc hdcVar) {
        long n;
        pk7 u1 = pk7.u1(this.a);
        g4a g4aVar = hdcVar.b;
        if (g4aVar != null) {
            n = g4aVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = hdcVar.a;
            if (tL_forumTopic != null && this.c) {
                n = qi3.n(tL_forumTopic.from_id);
            } else {
                return null;
            }
        }
        if (n >= 0) {
            return u1.Z1(Long.valueOf(n));
        }
        return u1.M0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        pk7 u1 = pk7.u1(i);
        if (j == znc.h(i).e()) {
            return wi6.M0(2131747965, null);
        }
        if (j == 2666000) {
            return wi6.M0(2131754237, null);
        }
        if (j >= 0) {
            return moc.r(u1.Z1(Long.valueOf(j)));
        }
        TLRPC.Chat M0 = u1.M0(Long.valueOf(-j));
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
            sbc sbcVar = pk7.u1(this.a).j4;
            long j2 = -this.b;
            rbc rbcVar = this.Q;
            adc adcVar = new adc(this, str, j, bool);
            sbcVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = sbcVar.getMessagesController().l1(-j2);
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
            if (rbcVar != null) {
                tL_messages_getForumTopics.offset_date = rbcVar.a;
                tL_messages_getForumTopics.offset_id = rbcVar.b;
                tL_messages_getForumTopics.offset_topic = rbcVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = sbcVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new ig7(sbcVar, j2, adcVar, (byte) 19));
        }
    }

    public final boolean k(hdc hdcVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = hdcVar.a;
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
        bdc bdcVar = new bdc(this, (byte) 0);
        this.P = bdcVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        bm.h3(bdcVar, j);
    }

    public final boolean m(hdc hdcVar) {
        String str;
        g4a g4aVar = hdcVar.b;
        String str2 = "";
        if (g4aVar != null) {
            String f = f(g4aVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(hdcVar);
            if (e instanceof TLRPC.User) {
                str2 = moc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = hdcVar.a;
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
        ArrayList m;
        boolean z3;
        String str;
        String str2;
        String str3;
        float f2;
        ArrayList arrayList;
        boolean z4;
        int visibility = getVisibility();
        gdc gdcVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && gdcVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = gdcVar.c;
        String str4 = gdcVar.d;
        ldc ldcVar = gdcVar.e;
        long j = ldcVar.b;
        int i = ldcVar.a;
        String str5 = ldcVar.M;
        boolean z5 = ldcVar.d;
        if (TextUtils.equals(str4, str5) && ldcVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        gdcVar.d = ldcVar.M;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            m = null;
        } else {
            f = 0.0f;
            z2 = z;
            m = pk7.u1(i).j4.m(-j);
        }
        if (!z5) {
            sy0 sy0Var = ldcVar.T;
            ArrayList arrayList4 = ldcVar.U;
            if (ldcVar.g()) {
                f2 = f;
                arrayList = (ArrayList) pk7.u1(i).j4.f.f(-j);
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
            if (ldcVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && ldcVar.h()) {
                ldcVar.V = 0L;
                str = null;
                ldcVar.W = null;
                ldcVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && ldcVar.a0 > f2) {
                ma maVar = new ma(arrayList7, arrayList5);
                z4 = true;
                kw7.a(maVar, true).c(sy0Var);
            } else {
                z4 = true;
                sy0Var.f();
            }
            ldcVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(ldcVar.M) && !ldcVar.h()) {
            arrayList2.add(new hdc(ldcVar));
        }
        if (z3) {
            ArrayList arrayList8 = pk7.u1(i).H1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                hdc hdcVar = new hdc(ldcVar);
                hdcVar.b = (g4a) obj4;
                if (!TextUtils.isEmpty(ldcVar.M) && !ldcVar.m(hdcVar)) {
                    TLObject e = ldcVar.e(hdcVar);
                    if (e instanceof TLRPC.User) {
                        str3 = moc.p((TLRPC.User) e);
                    } else if (e instanceof TLRPC.Chat) {
                        str3 = bf2.K((TLRPC.Chat) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(ldcVar.M)) {
                    }
                }
                arrayList2.add(hdcVar);
            }
            gdcVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (m != null) {
                int size3 = m.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = m.get(i5);
                    i5++;
                    hdc hdcVar2 = new hdc(ldcVar);
                    hdcVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(ldcVar.M) && !ldcVar.m(hdcVar2)) {
                        TLObject e2 = ldcVar.e(hdcVar2);
                        if (e2 instanceof TLRPC.User) {
                            str2 = moc.p((TLRPC.User) e2);
                        } else if (e2 instanceof TLRPC.Chat) {
                            str2 = bf2.K((TLRPC.Chat) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(ldcVar.M)) {
                        }
                    }
                    if (ldcVar.k(hdcVar2)) {
                        arrayList2.add(hdcVar2);
                        hashSet.add(Long.valueOf(hdcVar2.a()));
                    }
                }
            }
            if (ldcVar.i()) {
                ArrayList arrayList9 = ldcVar.N;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    hdc hdcVar3 = new hdc(ldcVar);
                    hdcVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (ldcVar.k(hdcVar3) && hashSet.add(Long.valueOf(hdcVar3.a()))) {
                        arrayList2.add(hdcVar3);
                    }
                }
            }
            gdcVar.E(arrayList3, z7);
        }
        this.r.post(new bdc(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 != null && (view = this.G) != null) {
            bi9 bi9Var = this.r;
            view2.setAlpha(Utilities.i(bi9Var.computeVerticalScrollOffset() / bm.M(16.0f), 1.0f, 0.0f));
            if (this.E != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((bi9Var.computeVerticalScrollRange() - bi9Var.computeVerticalScrollOffset()) - bi9Var.computeVerticalScrollExtent()) / bm.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        xw7.f(i).a(this, xw7.y5);
        xw7.f(i).a(this, 2);
        xw7.f(i).a(this, xw7.m3);
        xw7.e().a(this, xw7.q4);
        if (g()) {
            sbc sbcVar = pk7.u1(i).j4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = sbcVar.n;
            long j2 = -j;
            if (!sbcVar.getMessagesController().C2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - sbcVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = sbcVar.getMessagesController().l1(j2);
                tL_messages_getForumTopics.limit = 1;
                sbcVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new nx2(sbcVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        xw7.f(i).n(this, xw7.y5);
        xw7.f(i).n(this, 2);
        xw7.f(i).n(this, xw7.m3);
        xw7.e().n(this, xw7.q4);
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
        WeakHashMap weakHashMap = cvc.a;
        bhd a = vuc.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.H) {
            this.H = i5;
            bi9 bi9Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = bm.M(8.0f) + i5;
                view.getLayoutParams().height = bm.M(64.0f) + i5;
                bi9Var.setPadding(0, bm.M(4.0f), 0, bm.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = bm.M(24.0f) + i5;
                bi9Var.setPadding(0, bm.M(4.0f), 0, bm.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        zv1 zv1Var;
        t7 n7;
        a aVar;
        WeakHashMap weakHashMap = cvc.a;
        bhd a = vuc.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = bm.J0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.I;
        y19 y19Var = this.h;
        if (i3 != i5) {
            this.I = i3;
            y19Var.getLayoutParams().width = getPanelWidth();
            y19Var.setPadding(0, 0, i3, 0);
            y19Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        et1 et1Var = this.f;
        if (et1Var != null && (n7 = (zv1Var = et1Var.a).n7()) != null) {
            aVar = ((e) zv1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((n7.getWidth() / 2.0f) + (n7.getX() + ((View) n7.getParent()).getX()))) + bm.M(31.0f));
        }
        int max = Math.max(bm.M(200.0f), Math.min(bm.M(288.0f), (size - this.I) - i4));
        if (max != this.J) {
            this.J = max;
            y19Var.getLayoutParams().width = getPanelWidth();
            y19Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ldc.onTouchEvent(android.view.MotionEvent):boolean");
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
                ofFloat.addUpdateListener(new zcc(this, (byte) 0));
                this.k0.addListener(new ddc(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(a73.h);
                this.k0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.c0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        et1 et1Var = this.f;
        if (et1Var != null) {
            et1Var.a.n1.invalidate();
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
            bm.x1(this.w);
        }
    }
}
