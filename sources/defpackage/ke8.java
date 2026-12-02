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
public final class ke8 extends e implements as7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final bs6 K;
    public mc9 L;
    public p30 M;
    public ge8 N;
    public t8b O;
    public in2 P;
    public r7 Q;
    public a8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final bw1 V;
    public td9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public a66 b0;
    public final ArrayList c;
    public tb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public nw3 e0;
    public final ArrayList f;
    public ImageView f0;
    public fe8 g0;
    public final HashMap h;
    public byte h0;
    public final TextPaint i0;
    public final RectF j0;
    public final Paint k0;
    public AnimatorSet l0;
    public boolean m0;
    public final ArrayList n;
    public m8 n0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout o0;
    public a8[] p0;
    public String q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public final boolean s0;
    public ie8 t0;
    public je8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final ee8 y0;

    public ke8(int i, bs6 bs6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, bw1 bw1Var, boolean z2) {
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
        this.y0 = new ee8(this);
        this.K = bs6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = bw1Var;
        this.F = z;
        this.s0 = z2;
        if (bs6Var == null) {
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
            this.v0 = xtb.lh;
            this.w0 = xtb.Yg;
            this.x0 = xtb.Zg;
            return;
        }
        this.v0 = xtb.h5;
        this.w0 = xtb.j5;
        this.x0 = xtb.I5;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.da));
    }

    public final int b0(int i, Object obj) {
        Object obj2;
        boolean z = obj instanceof ls6;
        if (z) {
            obj2 = Integer.valueOf(((ls6) obj).C);
        } else if (obj instanceof ps6) {
            obj2 = ((ps6) obj).B;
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
                    ((ls6) obj).e();
                } else if (obj instanceof ps6) {
                    ((ps6) obj).e();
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
        p30 p30Var = this.M;
        if (p30Var != null) {
            p30Var.f();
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
        vub.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        vub.l(aVar2, 5, i2, null);
        vub.l(this.actionBar, 1, i2, null);
        vub.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(2131231246);
        boolean z2 = this.a;
        bs6 bs6Var = this.K;
        if (bs6Var != null) {
            this.actionBar.setTitle(bs6Var.c);
        } else if (!z2) {
            this.actionBar.setTitle(pf6.M0(2131745476, null));
        } else if (z2) {
            this.actionBar.setTitle(pf6.M0(2131745479, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new yv5(this, (byte) 20));
        if (this.m0) {
            r7 a = this.actionBar.w().a(0, 2131231250);
            a.setSubMenuDelegate(new co4(this, (byte) 25));
            this.R = a.e(1, 2131232216, pf6.M0(2131745060, null));
            a.e(2, 2131232273, pf6.M0(2131747510, null));
        }
        if (bs6Var == null) {
            r7 a2 = this.actionBar.w().a(0, 2131232506);
            a2.N();
            a2.I = new zm0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            vub.X(searchField, i2, null);
            vub.v(searchField, i2, null);
            vub.D(searchField, xtb.Me, null);
            if (!z2) {
                this.Q.setSearchFieldHint(pf6.M0(2131745476, null));
            } else if (z2) {
                this.Q.setSearchFieldHint(pf6.M0(2131745479, null));
            }
        }
        fe8 fe8Var = new fe8(this, context);
        this.g0 = fe8Var;
        vub.h(i, null, fe8Var);
        this.fragmentView = this.g0;
        mc9 mc9Var = new mc9(context, null);
        this.L = mc9Var;
        mc9Var.setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        mc9 mc9Var2 = this.L;
        ?? m95Var = new m95(4);
        this.N = m95Var;
        mc9Var2.setLayoutManager(m95Var);
        this.N.O = new as1(this, (byte) 12);
        this.g0.addView(this.L, tye.e(-1, -1, 51));
        mc9 mc9Var3 = this.L;
        p30 p30Var = new p30(this, context, (byte) 12);
        this.M = p30Var;
        mc9Var3.setAdapter(p30Var);
        vub.H(this.L, i, null);
        this.L.setOnItemClickListener(new vj4(this, (byte) 18));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new de8(this, (byte) 3));
        }
        td9 td9Var = new td9(new gj4(this, (byte) 24));
        this.W = td9Var;
        if (this.I != 1) {
            this.L.F.add(td9Var);
        }
        in2 in2Var = new in2(context, getResourceProvider(), (byte) 3);
        this.P = in2Var;
        in2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        t8b t8bVar = new t8b(context, this.P, 1, getResourceProvider());
        this.O = t8bVar;
        t8bVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        vub.X(this.O.d, xtb.y6, getResourceProvider());
        this.O.addView(this.P, 0);
        t8b t8bVar2 = this.O;
        if (bs6Var != null) {
            t8bVar2.d.setText(pf6.M0(2131747898, null));
        } else {
            t8bVar2.d.setText(pf6.M0(2131747887, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, tye.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new mu7(this, (byte) 1));
        if (bs6Var == null) {
            o0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(2131231244);
            this.d0.setTranslationY(ol.M(48.0f));
            this.g0.addView(this.d0, tye.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            vub.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(ol.M(48.0f));
            this.g0.addView(this.a0, tye.e(-1, 48, 83));
            this.a0.setOnTouchListener(new d12((byte) 20));
            nw3 nw3Var = this.e0;
            if (nw3Var != null) {
                nw3Var.q();
            }
            this.e0 = new nw3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(zg7.s1(ygc.t0).H0())});
            this.e0.setHint(pf6.M0(2131754447, null));
            this.e0.v();
            zv3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new pl6(this, (byte) 6));
            a66 a66Var = new a66((byte) 9, context, this);
            this.b0 = a66Var;
            a66Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, tye.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(xtb.h0(ol.M(56.0f), xtb.w0(null, xtb.S5, false), xtb.w0(null, xtb.T5, false)));
            this.f0.setImageResource(2131230879);
            this.f0.setImportantForAccessibility(2);
            vub.s(this.f0, xtb.U5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new fj((byte) 9));
            this.b0.addView(this.f0, tye.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new ov7(this, (byte) 13));
            this.f0.setOnLongClickListener(new lt(this, (byte) 9));
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(ol.M(12.0f));
            textPaint.setTypeface(ol.o());
            tb tbVar = new tb((byte) 26, context, this);
            this.c0 = tbVar;
            tbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, tye.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        if ((bs6Var != null || !z2 || z2) && this.J) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.L.setEmptyView(this.O);
        mc9 mc9Var4 = this.L;
        mc9Var4.X1 = true;
        mc9Var4.Y1 = false;
        n0(0);
        return this.fragmentView;
    }

    public final dd8 d0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof dd8) {
                dd8 dd8Var = (dd8) childAt;
                int intValue = ((Integer) dd8Var.getTag()).intValue();
                bs6 bs6Var = this.K;
                if (bs6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= bs6Var.e.size())) {
                    if (intValue == i) {
                        return dd8Var;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.s) {
            removeSelfFromStack(true);
        }
    }

    public final void e0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        zg7.s1(this.currentAccount).i4(tL_contacts_resolvedPeer.users, false);
        zg7.s1(this.currentAccount).b4(tL_contacts_resolvedPeer.chats, false);
        pj7.a0(this.currentAccount).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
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
        if (view instanceof oka) {
            ((oka) view).b(this.c.contains(Integer.valueOf(((ls6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        if (!z) {
            i = 2;
        }
        n0(i);
        this.t0.b();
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
            this.O.d.setText(pf6.M0(2131747887, null));
        } else {
            this.O.d.setText(pf6.a0("NoResultFoundFor", null, 2131747884, this.w));
        }
        o0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, this.v0));
        arrayList.add(new xub(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, this.v0));
        arrayList.add(new xub(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, this.w0));
        arrayList.add(new xub(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, this.w0));
        arrayList.add(new xub(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, this.x0));
        arrayList.add(new xub(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, this.w0));
        r7 r7Var = this.Q;
        if (r7Var != null) {
            editTextBoldCursor = r7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new xub(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, this.w0));
        arrayList.add(new xub(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, this.v0));
        arrayList.add(new xub(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.X9));
        return arrayList;
    }

    public final void h0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(dn9.k(i, "recent"), (String) this.n.get(i));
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
        zg7 s1 = zg7.s1(this.currentAccount);
        zg7 s12 = zg7.s1(this.currentAccount);
        if (z) {
            str3 = s12.p3;
        } else {
            str3 = s12.q3;
        }
        TLObject c2 = s1.c2(str3);
        if (!(c2 instanceof TLRPC.User)) {
            if (z2 && !this.G) {
                this.G = true;
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                zg7 s13 = zg7.s1(this.currentAccount);
                if (z) {
                    str5 = s13.p3;
                } else {
                    str5 = s13.q3;
                }
                tL_contacts_resolveUsername.username = str5;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new q91((byte) 10, this, z));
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
        tL_messages_getInlineBotResults.bot = zg7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        bw1 bw1Var = this.V;
        if (bw1Var != null) {
            long a = bw1Var.a();
            if (uh3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new ue7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    @Override
    public final boolean isLightStatusBar() {
        if (ol.B(xtb.w0(null, xtb.a7, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    public final void j0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (!hashMap.isEmpty() && this.t0 != null && !this.T) {
            nw3 nw3Var = this.e0;
            if (nw3Var != null && nw3Var.a.length() > 0) {
                Object obj = hashMap.get(this.c.get(0));
                if (obj instanceof ls6) {
                    ((ls6) obj).a = this.e0.getText().toString();
                } else if (obj instanceof ps6) {
                    ((ps6) obj).I = this.e0.getText().toString();
                }
            }
            this.T = true;
            this.t0.s(i, false, z);
            if (this.U != 2) {
                ie8 ie8Var = this.t0;
                if (ie8Var == null || ie8Var.d()) {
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
                    ol.u1(this.e0.getEditText());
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
                    a66 a66Var = this.b0;
                    Property property = View.SCALE_X;
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(a66Var, property, f5));
                    a66 a66Var2 = this.b0;
                    Property property2 = View.SCALE_Y;
                    if (z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(a66Var2, property2, f6));
                    a66 a66Var3 = this.b0;
                    Property property3 = View.ALPHA;
                    if (z) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(a66Var3, property3, f7));
                    tb tbVar = this.c0;
                    if (z) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(tbVar, property, f8));
                    tb tbVar2 = this.c0;
                    if (z) {
                        f10 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(tbVar2, property2, f10));
                    tb tbVar3 = this.c0;
                    if (!z) {
                        f11 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(tbVar3, property3, f11));
                    FrameLayout frameLayout2 = this.a0;
                    Property property4 = View.TRANSLATION_Y;
                    if (z) {
                        M2 = 0.0f;
                    } else {
                        M2 = ol.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(frameLayout2, property4, M2));
                    View view = this.d0;
                    if (!z) {
                        f9 = ol.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(view, property4, f9));
                    this.l0.playTogether(arrayList);
                    this.l0.setInterpolator(new DecelerateInterpolator());
                    this.l0.setDuration(180L);
                    this.l0.addListener(new ai4((byte) 21, this, z));
                    this.l0.start();
                    return true;
                }
                a66 a66Var4 = this.b0;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                a66Var4.setScaleX(f);
                a66 a66Var5 = this.b0;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                a66Var5.setScaleY(f2);
                a66 a66Var6 = this.b0;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                a66Var6.setAlpha(f3);
                tb tbVar4 = this.c0;
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.2f;
                }
                tbVar4.setScaleX(f4);
                tb tbVar5 = this.c0;
                if (z) {
                    f10 = 1.0f;
                }
                tbVar5.setScaleY(f10);
                tb tbVar6 = this.c0;
                if (!z) {
                    f11 = 0.0f;
                }
                tbVar6.setAlpha(f11);
                FrameLayout frameLayout3 = this.a0;
                if (z) {
                    M = 0.0f;
                } else {
                    M = ol.M(48.0f);
                }
                frameLayout3.setTranslationY(M);
                View view2 = this.d0;
                if (!z) {
                    f9 = ol.M(48.0f);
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
                boolean z2 = childAt instanceof dd8;
                bs6 bs6Var = this.K;
                ArrayList arrayList = this.c;
                if (z2) {
                    dd8 dd8Var = (dd8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    int i2 = -1;
                    if (bs6Var != null) {
                        ls6 ls6Var = (ls6) bs6Var.e.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(Integer.valueOf(ls6Var.C));
                        }
                        dd8Var.setNum(i2);
                    } else {
                        ps6 ps6Var = (ps6) this.f.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(ps6Var.B);
                        }
                        dd8Var.setNum(i2);
                    }
                } else if (childAt instanceof oka) {
                    oka okaVar = (oka) childAt;
                    if (arrayList.indexOf(Integer.valueOf(((ls6) bs6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    okaVar.b(z, false);
                }
            }
        }
    }

    public final void n0(int i) {
        boolean z;
        float f;
        int size = this.b.size();
        tb tbVar = this.c0;
        boolean z2 = true;
        if (size == 0) {
            tbVar.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            if (i == 0) {
                z2 = false;
            }
            l0(false, z2);
            return;
        }
        tbVar.invalidate();
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!l0(true, z) && i != 0) {
            this.c0.setPivotX(ol.M(21.0f));
            this.c0.setPivotY(ol.M(12.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            tb tbVar2 = this.c0;
            Property property = View.SCALE_X;
            float f2 = 0.9f;
            if (i == 1) {
                f = 1.1f;
            } else {
                f = 0.9f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tbVar2, property, f, 1.0f);
            tb tbVar3 = this.c0;
            Property property2 = View.SCALE_Y;
            if (i == 1) {
                f2 = 1.1f;
            }
            animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(tbVar3, property2, f2, 1.0f));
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
        p30 p30Var = this.M;
        if (p30Var != null) {
            p30Var.f();
        }
        if (!this.r && (this.n.size() <= 0 || ((str = this.w) != null && !TextUtils.isEmpty(str)))) {
            this.O.e(false, true);
        } else {
            this.O.e(true, true);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        nw3 nw3Var = this.e0;
        if (nw3Var != null && nw3Var.e) {
            if (z) {
                nw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        es7.f(this.currentAccount).n(this, es7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        nw3 nw3Var = this.e0;
        if (nw3Var != null) {
            nw3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        mc9 mc9Var = this.L;
        if (mc9Var == null) {
            return;
        }
        if (this.e0.e) {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
            return;
        }
        mc9Var.setTranslationY(f);
    }

    @Override
    public final void onResume() {
        super.onResume();
        p30 p30Var = this.M;
        if (p30Var != null) {
            p30Var.f();
        }
        nw3 nw3Var = this.e0;
        if (nw3Var != null) {
            nw3Var.v();
        }
        r7 r7Var = this.Q;
        if (r7Var != null) {
            r7Var.G(true);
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
        r7 r7Var;
        if (z && (r7Var = this.Q) != null) {
            ol.F3(r7Var.getSearchField());
        }
    }
}
