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
public final class kj8 extends e implements ax7 {
    public final int A0;
    public final ej8 B0;
    public int H;
    public final boolean I;
    public boolean J;
    public String K;
    public int L;
    public boolean M;
    public final rv6 N;
    public ch9 O;
    public n82 P;
    public gj8 Q;
    public scb R;
    public mn2 S;
    public r7 T;
    public a8 U;
    public int V;
    public boolean W;
    public final byte X;
    public final yv1 Y;
    public gi9 Z;
    public final boolean a;
    public byte a0;
    public final HashMap b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public Editable d;
    public FrameLayout d0;
    public boolean e;
    public tx5 e0;
    public final ArrayList f;
    public ub f0;
    public View g0;
    public final HashMap h;
    public ay3 h0;
    public ImageView i0;
    public fj8 j0;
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
    public ij8 w0;
    public String x;
    public jj8 x0;
    public int y;
    public final int y0;
    public final int z0;

    public kj8(int i, rv6 rv6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, yv1 yv1Var, boolean z2) {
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
        this.B0 = new ej8(this);
        this.N = rv6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.X = i2;
        this.Y = yv1Var;
        this.I = z;
        this.v0 = z2;
        if (rv6Var == null) {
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
            this.y0 = yle.dh;
            this.z0 = yle.Qg;
            this.A0 = yle.Rg;
            return;
        }
        this.y0 = yle.b5;
        this.z0 = yle.d5;
        this.A0 = yle.C5;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.X9));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        this.c0 = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.y0;
        ane.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.z0;
        ane.l(aVar2, 5, i2, null);
        ane.l(this.actionBar, 1, i2, null);
        ane.l(this.actionBar, 3, this.A0, null);
        this.actionBar.setBackButtonImage(2131231249);
        boolean z2 = this.a;
        rv6 rv6Var = this.N;
        if (rv6Var != null) {
            this.actionBar.setTitle(rv6Var.c);
        } else if (!z2) {
            this.actionBar.setTitle(fj6.M0(2131745290, null));
        } else if (z2) {
            this.actionBar.setTitle(fj6.M0(2131745293, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 23));
        if (this.p0) {
            r7 a = this.actionBar.y().a(0, 2131231253);
            a.setSubMenuDelegate(new xa8(this, (byte) 3));
            this.U = a.e(1, 2131232223, fj6.M0(2131744868, null));
            a.e(2, 2131232280, fj6.M0(2131747328, null));
        }
        if (rv6Var == null) {
            r7 a2 = this.actionBar.y().a(0, 2131232517);
            a2.O();
            a2.L = new co0(this);
            this.T = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            ane.X(searchField, i2, null);
            ane.v(searchField, i2, null);
            ane.D(searchField, yle.Ge, null);
            if (!z2) {
                this.T.setSearchFieldHint(fj6.M0(2131745290, null));
            } else if (z2) {
                this.T.setSearchFieldHint(fj6.M0(2131745293, null));
            }
        }
        fj8 fj8Var = new fj8(this, context);
        this.j0 = fj8Var;
        ane.h(i, null, fj8Var);
        this.fragmentView = this.j0;
        ch9 ch9Var = new ch9(context, null);
        this.O = ch9Var;
        ch9Var.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(50.0f));
        this.O.setClipToPadding(false);
        this.O.setHorizontalScrollBarEnabled(false);
        this.O.setVerticalScrollBarEnabled(false);
        this.O.setItemAnimator(null);
        this.O.setLayoutAnimation(null);
        ch9 ch9Var2 = this.O;
        ?? pd5Var = new pd5(4);
        this.Q = pd5Var;
        ch9Var2.setLayoutManager(pd5Var);
        this.Q.O = new ts0(this, (byte) 14);
        this.j0.addView(this.O, euh.e(-1, -1, 51));
        ch9 ch9Var3 = this.O;
        n82 n82Var = new n82(this, context, (byte) 16);
        this.P = n82Var;
        ch9Var3.setAdapter(n82Var);
        ane.H(this.O, i, null);
        this.O.setOnItemClickListener(new el4(this, (byte) 20));
        if (this.L != 1) {
            this.O.setOnItemLongClickListener(new dj8(this, (byte) 3));
        }
        gi9 gi9Var = new gi9(new nk4(this));
        this.Z = gi9Var;
        if (this.L != 1) {
            this.O.k(gi9Var);
        }
        mn2 mn2Var = new mn2(context, getResourceProvider(), (byte) 3);
        this.S = mn2Var;
        mn2Var.setAlpha(0.0f);
        this.S.setVisibility(8);
        scb scbVar = new scb(context, this.S, 1, getResourceProvider());
        this.R = scbVar;
        scbVar.setAnimateLayoutChange(true);
        this.R.d.setTypeface(Typeface.DEFAULT);
        this.R.d.setTextSize(1, 16.0f);
        ane.X(this.R.d, yle.s6, getResourceProvider());
        this.R.addView(this.S, 0);
        scb scbVar2 = this.R;
        if (rv6Var != null) {
            scbVar2.d.setText(fj6.M0(2131747716, null));
        } else {
            scbVar2.d.setText(fj6.M0(2131747705, null));
        }
        this.R.e(false, false);
        this.j0.addView(this.R, euh.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.O.setOnScrollListener(new xd7(this, (byte) 5));
        if (rv6Var == null) {
            w0();
        }
        if (this.u0) {
            View view = new View(context);
            this.g0 = view;
            view.setBackgroundResource(2131231247);
            this.g0.setTranslationY(nm.M(48.0f));
            this.j0.addView(this.g0, euh.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            ane.h(i, null, frameLayout);
            this.d0.setVisibility(4);
            this.d0.setTranslationY(nm.M(48.0f));
            this.j0.addView(this.d0, euh.e(-1, 48, 83));
            this.d0.setOnTouchListener(new r52((byte) 16));
            ay3 ay3Var = this.h0;
            if (ay3Var != null) {
                ay3Var.q();
            }
            this.h0 = new ay3(context, this.j0, null, 1, false, null);
            this.h0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(mk7.w1(t9f.w0).J0())});
            this.h0.setHint(fj6.M0(2131754447, null));
            this.h0.v();
            ox3 editText = this.h0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.d0.addView(this.h0, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.h0.setText(editable);
            }
            this.h0.getEditText().addTextChangedListener(new i25(this, (byte) 14));
            tx5 tx5Var = new tx5((byte) 12, context, this);
            this.e0 = tx5Var;
            tx5Var.setFocusable(true);
            this.e0.setFocusableInTouchMode(true);
            this.e0.setVisibility(4);
            this.e0.setScaleX(0.2f);
            this.e0.setScaleY(0.2f);
            this.e0.setAlpha(0.0f);
            this.j0.addView(this.e0, euh.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.i0 = new ImageView(context);
            this.i0.setBackgroundDrawable(yle.g0(nm.M(56.0f), yle.v0(null, yle.M5, false), yle.v0(null, yle.N5, false)));
            this.i0.setImageResource(2131230880);
            this.i0.setImportantForAccessibility(2);
            ane.s(this.i0, yle.O5, null, PorterDuff.Mode.MULTIPLY);
            this.i0.setScaleType(ImageView.ScaleType.CENTER);
            this.i0.setOutlineProvider(new hk((byte) 8));
            this.e0.addView(this.i0, euh.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.i0.setOnClickListener(new cr6(this, (byte) 20));
            this.i0.setOnLongClickListener(new ku(this, (byte) 10));
            TextPaint textPaint = this.l0;
            textPaint.setTextSize(nm.M(12.0f));
            textPaint.setTypeface(nm.o());
            ub ubVar = new ub((byte) 27, context, this);
            this.f0 = ubVar;
            ubVar.setAlpha(0.0f);
            this.f0.setScaleX(0.2f);
            this.f0.setScaleY(0.2f);
            this.j0.addView(this.f0, euh.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.X != 0) {
                this.h0.setVisibility(8);
            }
        }
        if ((rv6Var != null || !z2 || z2) && this.M) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.O.setEmptyView(this.R);
        ch9 ch9Var4 = this.O;
        ch9Var4.a2 = true;
        ch9Var4.b2 = false;
        v0(0);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.j0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.y0));
        arrayList.add(new cne(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.y0));
        arrayList.add(new cne(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.z0));
        arrayList.add(new cne(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.z0));
        arrayList.add(new cne(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.A0));
        arrayList.add(new cne(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.z0));
        r7 r7Var = this.T;
        if (r7Var != null) {
            editTextBoldCursor = r7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new cne(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.z0));
        arrayList.add(new cne(this.O, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.y0));
        arrayList.add(new cne(this.O, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.R9));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (nm.B(yle.v0(null, yle.U6, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    public final int j0(int i, Object obj) {
        Object obj2;
        boolean z = obj instanceof bw6;
        if (z) {
            obj2 = Integer.valueOf(((bw6) obj).C);
        } else if (obj instanceof fw6) {
            obj2 = ((fw6) obj).B;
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
                    ((bw6) obj).e();
                } else if (obj instanceof fw6) {
                    ((fw6) obj).e();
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
        n82 n82Var = this.P;
        if (n82Var != null) {
            n82Var.f();
        }
        this.R.e(false, true);
        p0();
    }

    public final ei8 l0(int i) {
        int childCount = this.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.O.getChildAt(i2);
            if (childAt instanceof ei8) {
                ei8 ei8Var = (ei8) childAt;
                int intValue = ((Integer) ei8Var.getTag()).intValue();
                rv6 rv6Var = this.N;
                if (rv6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= rv6Var.e.size())) {
                    if (intValue == i) {
                        return ei8Var;
                    }
                }
            }
        }
        return null;
    }

    public final void m0(TLObject tLObject, boolean z) {
        fad fadVar = (fad) tLObject;
        mk7.w1(this.currentAccount).o4(fadVar.users, false);
        mk7.w1(this.currentAccount).h4(fadVar.chats, false);
        cn7.c0(this.currentAccount).s1(fadVar.users, fadVar.chats, true, true);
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
        if (view instanceof cpa) {
            ((cpa) view).b(this.c.contains(Integer.valueOf(((bw6) this.N.e.get(((Integer) view.getTag()).intValue())).C)), true);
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
            this.R.d.setText(fj6.M0(2131747705, null));
        } else {
            this.R.d.setText(fj6.a0("NoResultFoundFor", null, 2131747702, this.w));
        }
        w0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ay3 ay3Var = this.h0;
        if (ay3Var != null && ay3Var.e) {
            if (z) {
                ay3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ex7.f(this.currentAccount).n(this, ex7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        ay3 ay3Var = this.h0;
        if (ay3Var != null) {
            ay3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        ch9 ch9Var = this.O;
        if (ch9Var == null) {
            return;
        }
        if (this.h0.e) {
            this.fragmentView.setTranslationY(f);
            this.O.setTranslationY(0.0f);
            return;
        }
        ch9Var.setTranslationY(f);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.P;
        if (n82Var != null) {
            n82Var.f();
        }
        ay3 ay3Var = this.h0;
        if (ay3Var != null) {
            ay3Var.v();
        }
        r7 r7Var = this.T;
        if (r7Var != null) {
            r7Var.H(true);
            if (!TextUtils.isEmpty(this.t0)) {
                this.T.Q(this.t0, false);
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
            edit.putString(mob.j(i, "recent"), (String) this.n.get(i));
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
        mk7 w1 = mk7.w1(this.currentAccount);
        mk7 w12 = mk7.w1(this.currentAccount);
        if (z) {
            str3 = w12.u3;
        } else {
            str3 = w12.v3;
        }
        TLObject g2 = w1.g2(str3);
        if (!(g2 instanceof k2d)) {
            if (z2 && !this.J) {
                this.J = true;
                ?? tLMethod = new TLMethod();
                mk7 w13 = mk7.w1(this.currentAccount);
                if (z) {
                    str5 = w13.u3;
                } else {
                    str5 = w13.v3;
                }
                tLMethod.username = str5;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new la1(this, z, (byte) 10));
                return;
            }
            return;
        }
        k2d k2dVar = (k2d) g2;
        ?? tLMethod2 = new TLMethod();
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        tLMethod2.query = str4;
        tLMethod2.bot = mk7.w1(this.currentAccount).u1(k2dVar);
        tLMethod2.offset = str2;
        yv1 yv1Var = this.Y;
        if (yv1Var != null) {
            long a = yv1Var.a();
            if (gj3.B(a)) {
                tLMethod2.peer = new TLObject();
            } else {
                tLMethod2.peer = getMessagesController().n1(a);
            }
        } else {
            tLMethod2.peer = new TLObject();
        }
        int i = this.H + 1;
        this.H = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new ni7(this, str, i, z, k2dVar));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void r0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (!hashMap.isEmpty() && this.w0 != null && !this.W) {
            ay3 ay3Var = this.h0;
            if (ay3Var != null && ay3Var.a.length() > 0) {
                Object obj = hashMap.get(this.c.get(0));
                if (obj instanceof bw6) {
                    ((bw6) obj).a = this.h0.getText().toString();
                } else if (obj instanceof fw6) {
                    ((fw6) obj).I = this.h0.getText().toString();
                }
            }
            this.W = true;
            this.w0.n(i, false, z);
            if (this.X != 2) {
                ij8 ij8Var = this.w0;
                if (ij8Var == null || ij8Var.d()) {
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
                    tx5 tx5Var = this.e0;
                    Property property = View.SCALE_X;
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(tx5Var, property, f5));
                    tx5 tx5Var2 = this.e0;
                    Property property2 = View.SCALE_Y;
                    if (z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(tx5Var2, property2, f6));
                    tx5 tx5Var3 = this.e0;
                    Property property3 = View.ALPHA;
                    if (z) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(tx5Var3, property3, f7));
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
                    this.o0.addListener(new wl4(this, z, (byte) 20));
                    this.o0.start();
                    return true;
                }
                tx5 tx5Var4 = this.e0;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                tx5Var4.setScaleX(f);
                tx5 tx5Var5 = this.e0;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                tx5Var5.setScaleY(f2);
                tx5 tx5Var6 = this.e0;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                tx5Var6.setAlpha(f3);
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
                boolean z2 = childAt instanceof ei8;
                rv6 rv6Var = this.N;
                ArrayList arrayList = this.c;
                if (z2) {
                    ei8 ei8Var = (ei8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    int i2 = -1;
                    if (rv6Var != null) {
                        bw6 bw6Var = (bw6) rv6Var.e.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(Integer.valueOf(bw6Var.C));
                        }
                        ei8Var.setNum(i2);
                    } else {
                        fw6 fw6Var = (fw6) this.f.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(fw6Var.B);
                        }
                        ei8Var.setNum(i2);
                    }
                } else if (childAt instanceof cpa) {
                    cpa cpaVar = (cpa) childAt;
                    if (arrayList.indexOf(Integer.valueOf(((bw6) rv6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cpaVar.b(z, false);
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
        n82 n82Var = this.P;
        if (n82Var != null) {
            n82Var.f();
        }
        if (!this.r && (this.n.size() <= 0 || ((str = this.w) != null && !TextUtils.isEmpty(str)))) {
            this.R.e(false, true);
        } else {
            this.R.e(true, true);
        }
    }
}
