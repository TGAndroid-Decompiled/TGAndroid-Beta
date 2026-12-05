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
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class ee8 extends e implements nt7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final bw1 I;
    public byte J;
    public boolean K;
    public n8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public b8[] N;
    public FrameLayout O;
    public pw3 P;
    public k66 Q;
    public ImageView R;
    public ce8 S;
    public tb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public de8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final rp e;
    public final ox4 f;
    public boolean h;
    public byte n;
    public td9 r;
    public q30 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public ee8(int i, boolean z, boolean z2, bw1 bw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new rp((byte) 4);
        this.f = new ox4(new WeakReference(this), new ab8((byte) 3));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = bw1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void Z(ms6 ms6Var) {
        if (ms6Var != null) {
            sf8 sf8Var = new sf8(0, ms6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            sf8Var.d = text;
            pw3 pw3Var = sf8Var.e0;
            if (pw3Var != null) {
                pw3Var.setText(text);
            }
            sf8Var.t0 = new or3(this);
            sf8Var.k0(this.J, this.K);
            presentFragment(sf8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (z) {
            ag8 ag8Var = new ag8(hashMap, arrayList, b, z2, this.I);
            Editable text2 = this.P.getText();
            this.a = text2;
            sf8 sf8Var2 = ag8Var.a;
            if (sf8Var2 != null) {
                sf8Var2.d = text2;
                pw3 pw3Var2 = sf8Var2.e0;
                if (pw3Var2 != null) {
                    pw3Var2.setText(text2);
                }
            }
            be8 be8Var = new be8(this, hashMap, arrayList, (byte) 1);
            sf8Var2.t0 = be8Var;
            sf8 sf8Var3 = ag8Var.b;
            sf8Var3.t0 = be8Var;
            sf8Var2.u0 = new yi4(ag8Var, (byte) 27);
            sf8Var3.u0 = new qj4(ag8Var, (byte) 25);
            byte b2 = this.J;
            boolean z3 = this.K;
            sf8Var2.k0(b2, z3);
            sf8Var3.k0(b2, z3);
            presentFragment(ag8Var);
            return;
        }
        sf8 sf8Var4 = new sf8(0, ms6Var, hashMap, arrayList, b, z2, this.I, false);
        Editable text3 = this.P.getText();
        this.a = text3;
        sf8Var4.d = text3;
        pw3 pw3Var3 = sf8Var4.e0;
        if (pw3Var3 != null) {
            pw3Var3.setText(text3);
        }
        sf8Var4.t0 = new be8(this, hashMap, arrayList, (byte) 0);
        sf8Var4.k0(this.J, this.K);
        presentFragment(sf8Var4);
    }

    public final void a0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (!hashMap.isEmpty() && this.Y != null && !this.y) {
            this.y = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                String str = null;
                if (obj instanceof ws6) {
                    ws6 ws6Var = (ws6) obj;
                    String str2 = ws6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ws6Var.I;
                    }
                    obj2.e = ws6Var.c;
                    obj2.f = ws6Var.g;
                    obj2.k = ws6Var.s;
                    obj2.o = ws6Var.b;
                    CharSequence charSequence = ws6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ws6Var.n;
                    obj2.j = ws6Var.r;
                    obj2.h = ws6Var.x;
                } else if (obj instanceof at6) {
                    at6 at6Var = (at6) obj;
                    String str3 = at6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = at6Var;
                    }
                    obj2.e = at6Var.c;
                    obj2.f = at6Var.g;
                    obj2.k = at6Var.s;
                    CharSequence charSequence2 = at6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = at6Var.n;
                    obj2.j = at6Var.r;
                    obj2.h = at6Var.x;
                    TLRPC.BotInlineResult botInlineResult = at6Var.N;
                    if (botInlineResult != null && at6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = at6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.Y.i(arrayList2);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.da));
    }

    public final void b0(boolean z) {
        boolean z2;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float M;
        if (this.O.getTag() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        FrameLayout frameLayout = this.O;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        frameLayout.setTag(num);
        if (this.P.getEditText().isFocused()) {
            pl.v1(this.P.getEditText());
        }
        this.P.m(true);
        FrameLayout frameLayout2 = this.O;
        if (z) {
            frameLayout2.setVisibility(0);
            this.Q.setVisibility(0);
        } else {
            frameLayout2.setVisibility(4);
            this.Q.setVisibility(4);
        }
        k66 k66Var = this.Q;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        k66Var.setScaleX(f);
        k66 k66Var2 = this.Q;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        k66Var2.setScaleY(f2);
        k66 k66Var3 = this.Q;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        k66Var3.setAlpha(f3);
        tb tbVar = this.T;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.2f;
        }
        tbVar.setScaleX(f4);
        tb tbVar2 = this.T;
        if (z) {
            f5 = 1.0f;
        }
        tbVar2.setScaleY(f5);
        tb tbVar3 = this.T;
        if (!z) {
            f6 = 0.0f;
        }
        tbVar3.setAlpha(f6);
        FrameLayout frameLayout3 = this.O;
        if (z) {
            M = 0.0f;
        } else {
            M = pl.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.U;
        if (!z) {
            f7 = pl.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = lvb.h5;
        jwb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = lvb.j5;
        jwb.l(aVar2, 5, i2, null);
        jwb.l(this.actionBar, 1, i2, null);
        jwb.l(this.actionBar, 3, lvb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 18));
        r6 w = this.actionBar.w();
        if (this.F) {
            w.a(2, 2131232510).setContentDescription(ag6.M0(2131745508, null));
        }
        s7 a = w.a(0, 2131231250);
        a.setContentDescription(ag6.M0(2131754834, null));
        a.e(1, 2131232273, ag6.M0(2131747470, null));
        ce8 ce8Var = new ce8(this, context);
        this.S = ce8Var;
        jwb.h(i, null, ce8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(ag6.M0(2131750437, null));
        td9 td9Var = new td9(context, null);
        this.r = td9Var;
        td9Var.setPadding(pl.M(6.0f), pl.M(4.0f), pl.M(6.0f), pl.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new g96(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, j0f.e(-1, -1, 51));
        td9 td9Var2 = this.r;
        q30 q30Var = new q30(this, context, (byte) 10);
        this.s = q30Var;
        td9Var2.setAdapter(q30Var);
        jwb.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(ag6.M0(2131747858, null));
        this.S.addView(this.x, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new d12((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, j0f.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(2131231244);
        this.U.setTranslationY(pl.M(48.0f));
        this.S.addView(this.U, j0f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        jwb.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(pl.M(48.0f));
        this.S.addView(this.O, j0f.e(-1, 48, 83));
        this.O.setOnTouchListener(new d12((byte) 19));
        pw3 pw3Var = this.P;
        if (pw3Var != null) {
            pw3Var.q();
        }
        this.P = new pw3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(kh7.s1(nic.t0).H0())});
        this.P.setHint(ag6.M0(2131754447, null));
        bw3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        k66 k66Var = new k66((byte) 7, context, this);
        this.Q = k66Var;
        k66Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, j0f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(lvb.h0(pl.M(56.0f), lvb.w0(null, lvb.S5, false), lvb.w0(null, lvb.T5, false)));
        this.R.setImageResource(2131230879);
        this.R.setImportantForAccessibility(2);
        jwb.s(this.R, lvb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new gj((byte) 8));
        this.Q.addView(this.R, j0f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new is7(this, (byte) 11));
        this.R.setOnLongClickListener(new mt(this, (byte) 8));
        TextPaint textPaint = this.V;
        textPaint.setTextSize(pl.M(12.0f));
        textPaint.setTypeface(pl.o());
        tb tbVar = new tb((byte) 25, context, this);
        this.T = tbVar;
        tbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, j0f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        if (this.E != 0) {
            this.P.setVisibility(8);
        }
        if (this.h && ((arrayList = this.d) == null || arrayList.isEmpty())) {
            this.w.setVisibility(0);
            this.r.setEmptyView(null);
        } else {
            this.w.setVisibility(8);
            this.r.setEmptyView(this.x);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.X9));
        return arrayList;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        pw3 pw3Var = this.P;
        if (pw3Var != null && pw3Var.e) {
            if (z) {
                pw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        td9 td9Var = this.r;
        if (td9Var != null) {
            td9Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        rx4 a = rx4.a();
        ArrayList arrayList2 = a.c;
        ox4 ox4Var = this.f;
        if (!arrayList2.contains(ox4Var)) {
            arrayList2.add(ox4Var);
        }
        nx4 nx4Var = a.d;
        boolean z = false;
        ae8 ae8Var = new ae8(this, (byte) 0);
        rp rpVar = this.e;
        rpVar.q(nx4Var, ae8Var);
        if (((nx4) rpVar.b) != null) {
            byte b = this.E;
            if (b != 1 && b != 2 && b != 10 && this.F) {
                arrayList = (ArrayList) rpVar.d;
            } else {
                arrayList = (ArrayList) rpVar.e;
            }
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        if (arrayList == null) {
            z = true;
        }
        this.h = z;
        a.b(this.classGuid);
        rt7.f(this.currentAccount).b(this, rt7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        pw3 pw3Var = this.P;
        if (pw3Var != null) {
            pw3Var.q();
        }
        rx4.a().c(this.f);
        rt7.f(this.currentAccount).n(this, rt7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        q30 q30Var = this.s;
        if (q30Var != null) {
            q30Var.f();
        }
        pw3 pw3Var = this.P;
        if (pw3Var != null) {
            pw3Var.v();
        }
        td9 td9Var = this.r;
        if (td9Var != null) {
            td9Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }
}
