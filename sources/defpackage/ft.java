package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ft extends e implements nu7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public final byte I;
    public boolean J;
    public final vn6 a;
    public et b;
    public l54 c;
    public pa6 d;
    public ye9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public tg2 w;
    public int x;
    public int y;

    public ft(int i) {
        super(null);
        this.a = new vn6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.I = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.Di));
        hashSet.add(Integer.valueOf(jwb.Hi));
        hashSet.add(Integer.valueOf(jwb.Gi));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    public final void c0() {
        long j;
        boolean z;
        if (!this.J && !this.r) {
            this.J = true;
            l54 l54Var = this.c;
            if (l54Var != null && !this.n) {
                l54Var.b();
            }
            et etVar = this.b;
            if (etVar != null) {
                etVar.f();
            }
            TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                j = 0;
            } else {
                j = ((TLRPC.StickerSetCovered) j10.g(1, arrayList)).set.id;
            }
            tL_messages_getArchivedStickers.offset_id = j;
            tL_messages_getArchivedStickers.limit = 15;
            boolean z2 = false;
            byte b = this.I;
            if (b == 1) {
                z = true;
            } else {
                z = false;
            }
            tL_messages_getArchivedStickers.masks = z;
            if (b == 5) {
                z2 = true;
            }
            tL_messages_getArchivedStickers.emojis = z2;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getArchivedStickers, new sf(this, (byte) 1)), this.classGuid);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        qta qtaVar = this.simpleActionBar;
        byte b = this.I;
        if (b == 0) {
            qtaVar.setTitle(jh6.M0(2131754113, null));
        } else if (b == 5) {
            qtaVar.setTitle(jh6.M0(2131754119, null));
        } else {
            qtaVar.setTitle(jh6.M0(2131754118, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 2));
        this.b = new et(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l54 l54Var = new l54(context, null);
        this.c = l54Var;
        if (b == 0) {
            l54Var.setText(jh6.M0(2131754110, null));
        } else {
            l54Var.setText(jh6.M0(2131754115, null));
        }
        boolean z = this.J;
        l54 l54Var2 = this.c;
        if (z) {
            l54Var2.b();
        } else {
            l54Var2.c();
        }
        ye9 ye9Var = new ye9(context, null);
        this.e = ye9Var;
        ye9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        ye9 ye9Var2 = this.e;
        pa6 pa6Var = new pa6(1, false);
        this.d = pa6Var;
        ye9Var2.setLayoutManager(pa6Var);
        this.e.y1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, b1f.c(-1.0f, -1));
        frameLayout.addView(this.c, b1f.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new u(this, (byte) 4));
        this.e.setOnScrollListener(new y(this, (byte) 2));
        return this.fragmentView;
    }

    public final void d0(TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers) {
        boolean z;
        if (!this.s) {
            ArrayList<TLRPC.StickerSetCovered> arrayList = tL_messages_archivedStickers.sets;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                TLRPC.StickerSetCovered stickerSetCovered = arrayList.get(i2);
                i2++;
                TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                Long valueOf = Long.valueOf(stickerSetCovered2.set.id);
                HashSet hashSet = this.f;
                if (!hashSet.contains(valueOf)) {
                    hashSet.add(Long.valueOf(stickerSetCovered2.set.id));
                    this.h.add(stickerSetCovered2);
                    i++;
                }
            }
            if (i <= 0) {
                z = true;
            } else {
                z = false;
            }
            this.r = z;
            this.J = false;
            this.n = true;
            l54 l54Var = this.c;
            if (l54Var != null) {
                l54Var.c();
            }
            e0();
            et etVar = this.b;
            if (etVar != null) {
                etVar.f();
                return;
            }
            return;
        }
        this.w = new tg2(this, tL_messages_archivedStickers, (byte) 25);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ye9 ye9Var;
        ct ctVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i == ru7.a1) {
            ArrayList arrayList2 = new ArrayList((List) objArr[0]);
            int size = arrayList2.size() - 1;
            while (true) {
                arrayList = this.h;
                if (size < 0) {
                    break;
                }
                int size2 = arrayList.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        break;
                    } else if (((TLRPC.StickerSetCovered) arrayList.get(i3)).set.id == ((TLRPC.StickerSetCovered) arrayList2.get(size)).set.id) {
                        arrayList2.remove(size);
                        break;
                    } else {
                        i3++;
                    }
                }
                size--;
            }
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(0, arrayList2);
                e0();
                et etVar = this.b;
                if (etVar != null) {
                    etVar.p(this.y, arrayList2.size());
                }
            }
        } else if (i == ru7.z0 && (ye9Var = this.e) != null) {
            int childCount = ye9Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof ct) && (stickersSet = (ctVar = (ct) childAt).getStickersSet()) != null) {
                    boolean D0 = rx6.d0(this.currentAccount).D0(stickersSet.set.id, true);
                    if (D0) {
                        this.a.l(stickersSet.set.id);
                        u39 u39Var = ctVar.f;
                        if (u39Var != null) {
                            u39Var.a(false, true);
                        }
                    }
                    ctVar.a(D0, true, false);
                }
            }
        }
    }

    public final void e0() {
        int i;
        this.H = 0;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            byte b = this.I;
            if (b != 0 && b != 5) {
                i = -1;
            } else {
                i = this.H;
                this.H = i + 1;
            }
            this.x = i;
            int i2 = this.H;
            this.y = i2;
            this.E = arrayList.size() + i2;
            int size = arrayList.size() + this.H;
            this.H = size;
            if (!this.r) {
                this.H = size + 1;
                this.F = size;
                this.G = -1;
                return;
            }
            this.H = size + 1;
            this.G = size;
            this.F = -1;
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.G = -1;
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
        l54 l54Var = this.c;
        int i = jwb.h6;
        arrayList.add(new jxb(l54Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.e, 0, new Class[]{og6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.e, 196608, new Class[]{ct.class}, new String[]{"addButton"}, (Drawable[]) null, (ixb) null, jwb.Fi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        c0();
        e0();
        ru7.f(this.currentAccount).b(this, ru7.a1);
        ru7.f(this.currentAccount).b(this, ru7.z0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, ru7.a1);
        ru7.f(this.currentAccount).n(this, ru7.z0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        et etVar = this.b;
        if (etVar != null) {
            etVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            l54 l54Var = this.c;
            if (l54Var != null) {
                l54Var.setProgressBarColor(jwb.x0(null, jwb.h6, false));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        tg2 tg2Var = this.w;
        if (tg2Var != null) {
            tg2Var.run();
            this.w = null;
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        this.s = true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
