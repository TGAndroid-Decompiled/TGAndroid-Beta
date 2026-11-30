package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class u98 extends e implements ap7 {
    public final boolean E;
    public final boolean F;
    public final cv1 G;
    public byte H;
    public boolean I;
    public m8 J;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public a8[] L;
    public FrameLayout M;
    public su3 N;
    public f36 O;
    public ImageView P;
    public s98 Q;
    public sb R;
    public View S;
    public final TextPaint T;
    public final RectF U;
    public final Paint V;
    public t98 W;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public boolean e;
    public byte f;
    public l99 h;
    public s20 n;
    public FrameLayout r;
    public TextView s;
    public boolean w;
    public final byte x;
    public boolean y;

    public u98(int i, boolean z, boolean z2, cv1 cv1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = false;
        this.f = (byte) 2;
        this.y = true;
        this.I = true;
        this.T = new TextPaint(1);
        this.U = new RectF();
        this.V = new Paint(1);
        this.G = cv1Var;
        this.x = i;
        this.E = z;
        this.F = z2;
    }

    public final void X(hp6 hp6Var) {
        if (hp6Var != null) {
            jb8 jb8Var = new jb8(0, hp6Var, this.b, this.c, this.x, this.F, this.G, false);
            Editable text = this.N.getText();
            this.a = text;
            jb8Var.d = text;
            su3 su3Var = jb8Var.e0;
            if (su3Var != null) {
                su3Var.setText(text);
            }
            jb8Var.t0 = new jj3(this, (byte) 25);
            jb8Var.i0(this.H, this.I);
            presentFragment(jb8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.E;
        byte b = this.x;
        boolean z2 = this.F;
        if (z) {
            rb8 rb8Var = new rb8(hashMap, arrayList, b, z2, this.G);
            Editable text2 = this.N.getText();
            this.a = text2;
            jb8 jb8Var2 = rb8Var.a;
            if (jb8Var2 != null) {
                jb8Var2.d = text2;
                su3 su3Var2 = jb8Var2.e0;
                if (su3Var2 != null) {
                    su3Var2.setText(text2);
                }
            }
            r98 r98Var = new r98(this, hashMap, arrayList, (byte) 1);
            jb8Var2.t0 = r98Var;
            jb8 jb8Var3 = rb8Var.b;
            jb8Var3.t0 = r98Var;
            jb8Var2.u0 = new e44(rb8Var, (byte) 23);
            jb8Var3.u0 = new hk4(rb8Var, (byte) 26);
            byte b2 = this.H;
            boolean z3 = this.I;
            jb8Var2.i0(b2, z3);
            jb8Var3.i0(b2, z3);
            presentFragment(rb8Var);
            return;
        }
        jb8 jb8Var4 = new jb8(0, hp6Var, hashMap, arrayList, b, z2, this.G, false);
        Editable text3 = this.N.getText();
        this.a = text3;
        jb8Var4.d = text3;
        su3 su3Var3 = jb8Var4.e0;
        if (su3Var3 != null) {
            su3Var3.setText(text3);
        }
        jb8Var4.t0 = new r98(this, hashMap, arrayList, (byte) 0);
        jb8Var4.i0(this.H, this.I);
        presentFragment(jb8Var4);
    }

    public final void Y(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (!hashMap.isEmpty() && this.W != null && !this.w) {
            this.w = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                String str = null;
                if (obj instanceof rp6) {
                    rp6 rp6Var = (rp6) obj;
                    String str2 = rp6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = rp6Var.I;
                    }
                    obj2.e = rp6Var.c;
                    obj2.f = rp6Var.g;
                    obj2.k = rp6Var.s;
                    obj2.o = rp6Var.b;
                    CharSequence charSequence = rp6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = rp6Var.n;
                    obj2.j = rp6Var.r;
                    obj2.h = rp6Var.x;
                } else if (obj instanceof vp6) {
                    vp6 vp6Var = (vp6) obj;
                    String str3 = vp6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = vp6Var;
                    }
                    obj2.e = vp6Var.c;
                    obj2.f = vp6Var.g;
                    obj2.k = vp6Var.s;
                    CharSequence charSequence2 = vp6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = vp6Var.n;
                    obj2.j = vp6Var.r;
                    obj2.h = vp6Var.x;
                    TLRPC.BotInlineResult botInlineResult = vp6Var.N;
                    if (botInlineResult != null && vp6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = vp6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.W.m(arrayList2);
        }
    }

    public final void Z(boolean z) {
        boolean z2;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float M;
        if (this.M.getTag() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        FrameLayout frameLayout = this.M;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        frameLayout.setTag(num);
        if (this.N.getEditText().isFocused()) {
            gl.u1(this.N.getEditText());
        }
        this.N.k(true);
        FrameLayout frameLayout2 = this.M;
        if (z) {
            frameLayout2.setVisibility(0);
            this.O.setVisibility(0);
        } else {
            frameLayout2.setVisibility(4);
            this.O.setVisibility(4);
        }
        f36 f36Var = this.O;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        f36Var.setScaleX(f);
        f36 f36Var2 = this.O;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        f36Var2.setScaleY(f2);
        f36 f36Var3 = this.O;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        f36Var3.setAlpha(f3);
        sb sbVar = this.R;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.2f;
        }
        sbVar.setScaleX(f4);
        sb sbVar2 = this.R;
        if (z) {
            f5 = 1.0f;
        }
        sbVar2.setScaleY(f5);
        sb sbVar3 = this.R;
        if (!z) {
            f6 = 0.0f;
        }
        sbVar3.setAlpha(f6);
        FrameLayout frameLayout3 = this.M;
        if (z) {
            M = 0.0f;
        } else {
            M = gl.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.S;
        if (!z) {
            f7 = gl.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.da));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = pqb.h5;
        nrb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = pqb.j5;
        nrb.l(aVar2, 5, i2, null);
        nrb.l(this.actionBar, 1, i2, null);
        nrb.l(this.actionBar, 3, pqb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 19));
        r6 u = this.actionBar.u();
        if (this.y) {
            u.a(2, 2131232505).setContentDescription(sc6.M0(2131745556, null));
        }
        r7 a = u.a(0, 2131231250);
        a.setContentDescription(sc6.M0(2131754834, null));
        a.e(1, 2131232273, sc6.M0(2131747515, null));
        s98 s98Var = new s98(this, context);
        this.Q = s98Var;
        nrb.h(i, null, s98Var);
        this.fragmentView = this.Q;
        this.actionBar.setTitle(sc6.M0(2131750437, null));
        l99 l99Var = new l99(context, null);
        this.h = l99Var;
        l99Var.setPadding(gl.M(6.0f), gl.M(4.0f), gl.M(6.0f), gl.M(54.0f));
        this.h.setClipToPadding(false);
        this.h.setHorizontalScrollBarEnabled(false);
        this.h.setVerticalScrollBarEnabled(false);
        this.h.setLayoutManager(new a66(1, false));
        this.h.setDrawingCacheEnabled(false);
        this.Q.addView(this.h, que.e(-1, -1, 51));
        l99 l99Var2 = this.h;
        s20 s20Var = new s20(this, context, (byte) 10);
        this.n = s20Var;
        l99Var2.setAdapter(s20Var);
        nrb.H(this.h, i, null);
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextColor(-8355712);
        this.s.setTextSize(1, 20.0f);
        this.s.setGravity(17);
        this.s.setVisibility(8);
        this.s.setText(sc6.M0(2131747903, null));
        this.Q.addView(this.s, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.s.setOnTouchListener(new e02((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(8);
        this.Q.addView(this.r, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.r.addView(radialProgressView, que.e(-2, -2, 17));
        View view = new View(context);
        this.S = view;
        view.setBackgroundResource(2131231244);
        this.S.setTranslationY(gl.M(48.0f));
        this.Q.addView(this.S, que.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.M = frameLayout2;
        nrb.h(i, null, frameLayout2);
        this.M.setVisibility(4);
        this.M.setTranslationY(gl.M(48.0f));
        this.Q.addView(this.M, que.e(-1, 48, 83));
        this.M.setOnTouchListener(new e02((byte) 19));
        su3 su3Var = this.N;
        if (su3Var != null) {
            su3Var.o();
        }
        this.N = new su3(context, this.Q, null, 1, false, null);
        this.N.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ce7.s1(pdc.t0).H0())});
        this.N.setHint(sc6.M0(2131754447, null));
        hu3 editText = this.N.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.M.addView(this.N, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.N.setText(editable);
        }
        f36 f36Var = new f36((byte) 7, context, this);
        this.O = f36Var;
        f36Var.setFocusable(true);
        this.O.setFocusableInTouchMode(true);
        this.O.setVisibility(4);
        this.O.setScaleX(0.2f);
        this.O.setScaleY(0.2f);
        this.O.setAlpha(0.0f);
        this.Q.addView(this.O, que.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.P = new ImageView(context);
        this.P.setBackgroundDrawable(pqb.h0(gl.M(56.0f), pqb.w0(null, pqb.S5, false), pqb.w0(null, pqb.T5, false)));
        this.P.setImageResource(2131230879);
        this.P.setImportantForAccessibility(2);
        nrb.s(this.P, pqb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.P.setScaleType(ImageView.ScaleType.CENTER);
        this.P.setOutlineProvider(new xi((byte) 8));
        this.O.addView(this.P, que.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.P.setOnClickListener(new ls7(this, (byte) 10));
        this.P.setOnLongClickListener(new ys(this, (byte) 8));
        TextPaint textPaint = this.T;
        textPaint.setTextSize(gl.M(12.0f));
        textPaint.setTypeface(gl.o());
        sb sbVar = new sb((byte) 25, context, this);
        this.R = sbVar;
        sbVar.setAlpha(0.0f);
        this.R.setScaleX(0.2f);
        this.R.setScaleY(0.2f);
        this.Q.addView(this.R, que.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        if (this.x != 0) {
            this.N.setVisibility(8);
        }
        if (this.e && ((arrayList = this.d) == null || arrayList.isEmpty())) {
            this.r.setVisibility(0);
            this.h.setEmptyView(null);
        } else {
            this.r.setVisibility(8);
            this.h.setEmptyView(this.s);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.r2) {
            if (this.classGuid == ((Integer) objArr[0]).intValue()) {
                byte b = this.x;
                if (b != 1 && b != 2 && b != 10 && this.y) {
                    this.d = (ArrayList) objArr[1];
                } else {
                    this.d = (ArrayList) objArr[2];
                }
                FrameLayout frameLayout = this.r;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                l99 l99Var = this.h;
                if (l99Var != null && l99Var.getEmptyView() == null) {
                    this.h.setEmptyView(this.s);
                }
                s20 s20Var = this.n;
                if (s20Var != null) {
                    s20Var.f();
                }
                this.e = false;
            }
        } else if (i == ep7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.h, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.X9));
        return arrayList;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        su3 su3Var = this.N;
        if (su3Var != null && su3Var.e) {
            if (z) {
                su3Var.k(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l99 l99Var = this.h;
        if (l99Var != null) {
            l99Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 8));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        byte b = this.x;
        boolean z = true;
        if (b != 1 && b != 2 && b != 10 && this.y) {
            arrayList = MediaController.c2;
            this.d = arrayList;
        } else {
            arrayList = MediaController.d2;
            this.d = arrayList;
        }
        if (arrayList != null) {
            z = false;
        }
        this.e = z;
        MediaController.R(this.classGuid);
        ep7.e().b(this, ep7.r2);
        ep7.f(this.currentAccount).b(this, ep7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        su3 su3Var = this.N;
        if (su3Var != null) {
            su3Var.o();
        }
        ep7.e().n(this, ep7.r2);
        ep7.f(this.currentAccount).n(this, ep7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.n;
        if (s20Var != null) {
            s20Var.f();
        }
        su3 su3Var = this.N;
        if (su3Var != null) {
            su3Var.s();
        }
        l99 l99Var = this.h;
        if (l99Var != null) {
            l99Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 8));
        }
    }
}
