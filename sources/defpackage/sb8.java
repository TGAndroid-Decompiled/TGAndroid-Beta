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
public final class sb8 extends e implements kp7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final bq6 K;
    public u99 L;
    public s30 M;
    public ob8 N;
    public v5b O;
    public ym2 P;
    public r7 Q;
    public a8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final zv1 V;
    public bb9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public a46 b0;
    public final ArrayList c;
    public tb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public qv3 e0;
    public final ArrayList f;
    public ImageView f0;
    public nb8 g0;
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
    public qb8 t0;
    public rb8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final mb8 y0;

    public sb8(int i, bq6 bq6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, zv1 zv1Var, boolean z2) {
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
        this.y0 = new mb8(this);
        this.K = bq6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = zv1Var;
        this.F = z;
        this.s0 = z2;
        if (bq6Var == null) {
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
            this.v0 = brb.lh;
            this.w0 = brb.Yg;
            this.x0 = brb.Zg;
            return;
        }
        this.v0 = brb.h5;
        this.w0 = brb.j5;
        this.x0 = brb.I5;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.da));
    }

    public final int b0(int i, Object obj) {
        Object obj2;
        boolean z = obj instanceof lq6;
        if (z) {
            obj2 = Integer.valueOf(((lq6) obj).C);
        } else if (obj instanceof pq6) {
            obj2 = ((pq6) obj).B;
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
                    ((lq6) obj).e();
                } else if (obj instanceof pq6) {
                    ((pq6) obj).e();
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
        s30 s30Var = this.M;
        if (s30Var != null) {
            s30Var.f();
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
        asb.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        asb.l(aVar2, 5, i2, null);
        asb.l(this.actionBar, 1, i2, null);
        asb.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(2131231244);
        boolean z2 = this.a;
        bq6 bq6Var = this.K;
        if (bq6Var != null) {
            this.actionBar.setTitle(bq6Var.c);
        } else if (!z2) {
            this.actionBar.setTitle(nd6.M0(2131745457, null));
        } else if (z2) {
            this.actionBar.setTitle(nd6.M0(2131745460, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 21));
        if (this.m0) {
            r7 a = this.actionBar.u().a(0, 2131231248);
            a.setSubMenuDelegate(new dj4(this, (byte) 25));
            this.R = a.e(1, 2131232214, nd6.M0(2131745041, null));
            a.e(2, 2131232271, nd6.M0(2131747491, null));
        }
        if (bq6Var == null) {
            r7 a2 = this.actionBar.u().a(0, 2131232503);
            a2.N();
            a2.I = new cn0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            asb.X(searchField, i2, null);
            asb.v(searchField, i2, null);
            asb.D(searchField, brb.Me, null);
            if (!z2) {
                this.Q.setSearchFieldHint(nd6.M0(2131745457, null));
            } else if (z2) {
                this.Q.setSearchFieldHint(nd6.M0(2131745460, null));
            }
        }
        nb8 nb8Var = new nb8(this, context);
        this.g0 = nb8Var;
        asb.h(i, null, nb8Var);
        this.fragmentView = this.g0;
        u99 u99Var = new u99(context, null);
        this.L = u99Var;
        u99Var.setPadding(hm.L(2.0f), hm.L(2.0f), hm.L(2.0f), hm.L(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        u99 u99Var2 = this.L;
        ?? m75Var = new m75(4);
        this.N = m75Var;
        u99Var2.setLayoutManager(m75Var);
        this.N.O = new as1(this, (byte) 12);
        this.g0.addView(this.L, dve.e(-1, -1, 51));
        u99 u99Var3 = this.L;
        s30 s30Var = new s30(this, context, (byte) 12);
        this.M = s30Var;
        u99Var3.setAdapter(s30Var);
        asb.H(this.L, i, null);
        this.L.setOnItemClickListener(new mh4(this, (byte) 19));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new lb8(this, (byte) 3));
        }
        bb9 bb9Var = new bb9(new tk3(this, (byte) 28));
        this.W = bb9Var;
        if (this.I != 1) {
            this.L.F.add(bb9Var);
        }
        ym2 ym2Var = new ym2(context, getResourceProvider(), (byte) 3);
        this.P = ym2Var;
        ym2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        v5b v5bVar = new v5b(context, this.P, 1, getResourceProvider());
        this.O = v5bVar;
        v5bVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        asb.X(this.O.d, brb.y6, getResourceProvider());
        this.O.addView(this.P, 0);
        v5b v5bVar2 = this.O;
        if (bq6Var != null) {
            v5bVar2.d.setText(nd6.M0(2131747879, null));
        } else {
            v5bVar2.d.setText(nd6.M0(2131747868, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, dve.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new ur7(this, (byte) 1));
        if (bq6Var == null) {
            o0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(2131231242);
            this.d0.setTranslationY(hm.L(48.0f));
            this.g0.addView(this.d0, dve.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            asb.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(hm.L(48.0f));
            this.g0.addView(this.a0, dve.e(-1, 48, 83));
            this.a0.setOnTouchListener(new a12((byte) 20));
            qv3 qv3Var = this.e0;
            if (qv3Var != null) {
                qv3Var.o();
            }
            this.e0 = new qv3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ye7.t1(aec.t0).I0())});
            this.e0.setHint(nd6.M0(2131754447, null));
            this.e0.s();
            gv3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new ti6(this, (byte) 7));
            a46 a46Var = new a46((byte) 9, context, this);
            this.b0 = a46Var;
            a46Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, dve.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(brb.h0(hm.L(56.0f), brb.w0(null, brb.S5, false), brb.w0(null, brb.T5, false)));
            this.f0.setImageResource(2131230877);
            this.f0.setImportantForAccessibility(2);
            asb.s(this.f0, brb.U5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new yj((byte) 9));
            this.b0.addView(this.f0, dve.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new b97(this, (byte) 15));
            this.f0.setOnLongClickListener(new zt(this, (byte) 9));
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(hm.L(12.0f));
            textPaint.setTypeface(hm.o());
            tb tbVar = new tb((byte) 25, context, this);
            this.c0 = tbVar;
            tbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, dve.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        if ((bq6Var != null || !z2 || z2) && this.J) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.L.setEmptyView(this.O);
        u99 u99Var4 = this.L;
        u99Var4.X1 = true;
        u99Var4.Y1 = false;
        n0(0);
        return this.fragmentView;
    }

    public final ma8 d0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof ma8) {
                ma8 ma8Var = (ma8) childAt;
                int intValue = ((Integer) ma8Var.getTag()).intValue();
                bq6 bq6Var = this.K;
                if (bq6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= bq6Var.e.size())) {
                    if (intValue == i) {
                        return ma8Var;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.s) {
            removeSelfFromStack(true);
        }
    }

    public final void e0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        ye7.t1(this.currentAccount).k4(tL_contacts_resolvedPeer.users, false);
        ye7.t1(this.currentAccount).d4(tL_contacts_resolvedPeer.chats, false);
        nh7.a0(this.currentAccount).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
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
        if (view instanceof tha) {
            ((tha) view).b(this.c.contains(Integer.valueOf(((lq6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        if (!z) {
            i = 2;
        }
        n0(i);
        this.t0.k();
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
            this.O.d.setText(nd6.M0(2131747868, null));
        } else {
            this.O.d.setText(nd6.a0("NoResultFoundFor", null, 2131747865, this.w));
        }
        o0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, this.v0));
        arrayList.add(new csb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, this.v0));
        arrayList.add(new csb(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, this.w0));
        arrayList.add(new csb(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, this.w0));
        arrayList.add(new csb(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, this.x0));
        arrayList.add(new csb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, this.w0));
        r7 r7Var = this.Q;
        if (r7Var != null) {
            editTextBoldCursor = r7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new csb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, this.w0));
        arrayList.add(new csb(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, this.v0));
        arrayList.add(new csb(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.X9));
        return arrayList;
    }

    public final void h0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(mk9.k(i, "recent"), (String) this.n.get(i));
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
        ye7 t1 = ye7.t1(this.currentAccount);
        ye7 t12 = ye7.t1(this.currentAccount);
        if (z) {
            str3 = t12.p3;
        } else {
            str3 = t12.q3;
        }
        TLObject d2 = t1.d2(str3);
        if (!(d2 instanceof TLRPC.User)) {
            if (z2 && !this.G) {
                this.G = true;
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                ye7 t13 = ye7.t1(this.currentAccount);
                if (z) {
                    str5 = t13.p3;
                } else {
                    str5 = t13.q3;
                }
                tL_contacts_resolveUsername.username = str5;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new t91((byte) 10, this, z));
                return;
            }
            return;
        }
        TLRPC.User user = (TLRPC.User) d2;
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        tL_messages_getInlineBotResults.query = str4;
        tL_messages_getInlineBotResults.bot = ye7.t1(this.currentAccount).r1(user);
        tL_messages_getInlineBotResults.offset = str2;
        zv1 zv1Var = this.V;
        if (zv1Var != null) {
            long a = zv1Var.a();
            if (fh3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().k1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new uc7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hm.B(brb.w0(null, brb.a7, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    public final void j0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (!hashMap.isEmpty() && this.t0 != null && !this.T) {
            qv3 qv3Var = this.e0;
            if (qv3Var != null && qv3Var.a.length() > 0) {
                Object obj = hashMap.get(this.c.get(0));
                if (obj instanceof lq6) {
                    ((lq6) obj).a = this.e0.getText().toString();
                } else if (obj instanceof pq6) {
                    ((pq6) obj).I = this.e0.getText().toString();
                }
            }
            this.T = true;
            this.t0.s(i, false, z);
            if (this.U != 2) {
                qb8 qb8Var = this.t0;
                if (qb8Var == null || qb8Var.f()) {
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
        float L;
        float f5;
        float f6;
        float f7;
        float f8;
        float L2;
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
                    hm.t1(this.e0.getEditText());
                }
                this.e0.k(true);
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
                    a46 a46Var = this.b0;
                    Property property = View.SCALE_X;
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(a46Var, property, f5));
                    a46 a46Var2 = this.b0;
                    Property property2 = View.SCALE_Y;
                    if (z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(a46Var2, property2, f6));
                    a46 a46Var3 = this.b0;
                    Property property3 = View.ALPHA;
                    if (z) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(a46Var3, property3, f7));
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
                        L2 = 0.0f;
                    } else {
                        L2 = hm.L(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(frameLayout2, property4, L2));
                    View view = this.d0;
                    if (!z) {
                        f9 = hm.L(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(view, property4, f9));
                    this.l0.playTogether(arrayList);
                    this.l0.setInterpolator(new DecelerateInterpolator());
                    this.l0.setDuration(180L);
                    this.l0.addListener(new kg4((byte) 21, this, z));
                    this.l0.start();
                    return true;
                }
                a46 a46Var4 = this.b0;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                a46Var4.setScaleX(f);
                a46 a46Var5 = this.b0;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                a46Var5.setScaleY(f2);
                a46 a46Var6 = this.b0;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                a46Var6.setAlpha(f3);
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
                    L = 0.0f;
                } else {
                    L = hm.L(48.0f);
                }
                frameLayout3.setTranslationY(L);
                View view2 = this.d0;
                if (!z) {
                    f9 = hm.L(48.0f);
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
                boolean z2 = childAt instanceof ma8;
                bq6 bq6Var = this.K;
                ArrayList arrayList = this.c;
                if (z2) {
                    ma8 ma8Var = (ma8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    int i2 = -1;
                    if (bq6Var != null) {
                        lq6 lq6Var = (lq6) bq6Var.e.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(Integer.valueOf(lq6Var.C));
                        }
                        ma8Var.setNum(i2);
                    } else {
                        pq6 pq6Var = (pq6) this.f.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(pq6Var.B);
                        }
                        ma8Var.setNum(i2);
                    }
                } else if (childAt instanceof tha) {
                    tha thaVar = (tha) childAt;
                    if (arrayList.indexOf(Integer.valueOf(((lq6) bq6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    thaVar.b(z, false);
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
            this.c0.setPivotX(hm.L(21.0f));
            this.c0.setPivotY(hm.L(12.0f));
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
        s30 s30Var = this.M;
        if (s30Var != null) {
            s30Var.f();
        }
        if (!this.r && (this.n.size() <= 0 || ((str = this.w) != null && !TextUtils.isEmpty(str)))) {
            this.O.e(false, true);
        } else {
            this.O.e(true, true);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        qv3 qv3Var = this.e0;
        if (qv3Var != null && qv3Var.e) {
            if (z) {
                qv3Var.k(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        op7.f(this.currentAccount).n(this, op7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        qv3 qv3Var = this.e0;
        if (qv3Var != null) {
            qv3Var.o();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        u99 u99Var = this.L;
        if (u99Var == null) {
            return;
        }
        if (this.e0.e) {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
            return;
        }
        u99Var.setTranslationY(f);
    }

    @Override
    public final void onResume() {
        super.onResume();
        s30 s30Var = this.M;
        if (s30Var != null) {
            s30Var.f();
        }
        qv3 qv3Var = this.e0;
        if (qv3Var != null) {
            qv3Var.s();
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
            hm.E3(r7Var.getSearchField());
        }
    }
}
