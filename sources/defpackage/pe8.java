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
public final class pe8 extends e implements ss7 {
    public final int A0;
    public final ie8 B0;
    public int H;
    public final boolean I;
    public boolean J;
    public String K;
    public int L;
    public boolean M;
    public final ur6 N;
    public rb9 O;
    public st P;
    public me8 Q;
    public r5b R;
    public yl2 S;
    public t7 T;
    public c8 U;
    public int V;
    public boolean W;
    public final byte X;
    public final wu1 Y;
    public vc9 Z;
    public final boolean a;
    public byte a0;
    public final HashMap b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public Editable d;
    public FrameLayout d0;
    public boolean e;
    public ju5 e0;
    public final ArrayList f;
    public wb f0;
    public View g0;
    public final HashMap h;
    public jw3 h0;
    public ImageView i0;
    public le8 j0;
    public byte k0;
    public final TextPaint l0;
    public final RectF m0;
    public final ArrayList n;
    public final Paint n0;
    public AnimatorSet o0;
    public boolean p0;
    public o8 q0;
    public boolean r;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout r0;
    public boolean s;
    public c8[] s0;
    public String t0;
    public boolean u0;
    public final boolean v0;
    public String w;
    public ne8 w0;
    public String x;
    public oe8 x0;
    public int y;
    public final int y0;
    public final int z0;

