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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class eh8 extends e implements zu7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final xt6 K;
    public hf9 L;
    public a40 M;
    public ah8 N;
    public kbb O;
    public rn2 P;
    public t7 Q;
    public c8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final kw1 V;
    public mg9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public i46 b0;
    public final ArrayList c;
    public wb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public xw3 e0;
    public final ArrayList f;
    public ImageView f0;
    public zg8 g0;
    public final HashMap h;
    public byte h0;
    public final TextPaint i0;
    public final RectF j0;
    public final Paint k0;
    public AnimatorSet l0;
    public boolean m0;
    public final ArrayList n;
    public o8 n0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout o0;
    public c8[] p0;
    public String q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public final boolean s0;
    public ch8 t0;
    public dh8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final yg8 y0;

    public eh8(int i, xt6 xt6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, kw1 kw1Var, boolean z2) {
        super(null);
        this.f = new ArrayList();
        this.h = new HashMap();
        this.n = new ArrayList();
        this.s = true;
        this.J = true;
        this.S = 100;
        this.h0 = (byte) 3;
        this.i0 = new TextPaint(1);
        this.j0 = new RectF();
        this.k0 = new Paint(1);
        this.r0 = true;
        this.y0 = new yg8(this);
        this.K = xt6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = kw1Var;
        this.F = z;
        this.s0 = z2;
        if (xt6Var == null) {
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
            this.v0 = nwb.jh;
            this.w0 = nwb.Wg;
            this.x0 = nwb.Xg;
            return;
        }
        this.v0 = nwb.h5;
        this.w0 = nwb.j5;
        this.x0 = nwb.I5;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.da));
    }

    public final int b0(int i, Object obj) {
        Object obj2;
        boolean z = obj instanceof hu6;
        if (z) {
            obj2 = Integer.valueOf(((hu6) obj).C);
        } else if (obj instanceof lu6) {
            obj2 = ((lu6) obj).B;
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
                m0();
            }
            if (i >= 0) {
                if (z) {
                    ((hu6) obj).e();
                } else if (obj instanceof lu6) {
                    ((lu6) obj).e();
                }
                this.y0.X(i);
            }
            return indexOf;
        }
        hashMap.put(obj2, obj);
        arrayList.add(obj2);
        return -1;
    }

    public final void c0() {
        this.n.clear();
        a40 a40Var = this.M;
        if (a40Var != null) {
            a40Var.f();
        }
        this.O.e(false, true);
        h0();
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        this.Z = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.v0;
        lxb.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        lxb.l(aVar2, 5, i2, null);
        lxb.l(this.actionBar, 1, i2, null);
        lxb.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(2131231246);
        boolean z2 = this.a;
        xt6 xt6Var = this.K;
        if (xt6Var != null) {
            this.actionBar.setTitle(xt6Var.c);
        } else if (!z2) {
            this.actionBar.setTitle(kh6.M0(2131745425, null));
        } else if (z2) {
            this.actionBar.setTitle(kh6.M0(2131745428, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 20));
        if (this.m0) {
            t7 a = this.actionBar.x().a(0, 2131231250);
            a.setSubMenuDelegate(new so4(this, (byte) 24));
            this.R = a.e(1, 2131232218, kh6.M0(2131745009, null));
            a.e(2, 2131232275, kh6.M0(2131747462, null));
        }
        if (xt6Var == null) {
            t7 a2 = this.actionBar.x().a(0, 2131232512);
            a2.N();
            a2.I = new kn0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            lxb.X(searchField, i2, null);
            lxb.v(searchField, i2, null);
            lxb.D(searchField, nwb.Me, null);
            if (!z2) {
                this.Q.setSearchFieldHint(kh6.M0(2131745425, null));
            } else if (z2) {
                this.Q.setSearchFieldHint(kh6.M0(2131745428, null));
            }
        }
        zg8 zg8Var = new zg8(this, context);
        this.g0 = zg8Var;
        lxb.h(i, null, zg8Var);
        this.fragmentView = this.g0;
        hf9 hf9Var = new hf9(context, null);
        this.L = hf9Var;
        hf9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        hf9 hf9Var2 = this.L;
        ?? gb5Var = new gb5(4);
        this.N = gb5Var;
        hf9Var2.setLayoutManager(gb5Var);
        this.N.O = new ls1(this, (byte) 12);
        this.g0.addView(this.L, k1f.e(-1, -1, 51));
        hf9 hf9Var3 = this.L;
        a40 a40Var = new a40(this, context, (byte) 12);
        this.M = a40Var;
        hf9Var3.setAdapter(a40Var);
        lxb.H(this.L, i, null);
        this.L.setOnItemClickListener(new lk4(this, (byte) 19));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new xg8(this, (byte) 3));
        }
        mg9 mg9Var = new mg9(new cv4(this));
        this.W = mg9Var;
        if (this.I != 1) {
            this.L.F.add(mg9Var);
        }
        rn2 rn2Var = new rn2(context, getResourceProvider(), (byte) 3);
        this.P = rn2Var;
        rn2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        kbb kbbVar = new kbb(context, this.P, 1, getResourceProvider());
        this.O = kbbVar;
        kbbVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        lxb.X(this.O.d, nwb.y6, getResourceProvider());
        this.O.addView(this.P, 0);
        kbb kbbVar2 = this.O;
        if (xt6Var != null) {
            kbbVar2.d.setText(kh6.M0(2131747850, null));
        } else {
            kbbVar2.d.setText(kh6.M0(2131747839, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, k1f.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new no7(this, (byte) 3));
        if (xt6Var == null) {
            o0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(2131231244);
            this.d0.setTranslationY(bm.M(48.0f));
            this.g0.addView(this.d0, k1f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            lxb.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(bm.M(48.0f));
            this.g0.addView(this.a0, k1f.e(-1, 48, 83));
            this.a0.setOnTouchListener(new m12((byte) 20));
            xw3 xw3Var = this.e0;
            if (xw3Var != null) {
                xw3Var.q();
            }
            this.e0 = new xw3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(xi7.s1(njc.t0).H0())});
            this.e0.setHint(kh6.M0(2131754447, null));
            this.e0.v();
            jw3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new sl6(this, (byte) 8));
            i46 i46Var = new i46((byte) 10, context, this);
            this.b0 = i46Var;
            i46Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, k1f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(nwb.h0(bm.M(56.0f), nwb.x0(null, nwb.S5, false), nwb.x0(null, nwb.T5, false)));
            this.f0.setImageResource(2131230879);
            this.f0.setImportantForAccessibility(2);
            lxb.s(this.f0, nwb.U5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new sj((byte) 9));
            this.b0.addView(this.f0, k1f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new sc7(this, (byte) 16));
            this.f0.setOnLongClickListener(new xt(this, (byte) 9));
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(bm.M(12.0f));
            textPaint.setTypeface(bm.o());
            wb wbVar = new wb((byte) 26, context, this);
            this.c0 = wbVar;
            wbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, k1f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        if ((xt6Var != null || !z2 || z2) && this.J) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.L.setEmptyView(this.O);
        hf9 hf9Var4 = this.L;
        hf9Var4.X1 = true;
        hf9Var4.Y1 = false;
        n0(0);
        return this.fragmentView;
    }

    public final xf8 d0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof xf8) {
                xf8 xf8Var = (xf8) childAt;
                int intValue = ((Integer) xf8Var.getTag()).intValue();
                xt6 xt6Var = this.K;
                if (xt6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= xt6Var.e.size())) {
                    if (intValue == i) {
                        return xf8Var;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.s) {
            removeSelfFromStack(true);
        }
    }

    public final void e0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        xi7.s1(this.currentAccount).k4(tL_contacts_resolvedPeer.users, false);
        xi7.s1(this.currentAccount).d4(tL_contacts_resolvedPeer.chats, false);
        ml7.a0(this.currentAccount).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        i0(str, "", z, false);
    }

    public final void f0(View view, Object obj) {
        boolean z;
        int i = 1;
        if (b0(-1, obj) == -1) {
            z = true;
        } else {
            z = false;
        }
        if (view instanceof dna) {
            ((dna) view).b(this.c.contains(Integer.valueOf(((hu6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        if (!z) {
            i = 2;
        }
        n0(i);
        this.t0.g();
    }

    public final void g0(EditTextBoldCursor editTextBoldCursor) {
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
        i0(obj, "", z, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.O.d.setText(kh6.M0(2131747839, null));
        } else {
            this.O.d.setText(kh6.a0("NoResultFoundFor", null, 2131747836, this.w));
        }
        o0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, this.v0));
        arrayList.add(new nxb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, this.v0));
        arrayList.add(new nxb(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, this.w0));
        arrayList.add(new nxb(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, this.w0));
        arrayList.add(new nxb(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, this.x0));
        arrayList.add(new nxb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, this.w0));
        t7 t7Var = this.Q;
        if (t7Var != null) {
            editTextBoldCursor = t7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new nxb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, this.w0));
        arrayList.add(new nxb(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, this.v0));
        arrayList.add(new nxb(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.X9));
        return arrayList;
    }

    public final void h0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(op9.k(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    public final void i0(String str, String str2, boolean z, boolean z2) {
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
        this.H = str;
        this.r = true;
        xi7 s1 = xi7.s1(this.currentAccount);
        xi7 s12 = xi7.s1(this.currentAccount);
        if (z) {
            str3 = s12.r3;
        } else {
            str3 = s12.s3;
        }
        TLObject c2 = s1.c2(str3);
        if (!(c2 instanceof TLRPC.User)) {
            if (z2 && !this.G) {
                this.G = true;
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                xi7 s13 = xi7.s1(this.currentAccount);
                if (z) {
                    str5 = s13.r3;
                } else {
                    str5 = s13.s3;
                }
                tL_contacts_resolveUsername.username = str5;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new ca1((byte) 10, this, z));
                return;
            }
            return;
        }
        TLRPC.User user = (TLRPC.User) c2;
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        tL_messages_getInlineBotResults.query = str4;
        tL_messages_getInlineBotResults.bot = xi7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        kw1 kw1Var = this.V;
        if (kw1Var != null) {
            long a = kw1Var.a();
            if (gi3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new og7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    @Override
    public final boolean isLightStatusBar() {
        if (bm.B(nwb.x0(null, nwb.a7, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    public final void j0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (!hashMap.isEmpty() && this.t0 != null && !this.T) {
            xw3 xw3Var = this.e0;
            if (xw3Var != null && xw3Var.a.length() > 0) {
                Object obj = hashMap.get(this.c.get(0));
                if (obj instanceof hu6) {
                    ((hu6) obj).a = this.e0.getText().toString();
                } else if (obj instanceof lu6) {
                    ((lu6) obj).I = this.e0.getText().toString();
                }
            }
            this.T = true;
            this.t0.z(i, false, z);
            if (this.U != 2) {
                ch8 ch8Var = this.t0;
                if (ch8Var == null || ch8Var.e()) {
                    finishFragment();
                }
            }
        }
    }

    public final void k0(int i, boolean z) {
        this.I = i;
        this.J = z;
        if (i > 0 && this.a) {
            this.I = 1;
        }
    }

    public final boolean l0(boolean z, boolean z2) {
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
        if (this.e0 != null) {
            if (this.a0.getTag() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z != z3) {
                AnimatorSet animatorSet = this.l0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                FrameLayout frameLayout = this.a0;
                if (z) {
                    num = 1;
                } else {
                    num = null;
                }
                frameLayout.setTag(num);
                if (this.e0.getEditText().isFocused()) {
                    bm.w1(this.e0.getEditText());
                }
                this.e0.m(true);
                if (z) {
                    this.a0.setVisibility(0);
                    this.b0.setVisibility(0);
                }
                float f9 = 0.0f;
                float f10 = 0.2f;
                float f11 = 1.0f;
                if (z2) {
                    this.l0 = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    i46 i46Var = this.b0;
                    Property property = View.SCALE_X;
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(i46Var, property, f5));
                    i46 i46Var2 = this.b0;
                    Property property2 = View.SCALE_Y;
                    if (z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(i46Var2, property2, f6));
                    i46 i46Var3 = this.b0;
                    Property property3 = View.ALPHA;
                    if (z) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(i46Var3, property3, f7));
                    wb wbVar = this.c0;
                    if (z) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(wbVar, property, f8));
                    wb wbVar2 = this.c0;
                    if (z) {
                        f10 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(wbVar2, property2, f10));
                    wb wbVar3 = this.c0;
                    if (!z) {
                        f11 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(wbVar3, property3, f11));
                    FrameLayout frameLayout2 = this.a0;
                    Property property4 = View.TRANSLATION_Y;
                    if (z) {
                        M2 = 0.0f;
                    } else {
                        M2 = bm.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(frameLayout2, property4, M2));
                    View view = this.d0;
                    if (!z) {
                        f9 = bm.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(view, property4, f9));
                    this.l0.playTogether(arrayList);
                    this.l0.setInterpolator(new DecelerateInterpolator());
                    this.l0.setDuration(180L);
                    this.l0.addListener(new si4((byte) 21, this, z));
                    this.l0.start();
                    return true;
                }
                i46 i46Var4 = this.b0;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                i46Var4.setScaleX(f);
                i46 i46Var5 = this.b0;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                i46Var5.setScaleY(f2);
                i46 i46Var6 = this.b0;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                i46Var6.setAlpha(f3);
                wb wbVar4 = this.c0;
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.2f;
                }
                wbVar4.setScaleX(f4);
                wb wbVar5 = this.c0;
                if (z) {
                    f10 = 1.0f;
                }
                wbVar5.setScaleY(f10);
                wb wbVar6 = this.c0;
                if (!z) {
                    f11 = 0.0f;
                }
                wbVar6.setAlpha(f11);
                FrameLayout frameLayout3 = this.a0;
                if (z) {
                    M = 0.0f;
                } else {
                    M = bm.M(48.0f);
                }
                frameLayout3.setTranslationY(M);
                View view2 = this.d0;
                if (!z) {
                    f9 = bm.M(48.0f);
                }
                view2.setTranslationY(f9);
                if (!z) {
                    this.a0.setVisibility(4);
                    this.b0.setVisibility(4);
                }
                return true;
            }
        }
        return false;
    }

    public final void m0() {
        boolean z;
        if (this.e) {
            int childCount = this.L.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.L.getChildAt(i);
                boolean z2 = childAt instanceof xf8;
                xt6 xt6Var = this.K;
                ArrayList arrayList = this.c;
                if (z2) {
                    xf8 xf8Var = (xf8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    int i2 = -1;
                    if (xt6Var != null) {
                        hu6 hu6Var = (hu6) xt6Var.e.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(Integer.valueOf(hu6Var.C));
                        }
                        xf8Var.setNum(i2);
                    } else {
                        lu6 lu6Var = (lu6) this.f.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(lu6Var.B);
                        }
                        xf8Var.setNum(i2);
                    }
                } else if (childAt instanceof dna) {
                    dna dnaVar = (dna) childAt;
                    if (arrayList.indexOf(Integer.valueOf(((hu6) xt6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dnaVar.b(z, false);
                }
            }
        }
    }

    public final void n0(int i) {
        boolean z;
        float f;
        int size = this.b.size();
        wb wbVar = this.c0;
        boolean z2 = true;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            if (i == 0) {
                z2 = false;
            }
            l0(false, z2);
            return;
        }
        wbVar.invalidate();
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!l0(true, z) && i != 0) {
            this.c0.setPivotX(bm.M(21.0f));
            this.c0.setPivotY(bm.M(12.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            wb wbVar2 = this.c0;
            Property property = View.SCALE_X;
            float f2 = 0.9f;
            if (i == 1) {
                f = 1.1f;
            } else {
                f = 0.9f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wbVar2, property, f, 1.0f);
            wb wbVar3 = this.c0;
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
        this.c0.setPivotX(0.0f);
        this.c0.setPivotY(0.0f);
    }

    public final void o0() {
        String str;
        a40 a40Var = this.M;
        if (a40Var != null) {
            a40Var.f();
        }
        if (!this.r && (this.n.size() <= 0 || ((str = this.w) != null && !TextUtils.isEmpty(str)))) {
            this.O.e(false, true);
        } else {
            this.O.e(true, true);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        xw3 xw3Var = this.e0;
        if (xw3Var != null && xw3Var.e) {
            if (z) {
                xw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        dv7.f(this.currentAccount).n(this, dv7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        xw3 xw3Var = this.e0;
        if (xw3Var != null) {
            xw3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        hf9 hf9Var = this.L;
        if (hf9Var == null) {
            return;
        }
        if (this.e0.e) {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
            return;
        }
        hf9Var.setTranslationY(f);
    }

    @Override
    public final void onResume() {
        super.onResume();
        a40 a40Var = this.M;
        if (a40Var != null) {
            a40Var.f();
        }
        xw3 xw3Var = this.e0;
        if (xw3Var != null) {
            xw3Var.v();
        }
        t7 t7Var = this.Q;
        if (t7Var != null) {
            t7Var.G(true);
            if (!TextUtils.isEmpty(this.q0)) {
                this.Q.P(this.q0, false);
                this.q0 = null;
                g0(this.Q.getSearchField());
            }
            getParentActivity().getWindow().setSoftInputMode(32);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        t7 t7Var;
        if (z && (t7Var = this.Q) != null) {
            bm.H3(t7Var.getSearchField());
        }
    }
}
