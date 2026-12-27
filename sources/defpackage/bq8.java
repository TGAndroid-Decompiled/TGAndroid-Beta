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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class bq8 extends e implements a38 {
    public final int A0;
    public final up8 B0;
    public int H;
    public final boolean I;
    public boolean J;
    public String K;
    public int L;
    public boolean M;
    public final j17 N;
    public oo9 O;
    public ma2 P;
    public xp8 Q;
    public hmb R;
    public aq2 S;
    public t7 T;
    public c8 U;
    public int V;
    public boolean W;
    public final byte X;
    public final rx1 Y;
    public tp9 Z;
    public final boolean a;
    public byte a0;
    public final HashMap b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public Editable d;
    public FrameLayout d0;
    public boolean e;
    public af6 e0;
    public final ArrayList f;
    public wb f0;
    public View g0;
    public final HashMap h;
    public b14 h0;
    public ImageView i0;
    public wp8 j0;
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
    public zp8 w0;
    public String x;
    public aq8 x0;
    public int y;
    public final int y0;
    public final int z0;

    public bq8(int i, j17 j17Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, rx1 rx1Var, boolean z2) {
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
        this.B0 = new up8(this);
        this.N = j17Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.X = i2;
        this.Y = rx1Var;
        this.I = z;
        this.v0 = z2;
        if (j17Var == null) {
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
            this.y0 = ord.dh;
            this.z0 = ord.Qg;
            this.A0 = ord.Rg;
            return;
        }
        this.y0 = ord.b5;
        this.z0 = ord.d5;
        this.A0 = ord.C5;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.X9));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        this.c0 = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.y0;
        qsd.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.z0;
        qsd.l(aVar2, 5, i2, null);
        qsd.l(this.actionBar, 1, i2, null);
        qsd.l(this.actionBar, 3, this.A0, null);
        this.actionBar.setBackButtonImage(2131231249);
        boolean z2 = this.a;
        j17 j17Var = this.N;
        if (j17Var != null) {
            this.actionBar.setTitle(j17Var.c);
        } else if (!z2) {
            this.actionBar.setTitle(qo6.M0(2131745323, null));
        } else if (z2) {
            this.actionBar.setTitle(qo6.M0(2131745326, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 21));
        if (this.p0) {
            t7 a = this.actionBar.y().a(0, 2131231253);
            a.setSubMenuDelegate(new bl3(this, (byte) 28));
            this.U = a.e(1, 2131232223, qo6.M0(2131744901, null));
            a.e(2, 2131232280, qo6.M0(2131747361, null));
        }
        if (j17Var == null) {
            t7 a2 = this.actionBar.y().a(0, 2131232517);
            a2.N();
            a2.L = new yo0(this);
            this.T = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            qsd.X(searchField, i2, null);
            qsd.v(searchField, i2, null);
            qsd.D(searchField, ord.Ge, null);
            if (!z2) {
                this.T.setSearchFieldHint(qo6.M0(2131745323, null));
            } else if (z2) {
                this.T.setSearchFieldHint(qo6.M0(2131745326, null));
            }
        }
        wp8 wp8Var = new wp8(this, context);
        this.j0 = wp8Var;
        qsd.h(i, null, wp8Var);
        this.fragmentView = this.j0;
        oo9 oo9Var = new oo9(context, null);
        this.O = oo9Var;
        oo9Var.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(50.0f));
        this.O.setClipToPadding(false);
        this.O.setHorizontalScrollBarEnabled(false);
        this.O.setVerticalScrollBarEnabled(false);
        this.O.setItemAnimator(null);
        this.O.setLayoutAnimation(null);
        oo9 oo9Var2 = this.O;
        ?? rh5Var = new rh5(4);
        this.Q = rh5Var;
        oo9Var2.setLayoutManager(rh5Var);
        this.Q.O = new rt0(this, (byte) 13);
        this.j0.addView(this.O, tzg.e(-1, -1, 51));
        oo9 oo9Var3 = this.O;
        ma2 ma2Var = new ma2(this, context, (byte) 11);
        this.P = ma2Var;
        oo9Var3.setAdapter(ma2Var);
        qsd.H(this.O, i, null);
        this.O.setOnItemClickListener(new uo4(this, (byte) 20));
        if (this.L != 1) {
            this.O.setOnItemLongClickListener(new tp8(this, (byte) 3));
        }
        tp9 tp9Var = new tp9(new zo4(this, (byte) 27));
        this.Z = tp9Var;
        if (this.L != 1) {
            this.O.k(tp9Var);
        }
        aq2 aq2Var = new aq2(context, getResourceProvider(), (byte) 3);
        this.S = aq2Var;
        aq2Var.setAlpha(0.0f);
        this.S.setVisibility(8);
        hmb hmbVar = new hmb(context, this.S, 1, getResourceProvider());
        this.R = hmbVar;
        hmbVar.setAnimateLayoutChange(true);
        this.R.d.setTypeface(Typeface.DEFAULT);
        this.R.d.setTextSize(1, 16.0f);
        qsd.X(this.R.d, ord.s6, getResourceProvider());
        this.R.addView(this.S, 0);
        hmb hmbVar2 = this.R;
        if (j17Var != null) {
            hmbVar2.d.setText(qo6.M0(2131747749, null));
        } else {
            hmbVar2.d.setText(qo6.M0(2131747738, null));
        }
        this.R.e(false, false);
        this.j0.addView(this.R, tzg.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.O.setOnScrollListener(new bk7(this, (byte) 4));
        if (j17Var == null) {
            w0();
        }
        if (this.u0) {
            View view = new View(context);
            this.g0 = view;
            view.setBackgroundResource(2131231247);
            this.g0.setTranslationY(an.M(48.0f));
            this.j0.addView(this.g0, tzg.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            qsd.h(i, null, frameLayout);
            this.d0.setVisibility(4);
            this.d0.setTranslationY(an.M(48.0f));
            this.j0.addView(this.d0, tzg.e(-1, 48, 83));
            this.d0.setOnTouchListener(new q72((byte) 16));
            b14 b14Var = this.h0;
            if (b14Var != null) {
                b14Var.q();
            }
            this.h0 = new b14(context, this.j0, null, 1, false, null);
            this.h0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(kq7.w1(mfe.w0).J0())});
            this.h0.setHint(qo6.M0(2131754447, null));
            this.h0.v();
            o04 editText = this.h0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.d0.addView(this.h0, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.h0.setText(editable);
            }
            this.h0.getEditText().addTextChangedListener(new is6(this, (byte) 9));
            af6 af6Var = new af6((byte) 9, context, this);
            this.e0 = af6Var;
            af6Var.setFocusable(true);
            this.e0.setFocusableInTouchMode(true);
            this.e0.setVisibility(4);
            this.e0.setScaleX(0.2f);
            this.e0.setScaleY(0.2f);
            this.e0.setAlpha(0.0f);
            this.j0.addView(this.e0, tzg.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.i0 = new ImageView(context);
            this.i0.setBackgroundDrawable(ord.g0(an.M(56.0f), ord.v0(null, ord.M5, false), ord.v0(null, ord.N5, false)));
            this.i0.setImageResource(2131230880);
            this.i0.setImportantForAccessibility(2);
            qsd.s(this.i0, ord.O5, null, PorterDuff.Mode.MULTIPLY);
            this.i0.setScaleType(ImageView.ScaleType.CENTER);
            this.i0.setOutlineProvider(new sk((byte) 7));
            this.e0.addView(this.i0, tzg.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.i0.setOnClickListener(new pw6(this, (byte) 20));
            this.i0.setOnLongClickListener(new yu(this, (byte) 10));
            TextPaint textPaint = this.l0;
            textPaint.setTextSize(an.M(12.0f));
            textPaint.setTypeface(an.o());
            wb wbVar = new wb((byte) 26, context, this);
            this.f0 = wbVar;
            wbVar.setAlpha(0.0f);
            this.f0.setScaleX(0.2f);
            this.f0.setScaleY(0.2f);
            this.j0.addView(this.f0, tzg.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.X != 0) {
                this.h0.setVisibility(8);
            }
        }
        if ((j17Var != null || !z2 || z2) && this.M) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.O.setEmptyView(this.R);
        oo9 oo9Var4 = this.O;
        oo9Var4.a2 = true;
        oo9Var4.b2 = false;
        v0(0);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.j0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, this.y0));
        arrayList.add(new ssd(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, this.y0));
        arrayList.add(new ssd(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, this.z0));
        arrayList.add(new ssd(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, this.z0));
        arrayList.add(new ssd(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, this.A0));
        arrayList.add(new ssd(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, this.z0));
        t7 t7Var = this.T;
        if (t7Var != null) {
            editTextBoldCursor = t7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new ssd(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, this.z0));
        arrayList.add(new ssd(this.O, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, this.y0));
        arrayList.add(new ssd(this.O, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.R9));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (an.B(ord.v0(null, ord.U6, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    public final int j0(int i, Object obj) {
        Object obj2;
        boolean z = obj instanceof t17;
        if (z) {
            obj2 = Integer.valueOf(((t17) obj).C);
        } else if (obj instanceof x17) {
            obj2 = ((x17) obj).B;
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
                    ((t17) obj).e();
                } else if (obj instanceof x17) {
                    ((x17) obj).e();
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
        ma2 ma2Var = this.P;
        if (ma2Var != null) {
            ma2Var.f();
        }
        this.R.e(false, true);
        p0();
    }

    public final uo8 l0(int i) {
        int childCount = this.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.O.getChildAt(i2);
            if (childAt instanceof uo8) {
                uo8 uo8Var = (uo8) childAt;
                int intValue = ((Integer) uo8Var.getTag()).intValue();
                j17 j17Var = this.N;
                if (j17Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= j17Var.e.size())) {
                    if (intValue == i) {
                        return uo8Var;
                    }
                }
            }
        }
        return null;
    }

    public final void m0(TLObject tLObject, boolean z) {
        ijc ijcVar = (ijc) tLObject;
        kq7.w1(this.currentAccount).q4(ijcVar.users, false);
        kq7.w1(this.currentAccount).j4(ijcVar.chats, false);
        at7.b0(this.currentAccount).r1(ijcVar.users, ijcVar.chats, true, true);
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
        if (view instanceof rxa) {
            ((rxa) view).b(this.c.contains(Integer.valueOf(((t17) this.N.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        if (!z) {
            i = 2;
        }
        v0(i);
        this.w0.u();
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
            this.R.d.setText(qo6.M0(2131747738, null));
        } else {
            this.R.d.setText(qo6.a0("NoResultFoundFor", null, 2131747735, this.w));
        }
        w0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        b14 b14Var = this.h0;
        if (b14Var != null && b14Var.e) {
            if (z) {
                b14Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        e38.f(this.currentAccount).n(this, e38.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        b14 b14Var = this.h0;
        if (b14Var != null) {
            b14Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        oo9 oo9Var = this.O;
        if (oo9Var == null) {
            return;
        }
        if (this.h0.e) {
            this.fragmentView.setTranslationY(f);
            this.O.setTranslationY(0.0f);
            return;
        }
        oo9Var.setTranslationY(f);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ma2 ma2Var = this.P;
        if (ma2Var != null) {
            ma2Var.f();
        }
        b14 b14Var = this.h0;
        if (b14Var != null) {
            b14Var.v();
        }
        t7 t7Var = this.T;
        if (t7Var != null) {
            t7Var.G(true);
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
        t7 t7Var;
        if (z && (t7Var = this.T) != null) {
            an.J3(t7Var.getSearchField());
        }
    }

    public final void p0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(ayb.i(i, "recent"), (String) this.n.get(i));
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
        kq7 w1 = kq7.w1(this.currentAccount);
        kq7 w12 = kq7.w1(this.currentAccount);
        if (z) {
            str3 = w12.u3;
        } else {
            str3 = w12.v3;
        }
        TLObject g2 = w1.g2(str3);
        if (!(g2 instanceof TLRPC.User)) {
            if (z2 && !this.J) {
                this.J = true;
                ?? tLMethod = new TLMethod();
                kq7 w13 = kq7.w1(this.currentAccount);
                if (z) {
                    str5 = w13.u3;
                } else {
                    str5 = w13.v3;
                }
                tLMethod.username = str5;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new pb1((byte) 10, this, z));
                return;
            }
            return;
        }
        TLRPC.User user = (TLRPC.User) g2;
        ?? tLMethod2 = new TLMethod();
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        tLMethod2.query = str4;
        tLMethod2.bot = kq7.w1(this.currentAccount).u1(user);
        tLMethod2.offset = str2;
        rx1 rx1Var = this.Y;
        if (rx1Var != null) {
            long a = rx1Var.a();
            if (dm3.B(a)) {
                tLMethod2.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tLMethod2.peer = getMessagesController().n1(a);
            }
        } else {
            tLMethod2.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.H + 1;
        this.H = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new fo7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void r0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (!hashMap.isEmpty() && this.w0 != null && !this.W) {
            b14 b14Var = this.h0;
            if (b14Var != null && b14Var.a.length() > 0) {
                Object obj = hashMap.get(this.c.get(0));
                if (obj instanceof t17) {
                    ((t17) obj).a = this.h0.getText().toString();
                } else if (obj instanceof x17) {
                    ((x17) obj).I = this.h0.getText().toString();
                }
            }
            this.W = true;
            this.w0.U(i, false, z);
            if (this.X != 2) {
                zp8 zp8Var = this.w0;
                if (zp8Var == null || zp8Var.g()) {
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
                    an.x1(this.h0.getEditText());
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
                    af6 af6Var = this.e0;
                    Property property = View.SCALE_X;
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(af6Var, property, f5));
                    af6 af6Var2 = this.e0;
                    Property property2 = View.SCALE_Y;
                    if (z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(af6Var2, property2, f6));
                    af6 af6Var3 = this.e0;
                    Property property3 = View.ALPHA;
                    if (z) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(af6Var3, property3, f7));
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
                        M2 = an.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(frameLayout2, property4, M2));
                    View view = this.g0;
                    if (!z) {
                        f9 = an.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(view, property4, f9));
                    this.o0.playTogether(arrayList);
                    this.o0.setInterpolator(new DecelerateInterpolator());
                    this.o0.setDuration(180L);
                    this.o0.addListener(new pp4((byte) 20, this, z));
                    this.o0.start();
                    return true;
                }
                af6 af6Var4 = this.e0;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                af6Var4.setScaleX(f);
                af6 af6Var5 = this.e0;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                af6Var5.setScaleY(f2);
                af6 af6Var6 = this.e0;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                af6Var6.setAlpha(f3);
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
                    M = an.M(48.0f);
                }
                frameLayout3.setTranslationY(M);
                View view2 = this.g0;
                if (!z) {
                    f9 = an.M(48.0f);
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
                boolean z2 = childAt instanceof uo8;
                j17 j17Var = this.N;
                ArrayList arrayList = this.c;
                if (z2) {
                    uo8 uo8Var = (uo8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    int i2 = -1;
                    if (j17Var != null) {
                        t17 t17Var = (t17) j17Var.e.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(Integer.valueOf(t17Var.C));
                        }
                        uo8Var.setNum(i2);
                    } else {
                        x17 x17Var = (x17) this.f.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(x17Var.B);
                        }
                        uo8Var.setNum(i2);
                    }
                } else if (childAt instanceof rxa) {
                    rxa rxaVar = (rxa) childAt;
                    if (arrayList.indexOf(Integer.valueOf(((t17) j17Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    rxaVar.b(z, false);
                }
            }
        }
    }

    public final void v0(int i) {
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
            t0(false, z2);
            return;
        }
        wbVar.invalidate();
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!t0(true, z) && i != 0) {
            this.f0.setPivotX(an.M(21.0f));
            this.f0.setPivotY(an.M(12.0f));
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

    public final void w0() {
        String str;
        ma2 ma2Var = this.P;
        if (ma2Var != null) {
            ma2Var.f();
        }
        if (!this.r && (this.n.size() <= 0 || ((str = this.w) != null && !TextUtils.isEmpty(str)))) {
            this.R.e(false, true);
        } else {
            this.R.e(true, true);
        }
    }
}
