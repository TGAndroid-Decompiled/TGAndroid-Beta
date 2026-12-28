package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sh8 extends e implements uv7 {
    public final int A0;
    public final mh8 B0;
    public int H;
    public final boolean I;
    public boolean J;
    public String K;
    public int L;
    public boolean M;
    public final lu6 N;
    public kf9 O;
    public m82 P;
    public oh8 Q;
    public zab R;
    public ln2 S;
    public r7 T;
    public a8 U;
    public int V;
    public boolean W;
    public final byte X;
    public final yv1 Y;
    public og9 Z;
    public final boolean a;
    public byte a0;
    public final HashMap b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public Editable d;
    public FrameLayout d0;
    public boolean e;
    public sx5 e0;
    public final ArrayList f;
    public ub f0;
    public View g0;
    public final HashMap h;
    public zx3 h0;
    public ImageView i0;
    public nh8 j0;
    public byte k0;
    public final TextPaint l0;
    public final RectF m0;
    public final ArrayList n;
    public final Paint n0;
    public AnimatorSet o0;
    public boolean p0;
    public m8 q0;
    public boolean r;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout r0;
    public boolean s;
    public a8[] s0;
    public String t0;
    public boolean u0;
    public final boolean v0;
    public String w;
    public qh8 w0;
    public String x;
    public rh8 x0;
    public int y;
    public final int y0;
    public final int z0;

    public sh8(int i, lu6 lu6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, yv1 yv1Var, boolean z2) {
        super(null);
        this.f = new ArrayList();
        this.h = new HashMap();
        this.n = new ArrayList();
        this.s = true;
        this.M = true;
        this.V = 100;
        this.k0 = (byte) 3;
        this.l0 = new TextPaint(1);
        this.m0 = new RectF();
        this.n0 = new Paint(1);
        this.u0 = true;
        this.B0 = new mh8(this);
        this.N = lu6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.X = i2;
        this.Y = yv1Var;
        this.I = z;
        this.v0 = z2;
        if (lu6Var == null) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("web_recent_search", 0);
            int i3 = sharedPreferences.getInt("count", 0);
            for (int i4 = 0; i4 < i3; i4++) {
                String string = sharedPreferences.getString("recent" + i4, null);
                if (string == null) {
                    break;
                }
                this.n.add(string);
            }
        }
        if (z2) {
            this.y0 = aje.dh;
            this.z0 = aje.Qg;
            this.A0 = aje.Rg;
            return;
        }
        this.y0 = aje.b5;
        this.z0 = aje.d5;
        this.A0 = aje.C5;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.X9));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        this.c0 = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.y0;
        cke.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.z0;
        cke.l(aVar2, 5, i2, null);
        cke.l(this.actionBar, 1, i2, null);
        cke.l(this.actionBar, 3, this.A0, null);
        this.actionBar.setBackButtonImage(2131231249);
        boolean z2 = this.a;
        lu6 lu6Var = this.N;
        if (lu6Var != null) {
            this.actionBar.setTitle(lu6Var.c);
        } else if (!z2) {
            this.actionBar.setTitle(ki6.M0(2131745323, null));
        } else if (z2) {
            this.actionBar.setTitle(ki6.M0(2131745326, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 22));
        if (this.p0) {
            r7 a = this.actionBar.y().a(0, 2131231253);
            a.setSubMenuDelegate(new f98(this, (byte) 3));
            this.U = a.e(1, 2131232223, ki6.M0(2131744901, null));
            a.e(2, 2131232280, ki6.M0(2131747361, null));
        }
        if (lu6Var == null) {
            r7 a2 = this.actionBar.y().a(0, 2131232517);
            a2.N();
            a2.L = new co0(this);
            this.T = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            cke.X(searchField, i2, null);
            cke.v(searchField, i2, null);
            cke.D(searchField, aje.Ge, null);
            if (!z2) {
                this.T.setSearchFieldHint(ki6.M0(2131745323, null));
            } else if (z2) {
                this.T.setSearchFieldHint(ki6.M0(2131745326, null));
            }
        }
        nh8 nh8Var = new nh8(this, context);
        this.j0 = nh8Var;
        cke.h(i, null, nh8Var);
        this.fragmentView = this.j0;
        kf9 kf9Var = new kf9(context, null);
        this.O = kf9Var;
        kf9Var.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(50.0f));
        this.O.setClipToPadding(false);
        this.O.setHorizontalScrollBarEnabled(false);
        this.O.setVerticalScrollBarEnabled(false);
        this.O.setItemAnimator(null);
        this.O.setLayoutAnimation(null);
        kf9 kf9Var2 = this.O;
        ?? nd5Var = new nd5(4);
        this.Q = nd5Var;
        kf9Var2.setLayoutManager(nd5Var);
        this.Q.O = new ts0(this, (byte) 14);
        this.j0.addView(this.O, nqh.e(-1, -1, 51));
        kf9 kf9Var3 = this.O;
        m82 m82Var = new m82(this, context, (byte) 16);
        this.P = m82Var;
        kf9Var3.setAdapter(m82Var);
        cke.H(this.O, i, null);
        this.O.setOnItemClickListener(new dl4(this, (byte) 20));
        if (this.L != 1) {
            this.O.setOnItemLongClickListener(new lh8(this, (byte) 3));
        }
        og9 og9Var = new og9(new mk4(this));
        this.Z = og9Var;
        if (this.L != 1) {
            this.O.k(og9Var);
        }
        ln2 ln2Var = new ln2(context, getResourceProvider(), (byte) 3);
        this.S = ln2Var;
        ln2Var.setAlpha(0.0f);
        this.S.setVisibility(8);
        zab zabVar = new zab(context, this.S, 1, getResourceProvider());
        this.R = zabVar;
        zabVar.setAnimateLayoutChange(true);
        this.R.d.setTypeface(Typeface.DEFAULT);
        this.R.d.setTextSize(1, 16.0f);
        cke.X(this.R.d, aje.s6, getResourceProvider());
        this.R.addView(this.S, 0);
        zab zabVar2 = this.R;
        if (lu6Var != null) {
            zabVar2.d.setText(ki6.M0(2131747749, null));
        } else {
            zabVar2.d.setText(ki6.M0(2131747738, null));
        }
        this.R.e(false, false);
        this.j0.addView(this.R, nqh.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.O.setOnScrollListener(new rc7(this, (byte) 5));
        if (lu6Var == null) {
            w0();
        }
        if (this.u0) {
            View view = new View(context);
            this.g0 = view;
            view.setBackgroundResource(2131231247);
            this.g0.setTranslationY(nm.M(48.0f));
            this.j0.addView(this.g0, nqh.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            cke.h(i, null, frameLayout);
            this.d0.setVisibility(4);
            this.d0.setTranslationY(nm.M(48.0f));
            this.j0.addView(this.d0, nqh.e(-1, 48, 83));
            this.d0.setOnTouchListener(new q52((byte) 16));
            zx3 zx3Var = this.h0;
            if (zx3Var != null) {
                zx3Var.q();
            }
            this.h0 = new zx3(context, this.j0, null, 1, false, null);
            this.h0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(gj7.w1(b6f.w0).J0())});
            this.h0.setHint(ki6.M0(2131754447, null));
            this.h0.v();
            nx3 editText = this.h0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.d0.addView(this.h0, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.h0.setText(editable);
            }
            this.h0.getEditText().addTextChangedListener(new h25(this, (byte) 14));
            sx5 sx5Var = new sx5((byte) 12, context, this);
            this.e0 = sx5Var;
            sx5Var.setFocusable(true);
            this.e0.setFocusableInTouchMode(true);
            this.e0.setVisibility(4);
            this.e0.setScaleX(0.2f);
            this.e0.setScaleY(0.2f);
            this.e0.setAlpha(0.0f);
            this.j0.addView(this.e0, nqh.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.i0 = new ImageView(context);
            this.i0.setBackgroundDrawable(aje.g0(nm.M(56.0f), aje.v0(null, aje.M5, false), aje.v0(null, aje.N5, false)));
            this.i0.setImageResource(2131230880);
            this.i0.setImportantForAccessibility(2);
            cke.s(this.i0, aje.O5, null, PorterDuff.Mode.MULTIPLY);
            this.i0.setScaleType(ImageView.ScaleType.CENTER);
            this.i0.setOutlineProvider(new hk((byte) 8));
            this.e0.addView(this.i0, nqh.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.i0.setOnClickListener(new hq6(this, (byte) 20));
            this.i0.setOnLongClickListener(new ku(this, (byte) 10));
            TextPaint textPaint = this.l0;
            textPaint.setTextSize(nm.M(12.0f));
            textPaint.setTypeface(nm.o());
            ub ubVar = new ub((byte) 27, context, this);
            this.f0 = ubVar;
            ubVar.setAlpha(0.0f);
            this.f0.setScaleX(0.2f);
            this.f0.setScaleY(0.2f);
            this.j0.addView(this.f0, nqh.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.X != 0) {
                this.h0.setVisibility(8);
            }
        }
        if ((lu6Var != null || !z2 || z2) && this.M) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.O.setEmptyView(this.R);
        kf9 kf9Var4 = this.O;
        kf9Var4.a2 = true;
        kf9Var4.b2 = false;
        v0(0);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.j0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, this.y0));
        arrayList.add(new eke(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, this.y0));
        arrayList.add(new eke(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, this.z0));
        arrayList.add(new eke(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, this.z0));
        arrayList.add(new eke(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, this.A0));
        arrayList.add(new eke(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, this.z0));
        r7 r7Var = this.T;
        if (r7Var != null) {
            editTextBoldCursor = r7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new eke(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, this.z0));
        arrayList.add(new eke(this.O, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, this.y0));
        arrayList.add(new eke(this.O, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.R9));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (nm.B(aje.v0(null, aje.U6, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    public final int j0(int i, Object obj) {
        Object obj2;
        boolean z = obj instanceof uu6;
        if (z) {
            obj2 = Integer.valueOf(((uu6) obj).C);
        } else if (obj instanceof yu6) {
            obj2 = ((yu6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            return -1;
        }
        HashMap hashMap = this.b;
        boolean containsKey = hashMap.containsKey(obj2);
        ArrayList arrayList = this.c;
        if (containsKey) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (this.e) {
                u0();
            }
            if (i >= 0) {
                if (z) {
                    ((uu6) obj).e();
                } else if (obj instanceof yu6) {
                    ((yu6) obj).e();
                }
                this.B0.X(i);
            }
            return indexOf;
        }
        hashMap.put(obj2, obj);
        arrayList.add(obj2);
        return -1;
    }

    public final void k0() {
        this.n.clear();
        m82 m82Var = this.P;
        if (m82Var != null) {
            m82Var.f();
        }
        this.R.e(false, true);
        p0();
    }

    public final lg8 l0(int i) {
        int childCount = this.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.O.getChildAt(i2);
            if (childAt instanceof lg8) {
                lg8 lg8Var = (lg8) childAt;
                int intValue = ((Integer) lg8Var.getTag()).intValue();
                lu6 lu6Var = this.N;
                if (lu6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= lu6Var.e.size())) {
                    if (intValue == i) {
                        return lg8Var;
                    }
                }
            }
        }
        return null;
    }

    public final void m0(TLObject tLObject, boolean z) {
        l7d l7dVar = (l7d) tLObject;
        gj7.w1(this.currentAccount).q4(l7dVar.users, false);
        gj7.w1(this.currentAccount).j4(l7dVar.chats, false);
        xl7.b0(this.currentAccount).r1(l7dVar.users, l7dVar.chats, true, true);
        String str = this.K;
        this.K = null;
        q0(str, "", z, false);
    }

    public final void n0(View view, Object obj) {
        boolean z;
        int i = 1;
        if (j0(-1, obj) == -1) {
            z = true;
        } else {
            z = false;
        }
        if (view instanceof hna) {
            ((hna) view).b(this.c.contains(Integer.valueOf(((uu6) this.N.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        if (!z) {
            i = 2;
        }
        v0(i);
        this.w0.g();
    }

    public final void o0(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        if (editTextBoldCursor.getText().length() == 0) {
            return;
        }
        String obj = editTextBoldCursor.getText().toString();
        this.f.clear();
        this.h.clear();
        this.s = true;
        if (this.a) {
            z = true;
        } else {
            z = false;
        }
        q0(obj, "", z, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.R.d.setText(ki6.M0(2131747738, null));
        } else {
            this.R.d.setText(ki6.a0("NoResultFoundFor", null, 2131747735, this.w));
        }
        w0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        zx3 zx3Var = this.h0;
        if (zx3Var != null && zx3Var.e) {
            if (z) {
                zx3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        yv7.f(this.currentAccount).n(this, yv7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        zx3 zx3Var = this.h0;
        if (zx3Var != null) {
            zx3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        kf9 kf9Var = this.O;
        if (kf9Var == null) {
            return;
        }
        if (this.h0.e) {
            this.fragmentView.setTranslationY(f);
            this.O.setTranslationY(0.0f);
            return;
        }
        kf9Var.setTranslationY(f);
    }

    @Override
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.P;
        if (m82Var != null) {
            m82Var.f();
        }
        zx3 zx3Var = this.h0;
        if (zx3Var != null) {
            zx3Var.v();
        }
        r7 r7Var = this.T;
        if (r7Var != null) {
            r7Var.G(true);
            if (!TextUtils.isEmpty(this.t0)) {
                this.T.P(this.t0, false);
                this.t0 = null;
                o0(this.T.getSearchField());
            }
            getParentActivity().getWindow().setSoftInputMode(32);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        r7 r7Var;
        if (z && (r7Var = this.T) != null) {
            nm.J3(r7Var.getSearchField());
        }
    }

    public final void p0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(emb.j(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    public final void q0(String str, String str2, boolean z, boolean z2) {
        String str3;
        String str4;
        String str5;
        if (this.r) {
            this.r = false;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
                this.y = 0;
            }
        }
        this.K = str;
        this.r = true;
        gj7 w1 = gj7.w1(this.currentAccount);
        gj7 w12 = gj7.w1(this.currentAccount);
        if (z) {
            str3 = w12.u3;
        } else {
            str3 = w12.v3;
        }
        TLObject g2 = w1.g2(str3);
        if (!(g2 instanceof qzc)) {
            if (z2 && !this.J) {
                this.J = true;
                ?? tLMethod = new TLMethod();
                gj7 w13 = gj7.w1(this.currentAccount);
                if (z) {
                    str5 = w13.u3;
                } else {
                    str5 = w13.v3;
                }
                tLMethod.username = str5;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ka1(this, z, (byte) 10));
                return;
            }
            return;
        }
        qzc qzcVar = (qzc) g2;
        ?? tLMethod2 = new TLMethod();
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        tLMethod2.query = str4;
        tLMethod2.bot = gj7.w1(this.currentAccount).u1(qzcVar);
        tLMethod2.offset = str2;
        yv1 yv1Var = this.Y;
        if (yv1Var != null) {
            long a = yv1Var.a();
            if (fj3.B(a)) {
                tLMethod2.peer = new TLObject();
            } else {
                tLMethod2.peer = getMessagesController().n1(a);
            }
        } else {
            tLMethod2.peer = new TLObject();
        }
        int i = this.H + 1;
        this.H = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new ih7(this, str, i, z, qzcVar));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void r0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (!hashMap.isEmpty() && this.w0 != null && !this.W) {
            zx3 zx3Var = this.h0;
            if (zx3Var != null && zx3Var.a.length() > 0) {
                Object obj = hashMap.get(this.c.get(0));
                if (obj instanceof uu6) {
                    ((uu6) obj).a = this.h0.getText().toString();
                } else if (obj instanceof yu6) {
                    ((yu6) obj).I = this.h0.getText().toString();
                }
            }
            this.W = true;
            this.w0.m(i, false, z);
            if (this.X != 2) {
                qh8 qh8Var = this.w0;
                if (qh8Var == null || qh8Var.d()) {
                    finishFragment();
                }
            }
        }
    }

    public final void s0(int i, boolean z) {
        this.L = i;
        this.M = z;
        if (i > 0 && this.a) {
            this.L = 1;
        }
    }

    public final boolean t0(boolean z, boolean z2) {
        boolean z3;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float M;
        float f5;
        float f6;
        float f7;
        float f8;
        float M2;
        if (this.h0 != null) {
            if (this.d0.getTag() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z != z3) {
                AnimatorSet animatorSet = this.o0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                FrameLayout frameLayout = this.d0;
                if (z) {
                    num = 1;
                } else {
                    num = null;
                }
                frameLayout.setTag(num);
                if (this.h0.getEditText().isFocused()) {
                    nm.x1(this.h0.getEditText());
                }
                this.h0.m(true);
                if (z) {
                    this.d0.setVisibility(0);
                    this.e0.setVisibility(0);
                }
                float f9 = 0.0f;
                float f10 = 0.2f;
                float f11 = 1.0f;
                if (z2) {
                    this.o0 = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    sx5 sx5Var = this.e0;
                    Property property = View.SCALE_X;
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(sx5Var, property, f5));
                    sx5 sx5Var2 = this.e0;
                    Property property2 = View.SCALE_Y;
                    if (z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(sx5Var2, property2, f6));
                    sx5 sx5Var3 = this.e0;
                    Property property3 = View.ALPHA;
                    if (z) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(sx5Var3, property3, f7));
                    ub ubVar = this.f0;
                    if (z) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ubVar, property, f8));
                    ub ubVar2 = this.f0;
                    if (z) {
                        f10 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ubVar2, property2, f10));
                    ub ubVar3 = this.f0;
                    if (!z) {
                        f11 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ubVar3, property3, f11));
                    FrameLayout frameLayout2 = this.d0;
                    Property property4 = View.TRANSLATION_Y;
                    if (z) {
                        M2 = 0.0f;
                    } else {
                        M2 = nm.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(frameLayout2, property4, M2));
                    View view = this.g0;
                    if (!z) {
                        f9 = nm.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(view, property4, f9));
                    this.o0.playTogether(arrayList);
                    this.o0.setInterpolator(new DecelerateInterpolator());
                    this.o0.setDuration(180L);
                    this.o0.addListener(new vl4(this, z, (byte) 20));
                    this.o0.start();
                    return true;
                }
                sx5 sx5Var4 = this.e0;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                sx5Var4.setScaleX(f);
                sx5 sx5Var5 = this.e0;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                sx5Var5.setScaleY(f2);
                sx5 sx5Var6 = this.e0;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                sx5Var6.setAlpha(f3);
                ub ubVar4 = this.f0;
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.2f;
                }
                ubVar4.setScaleX(f4);
                ub ubVar5 = this.f0;
                if (z) {
                    f10 = 1.0f;
                }
                ubVar5.setScaleY(f10);
                ub ubVar6 = this.f0;
                if (!z) {
                    f11 = 0.0f;
                }
                ubVar6.setAlpha(f11);
                FrameLayout frameLayout3 = this.d0;
                if (z) {
                    M = 0.0f;
                } else {
                    M = nm.M(48.0f);
                }
                frameLayout3.setTranslationY(M);
                View view2 = this.g0;
                if (!z) {
                    f9 = nm.M(48.0f);
                }
                view2.setTranslationY(f9);
                if (!z) {
                    this.d0.setVisibility(4);
                    this.e0.setVisibility(4);
                }
                return true;
            }
        }
        return false;
    }

    public final void u0() {
        boolean z;
        if (this.e) {
            int childCount = this.O.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.O.getChildAt(i);
                boolean z2 = childAt instanceof lg8;
                lu6 lu6Var = this.N;
                ArrayList arrayList = this.c;
                if (z2) {
                    lg8 lg8Var = (lg8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    int i2 = -1;
                    if (lu6Var != null) {
                        uu6 uu6Var = (uu6) lu6Var.e.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(Integer.valueOf(uu6Var.C));
                        }
                        lg8Var.setNum(i2);
                    } else {
                        yu6 yu6Var = (yu6) this.f.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(yu6Var.B);
                        }
                        lg8Var.setNum(i2);
                    }
                } else if (childAt instanceof hna) {
                    hna hnaVar = (hna) childAt;
                    if (arrayList.indexOf(Integer.valueOf(((uu6) lu6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hnaVar.b(z, false);
                }
            }
        }
    }

    public final void v0(int i) {
        boolean z;
        float f;
        int size = this.b.size();
        ub ubVar = this.f0;
        boolean z2 = true;
        if (size == 0) {
            ubVar.setPivotX(0.0f);
            this.f0.setPivotY(0.0f);
            if (i == 0) {
                z2 = false;
            }
            t0(false, z2);
            return;
        }
        ubVar.invalidate();
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!t0(true, z) && i != 0) {
            this.f0.setPivotX(nm.M(21.0f));
            this.f0.setPivotY(nm.M(12.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            ub ubVar2 = this.f0;
            Property property = View.SCALE_X;
            float f2 = 0.9f;
            if (i == 1) {
                f = 1.1f;
            } else {
                f = 0.9f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ubVar2, property, f, 1.0f);
            ub ubVar3 = this.f0;
            Property property2 = View.SCALE_Y;
            if (i == 1) {
                f2 = 1.1f;
            }
            animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(ubVar3, property2, f2, 1.0f));
            animatorSet.setInterpolator(new OvershootInterpolator());
            animatorSet.setDuration(180L);
            animatorSet.start();
            return;
        }
        this.f0.setPivotX(0.0f);
        this.f0.setPivotY(0.0f);
    }

    public final void w0() {
        String str;
        m82 m82Var = this.P;
        if (m82Var != null) {
            m82Var.f();
        }
        if (!this.r && (this.n.size() <= 0 || ((str = this.w) != null && !TextUtils.isEmpty(str)))) {
            this.R.e(false, true);
        } else {
            this.R.e(true, true);
        }
    }
}