    public pe8(int i, ur6 ur6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, wu1 wu1Var, boolean z2) {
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
        this.B0 = new ie8(this);
        this.N = ur6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.X = i2;
        this.Y = wu1Var;
        this.I = z;
        this.v0 = z2;
        if (ur6Var == null) {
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
            this.y0 = ave.dh;
            this.z0 = ave.Qg;
            this.A0 = ave.Rg;
            return;
        }
        this.y0 = ave.b5;
        this.z0 = ave.d5;
        this.A0 = ave.C5;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.X9));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        this.c0 = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.y0;
        bwe.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.z0;
        bwe.l(aVar2, 5, i2, null);
        bwe.l(this.actionBar, 1, i2, null);
        bwe.l(this.actionBar, 3, this.A0, null);
        this.actionBar.setBackButtonImage(2131231249);
        boolean z2 = this.a;
        ur6 ur6Var = this.N;
        if (ur6Var != null) {
            this.actionBar.setTitle(ur6Var.c);
        } else if (!z2) {
            this.actionBar.setTitle(rf6.M0(2131745290, null));
        } else if (z2) {
            this.actionBar.setTitle(rf6.M0(2131745293, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 25));
        if (this.p0) {
            t7 a = this.actionBar.y().a(0, 2131231253);
            a.setSubMenuDelegate(new je8(this, (byte) 0));
            this.U = a.e(1, 2131232223, rf6.M0(2131744868, null));
            a.e(2, 2131232280, rf6.M0(2131747328, null));
        }
        if (ur6Var == null) {
            t7 a2 = this.actionBar.y().a(0, 2131232517);
            a2.O();
            a2.L = new wn0(this);
            this.T = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            bwe.X(searchField, i2, null);
            bwe.v(searchField, i2, null);
            bwe.D(searchField, ave.Ge, null);
            if (!z2) {
                this.T.setSearchFieldHint(rf6.M0(2131745290, null));
            } else if (z2) {
                this.T.setSearchFieldHint(rf6.M0(2131745293, null));
            }
        }
        le8 le8Var = new le8(this, context);
        this.j0 = le8Var;
        bwe.h(i, null, le8Var);
        this.fragmentView = this.j0;
        rb9 rb9Var = new rb9(context, null);
        this.O = rb9Var;
        rb9Var.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(50.0f));
        this.O.setClipToPadding(false);
        this.O.setHorizontalScrollBarEnabled(false);
        this.O.setVerticalScrollBarEnabled(false);
        this.O.setItemAnimator(null);
        this.O.setLayoutAnimation(null);
        rb9 rb9Var2 = this.O;
        ?? va5Var = new va5(4);
        this.Q = va5Var;
        rb9Var2.setLayoutManager(va5Var);
        this.Q.O = new rv(this, (byte) 16);
        this.j0.addView(this.O, g2i.e(-1, -1, 51));
        rb9 rb9Var3 = this.O;
        st stVar = new st((byte) 20, context, this);
        this.P = stVar;
        rb9Var3.setAdapter(stVar);
        bwe.H(this.O, i, null);
        this.O.setOnItemClickListener(new si4(this, (byte) 20));
        if (this.L != 1) {
            this.O.setOnItemLongClickListener(new he8(this, (byte) 3));
        }
        vc9 vc9Var = new vc9(new g88(this, (byte) 3));
        this.Z = vc9Var;
        if (this.L != 1) {
            this.O.k(vc9Var);
        }
        yl2 yl2Var = new yl2(context, getResourceProvider(), (byte) 3);
        this.S = yl2Var;
        yl2Var.setAlpha(0.0f);
        this.S.setVisibility(8);
        r5b r5bVar = new r5b(context, this.S, 1, getResourceProvider());
        this.R = r5bVar;
        r5bVar.setAnimateLayoutChange(true);
        this.R.d.setTypeface(Typeface.DEFAULT);
        this.R.d.setTextSize(1, 16.0f);
        bwe.X(this.R.d, ave.s6, getResourceProvider());
        this.R.addView(this.S, 0);
        r5b r5bVar2 = this.R;
        if (ur6Var != null) {
            r5bVar2.d.setText(rf6.M0(2131747716, null));
        } else {
            r5bVar2.d.setText(rf6.M0(2131747705, null));
        }
        this.R.e(false, false);
        this.j0.addView(this.R, g2i.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.O.setOnScrollListener(new q87(this, (byte) 6));
        if (ur6Var == null) {
            v0();
        }
        if (this.u0) {
            View view = new View(context);
            this.g0 = view;
            view.setBackgroundResource(2131231247);
            this.g0.setTranslationY(pm.M(48.0f));
            this.j0.addView(this.g0, g2i.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            bwe.h(i, null, frameLayout);
            this.d0.setVisibility(4);
            this.d0.setTranslationY(pm.M(48.0f));
            this.j0.addView(this.d0, g2i.e(-1, 48, 83));
            this.d0.setOnTouchListener(new n42((byte) 16));
            jw3 jw3Var = this.h0;
            if (jw3Var != null) {
                jw3Var.q();
            }
            this.h0 = new jw3(context, this.j0, null, 1, false, null);
            this.h0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(gg7.w1(zhf.w0).J0())});
            this.h0.setHint(rf6.M0(2131754447, null));
            this.h0.v();
            xv3 editText = this.h0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.d0.addView(this.h0, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.h0.setText(editable);
            }
            this.h0.getEditText().addTextChangedListener(new ez4(this, (byte) 18));
            ju5 ju5Var = new ju5((byte) 12, context, this);
            this.e0 = ju5Var;
            ju5Var.setFocusable(true);
            this.e0.setFocusableInTouchMode(true);
            this.e0.setVisibility(4);
            this.e0.setScaleX(0.2f);
            this.e0.setScaleY(0.2f);
            this.e0.setAlpha(0.0f);
            this.j0.addView(this.e0, g2i.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.i0 = new ImageView(context);
            this.i0.setBackgroundDrawable(ave.g0(pm.M(56.0f), ave.v0(null, ave.M5, false), ave.v0(null, ave.N5, false)));
            this.i0.setImageResource(2131230880);
            this.i0.setImportantForAccessibility(2);
            bwe.s(this.i0, ave.O5, null, PorterDuff.Mode.MULTIPLY);
            this.i0.setScaleType(ImageView.ScaleType.CENTER);
            this.i0.setOutlineProvider(new jk((byte) 8));
            this.e0.addView(this.i0, g2i.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.i0.setOnClickListener(new ln6(this, (byte) 20));
            this.i0.setOnLongClickListener(new lu(this, (byte) 10));
            TextPaint textPaint = this.l0;
            textPaint.setTextSize(pm.M(12.0f));
            textPaint.setTypeface(pm.o());
            wb wbVar = new wb((byte) 28, context, this);
            this.f0 = wbVar;
            wbVar.setAlpha(0.0f);
            this.f0.setScaleX(0.2f);
            this.f0.setScaleY(0.2f);
            this.j0.addView(this.f0, g2i.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.X != 0) {
                this.h0.setVisibility(8);
            }
        }
        if ((ur6Var != null || !z2 || z2) && this.M) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.O.setEmptyView(this.R);
        rb9 rb9Var4 = this.O;
        rb9Var4.a2 = true;
        rb9Var4.b2 = false;
        u0(0);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.j0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.y0));
        arrayList.add(new dwe(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.y0));
        arrayList.add(new dwe(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.z0));
        arrayList.add(new dwe(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.z0));
        arrayList.add(new dwe(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.A0));
        arrayList.add(new dwe(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.z0));
        t7 t7Var = this.T;
        if (t7Var != null) {
            editTextBoldCursor = t7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new dwe(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.z0));
        arrayList.add(new dwe(this.O, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.y0));
        arrayList.add(new dwe(this.O, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.R9));
        return arrayList;
    }

    public final int i0(int i, Object obj) {
        Object obj2;
        boolean z = obj instanceof ds6;
        if (z) {
            obj2 = Integer.valueOf(((ds6) obj).C);
        } else if (obj instanceof hs6) {
            obj2 = ((hs6) obj).B;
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
                t0();
            }
            if (i >= 0) {
                if (z) {
                    ((ds6) obj).e();
                } else if (obj instanceof hs6) {
                    ((hs6) obj).e();
                }
                this.B0.X(i);
            }
            return indexOf;
        }
        hashMap.put(obj2, obj);
        arrayList.add(obj2);
        return -1;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (pm.B(ave.v0(null, ave.U6, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    public final void j0() {
        this.n.clear();
        st stVar = this.P;
        if (stVar != null) {
            stVar.f();
        }
        this.R.e(false, true);
        o0();
    }

    public final id8 k0(int i) {
        int childCount = this.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.O.getChildAt(i2);
            if (childAt instanceof id8) {
                id8 id8Var = (id8) childAt;
                int intValue = ((Integer) id8Var.getTag()).intValue();
                ur6 ur6Var = this.N;
                if (ur6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= ur6Var.e.size())) {
                    if (intValue == i) {
                        return id8Var;
                    }
                }
            }
        }
        return null;
    }

    public final void l0(TLObject tLObject, boolean z) {
        hid hidVar = (hid) tLObject;
        gg7.w1(this.currentAccount).o4(hidVar.users, false);
        gg7.w1(this.currentAccount).h4(hidVar.chats, false);
        wi7.c0(this.currentAccount).s1(hidVar.users, hidVar.chats, true, true);
        String str = this.K;
        this.K = null;
        p0(str, "", z, false);
    }

    public final void m0(View view, Object obj) {
        boolean z;
        int i = 1;
        if (i0(-1, obj) == -1) {
            z = true;
        } else {
            z = false;
        }
        if (view instanceof qia) {
            ((qia) view).b(this.c.contains(Integer.valueOf(((ds6) this.N.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        if (!z) {
            i = 2;
        }
        u0(i);
        this.w0.w();
    }

    public final void n0(EditTextBoldCursor editTextBoldCursor) {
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
        p0(obj, "", z, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.R.d.setText(rf6.M0(2131747705, null));
        } else {
            this.R.d.setText(rf6.a0("NoResultFoundFor", null, 2131747702, this.w));
        }
        v0();
    }

    public final void o0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(loa.k(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        jw3 jw3Var = this.h0;
        if (jw3Var != null && jw3Var.e) {
            if (z) {
                jw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ws7.f(this.currentAccount).n(this, ws7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        jw3 jw3Var = this.h0;
        if (jw3Var != null) {
            jw3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        rb9 rb9Var = this.O;
        if (rb9Var == null) {
            return;
        }
        if (this.h0.e) {
            this.fragmentView.setTranslationY(f);
            this.O.setTranslationY(0.0f);
            return;
        }
        rb9Var.setTranslationY(f);
    }

    @Override
    public final void onResume() {
        super.onResume();
        st stVar = this.P;
        if (stVar != null) {
            stVar.f();
        }
        jw3 jw3Var = this.h0;
        if (jw3Var != null) {
            jw3Var.v();
        }
        t7 t7Var = this.T;
        if (t7Var != null) {
            t7Var.H(true);
            if (!TextUtils.isEmpty(this.t0)) {
                this.T.Q(this.t0, false);
                this.t0 = null;
                n0(this.T.getSearchField());
            }
            getParentActivity().getWindow().setSoftInputMode(32);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        t7 t7Var;
        if (z && (t7Var = this.T) != null) {
            pm.J3(t7Var.getSearchField());
        }
    }

    public final void p0(String str, String str2, boolean z, boolean z2) {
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
        gg7 w1 = gg7.w1(this.currentAccount);
        gg7 w12 = gg7.w1(this.currentAccount);
        if (z) {
            str3 = w12.u3;
        } else {
            str3 = w12.v3;
        }
        TLObject g2 = w1.g2(str3);
        if (!(g2 instanceof s8d)) {
            if (z2 && !this.J) {
                this.J = true;
                ?? tLMethod = new TLMethod();
                gg7 w13 = gg7.w1(this.currentAccount);
                if (z) {
                    str5 = w13.u3;
                } else {
                    str5 = w13.v3;
                }
                tLMethod.username = str5;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new x91(this, z, (byte) 10));
                return;
            }
            return;
        }
        s8d s8dVar = (s8d) g2;
        ?? tLMethod2 = new TLMethod();
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        tLMethod2.query = str4;
        tLMethod2.bot = gg7.w1(this.currentAccount).u1(s8dVar);
        tLMethod2.offset = str2;
        wu1 wu1Var = this.Y;
        if (wu1Var != null) {
            long a = wu1Var.a();
            if (nth.B(a)) {
                tLMethod2.peer = new TLObject();
            } else {
                tLMethod2.peer = getMessagesController().n1(a);
            }
        } else {
            tLMethod2.peer = new TLObject();
        }
        int i = this.H + 1;
        this.H = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new ee7(this, str, i, z, s8dVar));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void q0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (!hashMap.isEmpty() && this.w0 != null && !this.W) {
            jw3 jw3Var = this.h0;
            if (jw3Var != null && jw3Var.a.length() > 0) {
                Object obj = hashMap.get(this.c.get(0));
                if (obj instanceof ds6) {
                    ((ds6) obj).a = this.h0.getText().toString();
                } else if (obj instanceof hs6) {
                    ((hs6) obj).I = this.h0.getText().toString();
                }
            }
            this.W = true;
            this.w0.d0(i, false, z);
            if (this.X != 2) {
                ne8 ne8Var = this.w0;
                if (ne8Var == null || ne8Var.e()) {
                    finishFragment();
                }
            }
        }
    }

    public final void r0(int i, boolean z) {
        this.L = i;
        this.M = z;
        if (i > 0 && this.a) {
            this.L = 1;
        }
    }

    public final boolean s0(boolean z, boolean z2) {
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
                    pm.x1(this.h0.getEditText());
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
                    ju5 ju5Var = this.e0;
                    Property property = View.SCALE_X;
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ju5Var, property, f5));
                    ju5 ju5Var2 = this.e0;
                    Property property2 = View.SCALE_Y;
                    if (z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ju5Var2, property2, f6));
                    ju5 ju5Var3 = this.e0;
                    Property property3 = View.ALPHA;
                    if (z) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ju5Var3, property3, f7));
                    wb wbVar = this.f0;
                    if (z) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(wbVar, property, f8));
                    wb wbVar2 = this.f0;
                    if (z) {
                        f10 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(wbVar2, property2, f10));
                    wb wbVar3 = this.f0;
                    if (!z) {
                        f11 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(wbVar3, property3, f11));
                    FrameLayout frameLayout2 = this.d0;
                    Property property4 = View.TRANSLATION_Y;
                    if (z) {
                        M2 = 0.0f;
                    } else {
                        M2 = pm.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(frameLayout2, property4, M2));
                    View view = this.g0;
                    if (!z) {
                        f9 = pm.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(view, property4, f9));
                    this.o0.playTogether(arrayList);
                    this.o0.setInterpolator(new DecelerateInterpolator());
                    this.o0.setDuration(180L);
                    this.o0.addListener(new ij4(this, z, (byte) 20));
                    this.o0.start();
                    return true;
                }
                ju5 ju5Var4 = this.e0;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                ju5Var4.setScaleX(f);
                ju5 ju5Var5 = this.e0;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                ju5Var5.setScaleY(f2);
                ju5 ju5Var6 = this.e0;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ju5Var6.setAlpha(f3);
                wb wbVar4 = this.f0;
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.2f;
                }
                wbVar4.setScaleX(f4);
                wb wbVar5 = this.f0;
                if (z) {
                    f10 = 1.0f;
                }
                wbVar5.setScaleY(f10);
                wb wbVar6 = this.f0;
                if (!z) {
                    f11 = 0.0f;
                }
                wbVar6.setAlpha(f11);
                FrameLayout frameLayout3 = this.d0;
                if (z) {
                    M = 0.0f;
                } else {
                    M = pm.M(48.0f);
                }
                frameLayout3.setTranslationY(M);
                View view2 = this.g0;
                if (!z) {
                    f9 = pm.M(48.0f);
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

    public final void t0() {
        boolean z;
        if (this.e) {
            int childCount = this.O.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.O.getChildAt(i);
                boolean z2 = childAt instanceof id8;
                ur6 ur6Var = this.N;
                ArrayList arrayList = this.c;
                if (z2) {
                    id8 id8Var = (id8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    int i2 = -1;
                    if (ur6Var != null) {
                        ds6 ds6Var = (ds6) ur6Var.e.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(Integer.valueOf(ds6Var.C));
                        }
                        id8Var.setNum(i2);
                    } else {
                        hs6 hs6Var = (hs6) this.f.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(hs6Var.B);
                        }
                        id8Var.setNum(i2);
                    }
                } else if (childAt instanceof qia) {
                    qia qiaVar = (qia) childAt;
                    if (arrayList.indexOf(Integer.valueOf(((ds6) ur6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qiaVar.b(z, false);
                }
            }
        }
    }

    public final void u0(int i) {
        boolean z;
        float f;
        int size = this.b.size();
        wb wbVar = this.f0;
        boolean z2 = true;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            this.f0.setPivotY(0.0f);
            if (i == 0) {
                z2 = false;
            }
            s0(false, z2);
            return;
        }
        wbVar.invalidate();
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!s0(true, z) && i != 0) {
            this.f0.setPivotX(pm.M(21.0f));
            this.f0.setPivotY(pm.M(12.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            wb wbVar2 = this.f0;
            Property property = View.SCALE_X;
            float f2 = 0.9f;
            if (i == 1) {
                f = 1.1f;
            } else {
                f = 0.9f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wbVar2, property, f, 1.0f);
            wb wbVar3 = this.f0;
            Property property2 = View.SCALE_Y;
            if (i == 1) {
                f2 = 1.1f;
            }
            animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(wbVar3, property2, f2, 1.0f));
            animatorSet.setInterpolator(new OvershootInterpolator());
            animatorSet.setDuration(180L);
            animatorSet.start();
            return;
        }
        this.f0.setPivotX(0.0f);
        this.f0.setPivotY(0.0f);
    }

    public final void v0() {
        String str;
        st stVar = this.P;
        if (stVar != null) {
            stVar.f();
        }
        if (!this.r && (this.n.size() <= 0 || ((str = this.w) != null && !TextUtils.isEmpty(str)))) {
            this.R.e(false, true);
        } else {
            this.R.e(true, true);
        }
    }
}
