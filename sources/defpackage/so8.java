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
public final class so8 extends e implements r18 {
    public final int A0;
    public final mo8 B0;
    public int H;
    public final boolean I;
    public boolean J;
    public String K;
    public int L;
    public boolean M;
    public final f07 N;
    public bn9 O;
    public w92 P;
    public oo8 Q;
    public rkb R;
    public gp2 S;
    public t7 T;
    public c8 U;
    public int V;
    public boolean W;
    public final byte X;
    public final zw1 Y;
    public go9 Z;
    public final boolean a;
    public byte a0;
    public final HashMap b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public Editable d;
    public FrameLayout d0;
    public boolean e;
    public la6 e0;
    public final ArrayList f;
    public wb f0;
    public View g0;
    public final HashMap h;
    public yz3 h0;
    public ImageView i0;
    public no8 j0;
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
    public qo8 w0;
    public String x;
    public ro8 x0;
    public int y;
    public final int y0;
    public final int z0;

    public so8(int i, f07 f07Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, zw1 zw1Var, boolean z2) {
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
        this.B0 = new mo8(this);
        this.N = f07Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.X = i2;
        this.Y = zw1Var;
        this.I = z;
        this.v0 = z2;
        if (f07Var == null) {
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
            this.y0 = j6c.dh;
            this.z0 = j6c.Qg;
            this.A0 = j6c.Rg;
            return;
        }
        this.y0 = j6c.b5;
        this.z0 = j6c.d5;
        this.A0 = j6c.C5;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.X9));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        this.c0 = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.y0;
        m7c.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.z0;
        m7c.l(aVar2, 5, i2, null);
        m7c.l(this.actionBar, 1, i2, null);
        m7c.l(this.actionBar, 3, this.A0, null);
        this.actionBar.setBackButtonImage(2131231248);
        boolean z2 = this.a;
        f07 f07Var = this.N;
        if (f07Var != null) {
            this.actionBar.setTitle(f07Var.c);
        } else if (!z2) {
            this.actionBar.setTitle(on6.M0(2131745365, null));
        } else if (z2) {
            this.actionBar.setTitle(on6.M0(2131745368, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 21));
        if (this.p0) {
            t7 a = this.actionBar.w().a(0, 2131231252);
            a.setSubMenuDelegate(new kf8(this, (byte) 2));
            this.U = a.e(1, 2131232222, on6.M0(2131744943, null));
            a.e(2, 2131232279, on6.M0(2131747402, null));
        }
        if (f07Var == null) {
            t7 a2 = this.actionBar.w().a(0, 2131232516);
            a2.N();
            a2.L = new co0(this);
            this.T = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            m7c.X(searchField, i2, null);
            m7c.v(searchField, i2, null);
            m7c.D(searchField, j6c.Ge, null);
            if (!z2) {
                this.T.setSearchFieldHint(on6.M0(2131745365, null));
            } else if (z2) {
                this.T.setSearchFieldHint(on6.M0(2131745368, null));
            }
        }
        no8 no8Var = new no8(this, context);
        this.j0 = no8Var;
        m7c.h(i, null, no8Var);
        this.fragmentView = this.j0;
        bn9 bn9Var = new bn9(context, null);
        this.O = bn9Var;
        bn9Var.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(50.0f));
        this.O.setClipToPadding(false);
        this.O.setHorizontalScrollBarEnabled(false);
        this.O.setVerticalScrollBarEnabled(false);
        this.O.setItemAnimator(null);
        this.O.setLayoutAnimation(null);
        bn9 bn9Var2 = this.O;
        ?? tg5Var = new tg5(4);
        this.Q = tg5Var;
        bn9Var2.setLayoutManager(tg5Var);
        this.Q.O = new ws0(this, (byte) 13);
        this.j0.addView(this.O, zdf.e(-1, -1, 51));
        bn9 bn9Var3 = this.O;
        w92 w92Var = new w92(this, context, (byte) 11);
        this.P = w92Var;
        bn9Var3.setAdapter(w92Var);
        m7c.H(this.O, i, null);
        this.O.setOnItemClickListener(new qo4(this, (byte) 19));
        if (this.L != 1) {
            this.O.setOnItemLongClickListener(new lo8(this, (byte) 3));
        }
        go9 go9Var = new go9(new br4(this, (byte) 26));
        this.Z = go9Var;
        if (this.L != 1) {
            this.O.k(go9Var);
        }
        gp2 gp2Var = new gp2(context, getResourceProvider(), (byte) 3);
        this.S = gp2Var;
        gp2Var.setAlpha(0.0f);
        this.S.setVisibility(8);
        rkb rkbVar = new rkb(context, this.S, 1, getResourceProvider());
        this.R = rkbVar;
        rkbVar.setAnimateLayoutChange(true);
        this.R.d.setTypeface(Typeface.DEFAULT);
        this.R.d.setTextSize(1, 16.0f);
        m7c.X(this.R.d, j6c.s6, getResourceProvider());
        this.R.addView(this.S, 0);
        rkb rkbVar2 = this.R;
        if (f07Var != null) {
            rkbVar2.d.setText(on6.M0(2131747790, null));
        } else {
            rkbVar2.d.setText(on6.M0(2131747779, null));
        }
        this.R.e(false, false);
        this.j0.addView(this.R, zdf.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.O.setOnScrollListener(new xu7(this, (byte) 3));
        if (f07Var == null) {
            v0();
        }
        if (this.u0) {
            View view = new View(context);
            this.g0 = view;
            view.setBackgroundResource(2131231246);
            this.g0.setTranslationY(cm.M(48.0f));
            this.j0.addView(this.g0, zdf.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            m7c.h(i, null, frameLayout);
            this.d0.setVisibility(4);
            this.d0.setTranslationY(cm.M(48.0f));
            this.j0.addView(this.d0, zdf.e(-1, 48, 83));
            this.d0.setOnTouchListener(new a72((byte) 16));
            yz3 yz3Var = this.h0;
            if (yz3Var != null) {
                yz3Var.q();
            }
            this.h0 = new yz3(context, this.j0, null, 1, false, null);
            this.h0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ep7.s1(ztc.w0).H0())});
            this.h0.setHint(on6.M0(2131754447, null));
            this.h0.v();
            lz3 editText = this.h0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.d0.addView(this.h0, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.h0.setText(editable);
            }
            this.h0.getEditText().addTextChangedListener(new xr6(this, (byte) 8));
            la6 la6Var = new la6((byte) 10, context, this);
            this.e0 = la6Var;
            la6Var.setFocusable(true);
            this.e0.setFocusableInTouchMode(true);
            this.e0.setVisibility(4);
            this.e0.setScaleX(0.2f);
            this.e0.setScaleY(0.2f);
            this.e0.setAlpha(0.0f);
            this.j0.addView(this.e0, zdf.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.i0 = new ImageView(context);
            this.i0.setBackgroundDrawable(j6c.f0(cm.M(56.0f), j6c.v0(null, j6c.M5, false), j6c.v0(null, j6c.N5, false)));
            this.i0.setImageResource(2131230879);
            this.i0.setImportantForAccessibility(2);
            m7c.s(this.i0, j6c.O5, null, PorterDuff.Mode.MULTIPLY);
            this.i0.setScaleType(ImageView.ScaleType.CENTER);
            this.i0.setOutlineProvider(new tj((byte) 7));
            this.e0.addView(this.i0, zdf.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.i0.setOnClickListener(new k67(this, (byte) 18));
            this.i0.setOnLongClickListener(new au(this, (byte) 10));
            TextPaint textPaint = this.l0;
            textPaint.setTextSize(cm.M(12.0f));
            textPaint.setTypeface(cm.o());
            wb wbVar = new wb((byte) 26, context, this);
            this.f0 = wbVar;
            wbVar.setAlpha(0.0f);
            this.f0.setScaleX(0.2f);
            this.f0.setScaleY(0.2f);
            this.j0.addView(this.f0, zdf.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.X != 0) {
                this.h0.setVisibility(8);
            }
        }
        if ((f07Var != null || !z2 || z2) && this.M) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.O.setEmptyView(this.R);
        bn9 bn9Var4 = this.O;
        bn9Var4.a2 = true;
        bn9Var4.b2 = false;
        u0(0);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.j0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.y0));
        arrayList.add(new o7c(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.y0));
        arrayList.add(new o7c(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.z0));
        arrayList.add(new o7c(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.z0));
        arrayList.add(new o7c(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.A0));
        arrayList.add(new o7c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.z0));
        t7 t7Var = this.T;
        if (t7Var != null) {
            editTextBoldCursor = t7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new o7c(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.z0));
        arrayList.add(new o7c(this.O, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.y0));
        arrayList.add(new o7c(this.O, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.R9));
        return arrayList;
    }

    public final int i0(int i, Object obj) {
        Object obj2;
        boolean z = obj instanceof p07;
        if (z) {
            obj2 = Integer.valueOf(((p07) obj).C);
        } else if (obj instanceof t07) {
            obj2 = ((t07) obj).B;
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
                    ((p07) obj).e();
                } else if (obj instanceof t07) {
                    ((t07) obj).e();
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
        if (cm.B(j6c.v0(null, j6c.U6, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    public final void j0() {
        this.n.clear();
        w92 w92Var = this.P;
        if (w92Var != null) {
            w92Var.f();
        }
        this.R.e(false, true);
        o0();
    }

    public final mn8 k0(int i) {
        int childCount = this.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.O.getChildAt(i2);
            if (childAt instanceof mn8) {
                mn8 mn8Var = (mn8) childAt;
                int intValue = ((Integer) mn8Var.getTag()).intValue();
                f07 f07Var = this.N;
                if (f07Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= f07Var.e.size())) {
                    if (intValue == i) {
                        return mn8Var;
                    }
                }
            }
        }
        return null;
    }

    public final void l0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        ep7.s1(this.currentAccount).k4(tL_contacts_resolvedPeer.users, false);
        ep7.s1(this.currentAccount).d4(tL_contacts_resolvedPeer.chats, false);
        sr7.a0(this.currentAccount).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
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
        if (view instanceof jwa) {
            ((jwa) view).b(this.c.contains(Integer.valueOf(((p07) this.N.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        if (!z) {
            i = 2;
        }
        u0(i);
        this.w0.q();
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
            this.R.d.setText(on6.M0(2131747779, null));
        } else {
            this.R.d.setText(on6.a0("NoResultFoundFor", null, 2131747776, this.w));
        }
        v0();
    }

    public final void o0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(le9.l(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        yz3 yz3Var = this.h0;
        if (yz3Var != null && yz3Var.e) {
            if (z) {
                yz3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        v18.f(this.currentAccount).n(this, v18.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        yz3 yz3Var = this.h0;
        if (yz3Var != null) {
            yz3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        bn9 bn9Var = this.O;
        if (bn9Var == null) {
            return;
        }
        if (this.h0.e) {
            this.fragmentView.setTranslationY(f);
            this.O.setTranslationY(0.0f);
            return;
        }
        bn9Var.setTranslationY(f);
    }

    @Override
    public final void onResume() {
        super.onResume();
        w92 w92Var = this.P;
        if (w92Var != null) {
            w92Var.f();
        }
        yz3 yz3Var = this.h0;
        if (yz3Var != null) {
            yz3Var.v();
        }
        t7 t7Var = this.T;
        if (t7Var != null) {
            t7Var.G(true);
            if (!TextUtils.isEmpty(this.t0)) {
                this.T.P(this.t0, false);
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
            cm.H3(t7Var.getSearchField());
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
        ep7 s1 = ep7.s1(this.currentAccount);
        ep7 s12 = ep7.s1(this.currentAccount);
        if (z) {
            str3 = s12.u3;
        } else {
            str3 = s12.v3;
        }
        TLObject c2 = s1.c2(str3);
        if (!(c2 instanceof TLRPC.User)) {
            if (z2 && !this.J) {
                this.J = true;
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                ep7 s13 = ep7.s1(this.currentAccount);
                if (z) {
                    str5 = s13.u3;
                } else {
                    str5 = s13.v3;
                }
                tL_contacts_resolveUsername.username = str5;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new wa1((byte) 10, this, z));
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
        tL_messages_getInlineBotResults.bot = ep7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        zw1 zw1Var = this.Y;
        if (zw1Var != null) {
            long a = zw1Var.a();
            if (gl3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.H + 1;
        this.H = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new sm7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void q0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (!hashMap.isEmpty() && this.w0 != null && !this.W) {
            yz3 yz3Var = this.h0;
            if (yz3Var != null && yz3Var.a.length() > 0) {
                Object obj = hashMap.get(this.c.get(0));
                if (obj instanceof p07) {
                    ((p07) obj).a = this.h0.getText().toString();
                } else if (obj instanceof t07) {
                    ((t07) obj).I = this.h0.getText().toString();
                }
            }
            this.W = true;
            this.w0.N(i, false, z);
            if (this.X != 2) {
                qo8 qo8Var = this.w0;
                if (qo8Var == null || qo8Var.f()) {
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
                    cm.w1(this.h0.getEditText());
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
                    la6 la6Var = this.e0;
                    Property property = View.SCALE_X;
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(la6Var, property, f5));
                    la6 la6Var2 = this.e0;
                    Property property2 = View.SCALE_Y;
                    if (z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(la6Var2, property2, f6));
                    la6 la6Var3 = this.e0;
                    Property property3 = View.ALPHA;
                    if (z) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(la6Var3, property3, f7));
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
                        M2 = cm.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(frameLayout2, property4, M2));
                    View view = this.g0;
                    if (!z) {
                        f9 = cm.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(view, property4, f9));
                    this.o0.playTogether(arrayList);
                    this.o0.setInterpolator(new DecelerateInterpolator());
                    this.o0.setDuration(180L);
                    this.o0.addListener(new ro4((byte) 20, this, z));
                    this.o0.start();
                    return true;
                }
                la6 la6Var4 = this.e0;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                la6Var4.setScaleX(f);
                la6 la6Var5 = this.e0;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                la6Var5.setScaleY(f2);
                la6 la6Var6 = this.e0;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                la6Var6.setAlpha(f3);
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
                    M = cm.M(48.0f);
                }
                frameLayout3.setTranslationY(M);
                View view2 = this.g0;
                if (!z) {
                    f9 = cm.M(48.0f);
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
                boolean z2 = childAt instanceof mn8;
                f07 f07Var = this.N;
                ArrayList arrayList = this.c;
                if (z2) {
                    mn8 mn8Var = (mn8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    int i2 = -1;
                    if (f07Var != null) {
                        p07 p07Var = (p07) f07Var.e.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(Integer.valueOf(p07Var.C));
                        }
                        mn8Var.setNum(i2);
                    } else {
                        t07 t07Var = (t07) this.f.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(t07Var.B);
                        }
                        mn8Var.setNum(i2);
                    }
                } else if (childAt instanceof jwa) {
                    jwa jwaVar = (jwa) childAt;
                    if (arrayList.indexOf(Integer.valueOf(((p07) f07Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jwaVar.b(z, false);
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
            this.f0.setPivotX(cm.M(21.0f));
            this.f0.setPivotY(cm.M(12.0f));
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
        w92 w92Var = this.P;
        if (w92Var != null) {
            w92Var.f();
        }
        if (!this.r && (this.n.size() <= 0 || ((str = this.w) != null && !TextUtils.isEmpty(str)))) {
            this.R.e(false, true);
        } else {
            this.R.e(true, true);
        }
    }
}
