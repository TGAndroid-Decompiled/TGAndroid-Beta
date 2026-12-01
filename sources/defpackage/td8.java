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
public final class td8 extends e implements jr7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final ir6 K;
    public tb9 L;
    public c30 M;
    public pd8 N;
    public z7b O;
    public um2 P;
    public r7 Q;
    public a8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final ov1 V;
    public cd9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public g56 b0;
    public final ArrayList c;
    public sb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public uv3 e0;
    public final ArrayList f;
    public ImageView f0;
    public od8 g0;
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
    public rd8 t0;
    public sd8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final nd8 y0;

    public td8(int i, ir6 ir6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, ov1 ov1Var, boolean z2) {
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
        this.y0 = new nd8(this);
        this.K = ir6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = ov1Var;
        this.F = z;
        this.s0 = z2;
        if (ir6Var == null) {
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
            this.v0 = ctb.lh;
            this.w0 = ctb.Yg;
            this.x0 = ctb.Zg;
            return;
        }
        this.v0 = ctb.h5;
        this.w0 = ctb.j5;
        this.x0 = ctb.I5;
    }

    public final int a0(int i, Object obj) {
        Object obj2;
        boolean z = obj instanceof sr6;
        if (z) {
            obj2 = Integer.valueOf(((sr6) obj).C);
        } else if (obj instanceof wr6) {
            obj2 = ((wr6) obj).B;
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
                l0();
            }
            if (i >= 0) {
                if (z) {
                    ((sr6) obj).e();
                } else if (obj instanceof wr6) {
                    ((wr6) obj).e();
                }
                this.y0.X(i);
            }
            return indexOf;
        }
        hashMap.put(obj2, obj);
        arrayList.add(obj2);
        return -1;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.da));
    }

    public final void b0() {
        this.n.clear();
        c30 c30Var = this.M;
        if (c30Var != null) {
            c30Var.f();
        }
        this.O.e(false, true);
        g0();
    }

    public final mc8 c0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof mc8) {
                mc8 mc8Var = (mc8) childAt;
                int intValue = ((Integer) mc8Var.getTag()).intValue();
                ir6 ir6Var = this.K;
                if (ir6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= ir6Var.e.size())) {
                    if (intValue == i) {
                        return mc8Var;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        this.Z = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.v0;
        aub.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        aub.l(aVar2, 5, i2, null);
        aub.l(this.actionBar, 1, i2, null);
        aub.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(2131231246);
        boolean z2 = this.a;
        ir6 ir6Var = this.K;
        if (ir6Var != null) {
            this.actionBar.setTitle(ir6Var.c);
        } else if (!z2) {
            this.actionBar.setTitle(ve6.M0(2131745481, null));
        } else if (z2) {
            this.actionBar.setTitle(ve6.M0(2131745484, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 20));
        if (this.m0) {
            r7 a = this.actionBar.x().a(0, 2131231250);
            a.setSubMenuDelegate(new uh4(this, (byte) 27));
            this.R = a.e(1, 2131232216, ve6.M0(2131745065, null));
            a.e(2, 2131232273, ve6.M0(2131747515, null));
        }
        if (ir6Var == null) {
            r7 a2 = this.actionBar.x().a(0, 2131232505);
            a2.N();
            a2.I = new nm0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            aub.X(searchField, i2, null);
            aub.v(searchField, i2, null);
            aub.D(searchField, ctb.Me, null);
            if (!z2) {
                this.Q.setSearchFieldHint(ve6.M0(2131745481, null));
            } else if (z2) {
                this.Q.setSearchFieldHint(ve6.M0(2131745484, null));
            }
        }
        od8 od8Var = new od8(this, context);
        this.g0 = od8Var;
        aub.h(i, null, od8Var);
        this.fragmentView = this.g0;
        tb9 tb9Var = new tb9(context, null);
        this.L = tb9Var;
        tb9Var.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        tb9 tb9Var2 = this.L;
        ?? s85Var = new s85(4);
        this.N = s85Var;
        tb9Var2.setLayoutManager(s85Var);
        this.N.O = new nr1(this, (byte) 12);
        this.g0.addView(this.L, uxe.e(-1, -1, 51));
        tb9 tb9Var3 = this.L;
        c30 c30Var = new c30(this, context, (byte) 12);
        this.M = c30Var;
        tb9Var3.setAdapter(c30Var);
        aub.H(this.L, i, null);
        this.L.setOnItemClickListener(new bj4(this, (byte) 18));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new md8(this, (byte) 3));
        }
        cd9 cd9Var = new cd9(new mi4(this, (byte) 24));
        this.W = cd9Var;
        if (this.I != 1) {
            this.L.F.add(cd9Var);
        }
        um2 um2Var = new um2(context, getResourceProvider(), (byte) 3);
        this.P = um2Var;
        um2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        z7b z7bVar = new z7b(context, this.P, 1, getResourceProvider());
        this.O = z7bVar;
        z7bVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        aub.X(this.O.d, ctb.y6, getResourceProvider());
        this.O.addView(this.P, 0);
        z7b z7bVar2 = this.O;
        if (ir6Var != null) {
            z7bVar2.d.setText(ve6.M0(2131747903, null));
        } else {
            z7bVar2.d.setText(ve6.M0(2131747892, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, uxe.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new vt7(this, (byte) 1));
        if (ir6Var == null) {
            n0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(2131231244);
            this.d0.setTranslationY(gl.M(48.0f));
            this.g0.addView(this.d0, uxe.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            aub.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(gl.M(48.0f));
            this.g0.addView(this.a0, uxe.e(-1, 48, 83));
            this.a0.setOnTouchListener(new q02((byte) 20));
            uv3 uv3Var = this.e0;
            if (uv3Var != null) {
                uv3Var.q();
            }
            this.e0 = new uv3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(fg7.s1(bgc.t0).H0())});
            this.e0.setHint(ve6.M0(2131754447, null));
            this.e0.v();
            gv3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new vk6(this, (byte) 6));
            g56 g56Var = new g56((byte) 9, context, this);
            this.b0 = g56Var;
            g56Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, uxe.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(ctb.h0(gl.M(56.0f), ctb.w0(null, ctb.S5, false), ctb.w0(null, ctb.T5, false)));
            this.f0.setImageResource(2131230879);
            this.f0.setImportantForAccessibility(2);
            aub.s(this.f0, ctb.U5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new xi((byte) 9));
            this.b0.addView(this.f0, uxe.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new xu7(this, (byte) 13));
            this.f0.setOnLongClickListener(new xs(this, (byte) 9));
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(gl.M(12.0f));
            textPaint.setTypeface(gl.o());
            sb sbVar = new sb((byte) 26, context, this);
            this.c0 = sbVar;
            sbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, uxe.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        if ((ir6Var != null || !z2 || z2) && this.J) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.L.setEmptyView(this.O);
        tb9 tb9Var4 = this.L;
        tb9Var4.X1 = true;
        tb9Var4.Y1 = false;
        m0(0);
        return this.fragmentView;
    }

    public final void d0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        fg7.s1(this.currentAccount).j4(tL_contacts_resolvedPeer.users, false);
        fg7.s1(this.currentAccount).c4(tL_contacts_resolvedPeer.chats, false);
        vi7.a0(this.currentAccount).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        h0(str, "", z, false);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.s) {
            removeSelfFromStack(true);
        }
    }

    public final void e0(View view, Object obj) {
        boolean z;
        int i = 1;
        if (a0(-1, obj) == -1) {
            z = true;
        } else {
            z = false;
        }
        if (view instanceof xja) {
            ((xja) view).b(this.c.contains(Integer.valueOf(((sr6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        if (!z) {
            i = 2;
        }
        m0(i);
        this.t0.b();
    }

    public final void f0(EditTextBoldCursor editTextBoldCursor) {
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
        h0(obj, "", z, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.O.d.setText(ve6.M0(2131747892, null));
        } else {
            this.O.d.setText(ve6.a0("NoResultFoundFor", null, 2131747889, this.w));
        }
        n0();
    }

    public final void g0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(mm9.j(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, this.v0));
        arrayList.add(new cub(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, this.v0));
        arrayList.add(new cub(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, this.w0));
        arrayList.add(new cub(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, this.w0));
        arrayList.add(new cub(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, this.x0));
        arrayList.add(new cub(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, this.w0));
        r7 r7Var = this.Q;
        if (r7Var != null) {
            editTextBoldCursor = r7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new cub(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, this.w0));
        arrayList.add(new cub(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, this.v0));
        arrayList.add(new cub(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.X9));
        return arrayList;
    }

    public final void h0(String str, String str2, boolean z, boolean z2) {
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
        fg7 s1 = fg7.s1(this.currentAccount);
        fg7 s12 = fg7.s1(this.currentAccount);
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
                fg7 s13 = fg7.s1(this.currentAccount);
                if (z) {
                    str5 = s13.p3;
                } else {
                    str5 = s13.q3;
                }
                tL_contacts_resolveUsername.username = str5;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new e91((byte) 10, this, z));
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
        tL_messages_getInlineBotResults.bot = fg7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        ov1 ov1Var = this.V;
        if (ov1Var != null) {
            long a = ov1Var.a();
            if (bh3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new be7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void i0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (!hashMap.isEmpty() && this.t0 != null && !this.T) {
            uv3 uv3Var = this.e0;
            if (uv3Var != null && uv3Var.a.length() > 0) {
                Object obj = hashMap.get(this.c.get(0));
                if (obj instanceof sr6) {
                    ((sr6) obj).a = this.e0.getText().toString();
                } else if (obj instanceof wr6) {
                    ((wr6) obj).I = this.e0.getText().toString();
                }
            }
            this.T = true;
            this.t0.s(i, false, z);
            if (this.U != 2) {
                rd8 rd8Var = this.t0;
                if (rd8Var == null || rd8Var.d()) {
                    finishFragment();
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gl.B(ctb.w0(null, ctb.a7, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    public final void j0(int i, boolean z) {
        this.I = i;
        this.J = z;
        if (i > 0 && this.a) {
            this.I = 1;
        }
    }

    public final boolean k0(boolean z, boolean z2) {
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
                    g56 g56Var = this.b0;
                    Property property = View.SCALE_X;
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(g56Var, property, f5));
                    g56 g56Var2 = this.b0;
                    Property property2 = View.SCALE_Y;
                    if (z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(g56Var2, property2, f6));
                    g56 g56Var3 = this.b0;
                    Property property3 = View.ALPHA;
                    if (z) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(g56Var3, property3, f7));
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
                    this.l0.addListener(new fh4((byte) 21, this, z));
                    this.l0.start();
                    return true;
                }
                g56 g56Var4 = this.b0;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                g56Var4.setScaleX(f);
                g56 g56Var5 = this.b0;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                g56Var5.setScaleY(f2);
                g56 g56Var6 = this.b0;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                g56Var6.setAlpha(f3);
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

    public final void l0() {
        boolean z;
        if (this.e) {
            int childCount = this.L.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.L.getChildAt(i);
                boolean z2 = childAt instanceof mc8;
                ir6 ir6Var = this.K;
                ArrayList arrayList = this.c;
                if (z2) {
                    mc8 mc8Var = (mc8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    int i2 = -1;
                    if (ir6Var != null) {
                        sr6 sr6Var = (sr6) ir6Var.e.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(Integer.valueOf(sr6Var.C));
                        }
                        mc8Var.setNum(i2);
                    } else {
                        wr6 wr6Var = (wr6) this.f.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(wr6Var.B);
                        }
                        mc8Var.setNum(i2);
                    }
                } else if (childAt instanceof xja) {
                    xja xjaVar = (xja) childAt;
                    if (arrayList.indexOf(Integer.valueOf(((sr6) ir6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xjaVar.b(z, false);
                }
            }
        }
    }

    public final void m0(int i) {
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
            k0(false, z2);
            return;
        }
        sbVar.invalidate();
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!k0(true, z) && i != 0) {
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

    public final void n0() {
        String str;
        c30 c30Var = this.M;
        if (c30Var != null) {
            c30Var.f();
        }
        if (!this.r && (this.n.size() <= 0 || ((str = this.w) != null && !TextUtils.isEmpty(str)))) {
            this.O.e(false, true);
        } else {
            this.O.e(true, true);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        uv3 uv3Var = this.e0;
        if (uv3Var != null && uv3Var.e) {
            if (z) {
                uv3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        nr7.f(this.currentAccount).n(this, nr7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        uv3 uv3Var = this.e0;
        if (uv3Var != null) {
            uv3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        tb9 tb9Var = this.L;
        if (tb9Var == null) {
            return;
        }
        if (this.e0.e) {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
            return;
        }
        tb9Var.setTranslationY(f);
    }

    @Override
    public final void onResume() {
        super.onResume();
        c30 c30Var = this.M;
        if (c30Var != null) {
            c30Var.f();
        }
        uv3 uv3Var = this.e0;
        if (uv3Var != null) {
            uv3Var.v();
        }
        r7 r7Var = this.Q;
        if (r7Var != null) {
            r7Var.G(true);
            if (!TextUtils.isEmpty(this.q0)) {
                this.Q.P(this.q0, false);
                this.q0 = null;
                f0(this.Q.getSearchField());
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
