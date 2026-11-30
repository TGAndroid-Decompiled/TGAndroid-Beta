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
public final class jb8 extends e implements ap7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final hp6 K;
    public l99 L;
    public s20 M;
    public fb8 N;
    public o5b O;
    public am2 P;
    public r7 Q;
    public a8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final cv1 V;
    public ra9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public f36 b0;
    public final ArrayList c;
    public sb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public su3 e0;
    public final ArrayList f;
    public ImageView f0;
    public eb8 g0;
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
    public hb8 t0;
    public ib8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final db8 y0;

    public jb8(int i, hp6 hp6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, cv1 cv1Var, boolean z2) {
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
        this.y0 = new db8(this);
        this.K = hp6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = cv1Var;
        this.F = z;
        this.s0 = z2;
        if (hp6Var == null) {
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
            this.v0 = pqb.lh;
            this.w0 = pqb.Yg;
            this.x0 = pqb.Zg;
            return;
        }
        this.v0 = pqb.h5;
        this.w0 = pqb.j5;
        this.x0 = pqb.I5;
    }

    public final int Z(int i, Object obj) {
        Object obj2;
        boolean z = obj instanceof rp6;
        if (z) {
            obj2 = Integer.valueOf(((rp6) obj).C);
        } else if (obj instanceof vp6) {
            obj2 = ((vp6) obj).B;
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
                k0();
            }
            if (i >= 0) {
                if (z) {
                    ((rp6) obj).e();
                } else if (obj instanceof vp6) {
                    ((vp6) obj).e();
                }
                this.y0.X(i);
            }
            return indexOf;
        }
        hashMap.put(obj2, obj);
        arrayList.add(obj2);
        return -1;
    }

    public final void a0() {
        this.n.clear();
        s20 s20Var = this.M;
        if (s20Var != null) {
            s20Var.f();
        }
        this.O.e(false, true);
        f0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.da));
    }

    public final ba8 b0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof ba8) {
                ba8 ba8Var = (ba8) childAt;
                int intValue = ((Integer) ba8Var.getTag()).intValue();
                hp6 hp6Var = this.K;
                if (hp6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= hp6Var.e.size())) {
                    if (intValue == i) {
                        return ba8Var;
                    }
                }
            }
        }
        return null;
    }

    public final void c0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        ce7.s1(this.currentAccount).j4(tL_contacts_resolvedPeer.users, false);
        ce7.s1(this.currentAccount).c4(tL_contacts_resolvedPeer.chats, false);
        rg7.a0(this.currentAccount).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        g0(str, "", z, false);
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        this.Z = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.v0;
        nrb.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        nrb.l(aVar2, 5, i2, null);
        nrb.l(this.actionBar, 1, i2, null);
        nrb.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(2131231246);
        boolean z2 = this.a;
        hp6 hp6Var = this.K;
        if (hp6Var != null) {
            this.actionBar.setTitle(hp6Var.c);
        } else if (!z2) {
            this.actionBar.setTitle(sc6.M0(2131745481, null));
        } else if (z2) {
            this.actionBar.setTitle(sc6.M0(2131745484, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 21));
        if (this.m0) {
            r7 a = this.actionBar.u().a(0, 2131231250);
            a.setSubMenuDelegate(new hk4(this, (byte) 25));
            this.R = a.e(1, 2131232216, sc6.M0(2131745065, null));
            a.e(2, 2131232273, sc6.M0(2131747515, null));
        }
        if (hp6Var == null) {
            r7 a2 = this.actionBar.u().a(0, 2131232505);
            a2.N();
            a2.I = new cm0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            nrb.X(searchField, i2, null);
            nrb.v(searchField, i2, null);
            nrb.D(searchField, pqb.Me, null);
            if (!z2) {
                this.Q.setSearchFieldHint(sc6.M0(2131745481, null));
            } else if (z2) {
                this.Q.setSearchFieldHint(sc6.M0(2131745484, null));
            }
        }
        eb8 eb8Var = new eb8(this, context);
        this.g0 = eb8Var;
        nrb.h(i, null, eb8Var);
        this.fragmentView = this.g0;
        l99 l99Var = new l99(context, null);
        this.L = l99Var;
        l99Var.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        l99 l99Var2 = this.L;
        ?? r65Var = new r65(4);
        this.N = r65Var;
        l99Var2.setLayoutManager(r65Var);
        this.N.O = new cr1(this, (byte) 12);
        this.g0.addView(this.L, que.e(-1, -1, 51));
        l99 l99Var3 = this.L;
        s20 s20Var = new s20(this, context, (byte) 12);
        this.M = s20Var;
        l99Var3.setAdapter(s20Var);
        nrb.H(this.L, i, null);
        this.L.setOnItemClickListener(new wh4(this, (byte) 18));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new bb8(this, (byte) 3));
        }
        ra9 ra9Var = new ra9(new ui4(this, (byte) 22));
        this.W = ra9Var;
        if (this.I != 1) {
            this.L.F.add(ra9Var);
        }
        am2 am2Var = new am2(context, getResourceProvider(), (byte) 3);
        this.P = am2Var;
        am2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        o5b o5bVar = new o5b(context, this.P, 1, getResourceProvider());
        this.O = o5bVar;
        o5bVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        nrb.X(this.O.d, pqb.y6, getResourceProvider());
        this.O.addView(this.P, 0);
        o5b o5bVar2 = this.O;
        if (hp6Var != null) {
            o5bVar2.d.setText(sc6.M0(2131747903, null));
        } else {
            o5bVar2.d.setText(sc6.M0(2131747892, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, que.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new cb8(this, (byte) 0));
        if (hp6Var == null) {
            m0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(2131231244);
            this.d0.setTranslationY(gl.M(48.0f));
            this.g0.addView(this.d0, que.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            nrb.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(gl.M(48.0f));
            this.g0.addView(this.a0, que.e(-1, 48, 83));
            this.a0.setOnTouchListener(new e02((byte) 20));
            su3 su3Var = this.e0;
            if (su3Var != null) {
                su3Var.o();
            }
            this.e0 = new su3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ce7.s1(pdc.t0).H0())});
            this.e0.setHint(sc6.M0(2131754447, null));
            this.e0.s();
            hu3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new si6(this, (byte) 6));
            f36 f36Var = new f36((byte) 9, context, this);
            this.b0 = f36Var;
            f36Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, que.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(pqb.h0(gl.M(56.0f), pqb.w0(null, pqb.S5, false), pqb.w0(null, pqb.T5, false)));
            this.f0.setImageResource(2131230879);
            this.f0.setImportantForAccessibility(2);
            nrb.s(this.f0, pqb.U5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new xi((byte) 9));
            this.b0.addView(this.f0, que.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new ls7(this, (byte) 13));
            this.f0.setOnLongClickListener(new ys(this, (byte) 9));
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(gl.M(12.0f));
            textPaint.setTypeface(gl.o());
            sb sbVar = new sb((byte) 26, context, this);
            this.c0 = sbVar;
            sbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, que.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        if ((hp6Var != null || !z2 || z2) && this.J) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.L.setEmptyView(this.O);
        l99 l99Var4 = this.L;
        l99Var4.X1 = true;
        l99Var4.Y1 = false;
        l0(0);
        return this.fragmentView;
    }

    public final void d0(View view, Object obj) {
        boolean z;
        int i = 1;
        if (Z(-1, obj) == -1) {
            z = true;
        } else {
            z = false;
        }
        if (view instanceof mha) {
            ((mha) view).b(this.c.contains(Integer.valueOf(((rp6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        if (!z) {
            i = 2;
        }
        l0(i);
        this.t0.h();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.s) {
            removeSelfFromStack(true);
        }
    }

    public final void e0(EditTextBoldCursor editTextBoldCursor) {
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
        g0(obj, "", z, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.O.d.setText(sc6.M0(2131747892, null));
        } else {
            this.O.d.setText(sc6.a0("NoResultFoundFor", null, 2131747889, this.w));
        }
        m0();
    }

    public final void f0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(ck9.k(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    public final void g0(String str, String str2, boolean z, boolean z2) {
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
        ce7 s1 = ce7.s1(this.currentAccount);
        ce7 s12 = ce7.s1(this.currentAccount);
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
                ce7 s13 = ce7.s1(this.currentAccount);
                if (z) {
                    str5 = s13.p3;
                } else {
                    str5 = s13.q3;
                }
                tL_contacts_resolveUsername.username = str5;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new s81((byte) 10, this, z));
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
        tL_messages_getInlineBotResults.bot = ce7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        cv1 cv1Var = this.V;
        if (cv1Var != null) {
            long a = cv1Var.a();
            if (fg3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new yb7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, this.v0));
        arrayList.add(new prb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, this.v0));
        arrayList.add(new prb(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, this.w0));
        arrayList.add(new prb(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, this.w0));
        arrayList.add(new prb(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, this.x0));
        arrayList.add(new prb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, this.w0));
        r7 r7Var = this.Q;
        if (r7Var != null) {
            editTextBoldCursor = r7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new prb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, this.w0));
        arrayList.add(new prb(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, this.v0));
        arrayList.add(new prb(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.X9));
        return arrayList;
    }

    public final void h0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (!hashMap.isEmpty() && this.t0 != null && !this.T) {
            su3 su3Var = this.e0;
            if (su3Var != null && su3Var.a.length() > 0) {
                Object obj = hashMap.get(this.c.get(0));
                if (obj instanceof rp6) {
                    ((rp6) obj).a = this.e0.getText().toString();
                } else if (obj instanceof vp6) {
                    ((vp6) obj).I = this.e0.getText().toString();
                }
            }
            this.T = true;
            this.t0.C(i, false, z);
            if (this.U != 2) {
                hb8 hb8Var = this.t0;
                if (hb8Var == null || hb8Var.f()) {
                    finishFragment();
                }
            }
        }
    }

    public final void i0(int i, boolean z) {
        this.I = i;
        this.J = z;
        if (i > 0 && this.a) {
            this.I = 1;
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gl.B(pqb.w0(null, pqb.a7, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    public final boolean j0(boolean z, boolean z2) {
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
                    gl.u1(this.e0.getEditText());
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
                    f36 f36Var = this.b0;
                    Property property = View.SCALE_X;
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(f36Var, property, f5));
                    f36 f36Var2 = this.b0;
                    Property property2 = View.SCALE_Y;
                    if (z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(f36Var2, property2, f6));
                    f36 f36Var3 = this.b0;
                    Property property3 = View.ALPHA;
                    if (z) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(f36Var3, property3, f7));
                    sb sbVar = this.c0;
                    if (z) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(sbVar, property, f8));
                    sb sbVar2 = this.c0;
                    if (z) {
                        f10 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(sbVar2, property2, f10));
                    sb sbVar3 = this.c0;
                    if (!z) {
                        f11 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(sbVar3, property3, f11));
                    FrameLayout frameLayout2 = this.a0;
                    Property property4 = View.TRANSLATION_Y;
                    if (z) {
                        M2 = 0.0f;
                    } else {
                        M2 = gl.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(frameLayout2, property4, M2));
                    View view = this.d0;
                    if (!z) {
                        f9 = gl.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(view, property4, f9));
                    this.l0.playTogether(arrayList);
                    this.l0.setInterpolator(new DecelerateInterpolator());
                    this.l0.setDuration(180L);
                    this.l0.addListener(new dg4((byte) 21, this, z));
                    this.l0.start();
                    return true;
                }
                f36 f36Var4 = this.b0;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                f36Var4.setScaleX(f);
                f36 f36Var5 = this.b0;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                f36Var5.setScaleY(f2);
                f36 f36Var6 = this.b0;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                f36Var6.setAlpha(f3);
                sb sbVar4 = this.c0;
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.2f;
                }
                sbVar4.setScaleX(f4);
                sb sbVar5 = this.c0;
                if (z) {
                    f10 = 1.0f;
                }
                sbVar5.setScaleY(f10);
                sb sbVar6 = this.c0;
                if (!z) {
                    f11 = 0.0f;
                }
                sbVar6.setAlpha(f11);
                FrameLayout frameLayout3 = this.a0;
                if (z) {
                    M = 0.0f;
                } else {
                    M = gl.M(48.0f);
                }
                frameLayout3.setTranslationY(M);
                View view2 = this.d0;
                if (!z) {
                    f9 = gl.M(48.0f);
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

    public final void k0() {
        boolean z;
        if (this.e) {
            int childCount = this.L.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.L.getChildAt(i);
                boolean z2 = childAt instanceof ba8;
                hp6 hp6Var = this.K;
                ArrayList arrayList = this.c;
                if (z2) {
                    ba8 ba8Var = (ba8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    int i2 = -1;
                    if (hp6Var != null) {
                        rp6 rp6Var = (rp6) hp6Var.e.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(Integer.valueOf(rp6Var.C));
                        }
                        ba8Var.setNum(i2);
                    } else {
                        vp6 vp6Var = (vp6) this.f.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(vp6Var.B);
                        }
                        ba8Var.setNum(i2);
                    }
                } else if (childAt instanceof mha) {
                    mha mhaVar = (mha) childAt;
                    if (arrayList.indexOf(Integer.valueOf(((rp6) hp6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mhaVar.b(z, false);
                }
            }
        }
    }

    public final void l0(int i) {
        boolean z;
        float f;
        int size = this.b.size();
        sb sbVar = this.c0;
        boolean z2 = true;
        if (size == 0) {
            sbVar.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            if (i == 0) {
                z2 = false;
            }
            j0(false, z2);
            return;
        }
        sbVar.invalidate();
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!j0(true, z) && i != 0) {
            this.c0.setPivotX(gl.M(21.0f));
            this.c0.setPivotY(gl.M(12.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            sb sbVar2 = this.c0;
            Property property = View.SCALE_X;
            float f2 = 0.9f;
            if (i == 1) {
                f = 1.1f;
            } else {
                f = 0.9f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(sbVar2, property, f, 1.0f);
            sb sbVar3 = this.c0;
            Property property2 = View.SCALE_Y;
            if (i == 1) {
                f2 = 1.1f;
            }
            animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(sbVar3, property2, f2, 1.0f));
            animatorSet.setInterpolator(new OvershootInterpolator());
            animatorSet.setDuration(180L);
            animatorSet.start();
            return;
        }
        this.c0.setPivotX(0.0f);
        this.c0.setPivotY(0.0f);
    }

    public final void m0() {
        String str;
        s20 s20Var = this.M;
        if (s20Var != null) {
            s20Var.f();
        }
        if (!this.r && (this.n.size() <= 0 || ((str = this.w) != null && !TextUtils.isEmpty(str)))) {
            this.O.e(false, true);
        } else {
            this.O.e(true, true);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        su3 su3Var = this.e0;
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
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ep7.f(this.currentAccount).n(this, ep7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        su3 su3Var = this.e0;
        if (su3Var != null) {
            su3Var.o();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        l99 l99Var = this.L;
        if (l99Var == null) {
            return;
        }
        if (this.e0.e) {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
            return;
        }
        l99Var.setTranslationY(f);
    }

    @Override
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.M;
        if (s20Var != null) {
            s20Var.f();
        }
        su3 su3Var = this.e0;
        if (su3Var != null) {
            su3Var.s();
        }
        r7 r7Var = this.Q;
        if (r7Var != null) {
            r7Var.G(true);
            if (!TextUtils.isEmpty(this.q0)) {
                this.Q.P(this.q0, false);
                this.q0 = null;
                e0(this.Q.getSearchField());
            }
            getParentActivity().getWindow().setSoftInputMode(32);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        r7 r7Var;
        if (z && (r7Var = this.Q) != null) {
            gl.F3(r7Var.getSearchField());
        }
    }
}
