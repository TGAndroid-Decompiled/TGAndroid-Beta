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
public final class ht extends e implements kp7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public final byte I;
    public boolean J;
    public final zj6 a;
    public gt b;
    public g44 c;
    public v66 d;
    public u99 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public bg2 w;
    public int x;
    public int y;

    public ht(int i) {
        super(null);
        this.a = new zj6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.I = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.Fi));
        hashSet.add(Integer.valueOf(brb.Ji));
        hashSet.add(Integer.valueOf(brb.Ii));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    public final void b0() {
        long j;
        boolean z;
        if (!this.J && !this.r) {
            this.J = true;
            g44 g44Var = this.c;
            if (g44Var != null && !this.n) {
                g44Var.b();
            }
            gt gtVar = this.b;
            if (gtVar != null) {
                gtVar.f();
            }
            TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                j = 0;
            } else {
                j = ((TLRPC.StickerSetCovered) b10.g(1, arrayList)).set.id;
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
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getArchivedStickers, new zf(this, (byte) 1)), this.classGuid);
        }
    }

    public final void c0(TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers) {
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
            g44 g44Var = this.c;
            if (g44Var != null) {
                g44Var.c();
            }
            d0();
            gt gtVar = this.b;
            if (gtVar != null) {
                gtVar.f();
                return;
            }
            return;
        }
        this.w = new bg2(this, tL_messages_archivedStickers, (byte) 25);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        eoa eoaVar = this.simpleActionBar;
        byte b = this.I;
        if (b == 0) {
            eoaVar.setTitle(nd6.M0(2131754089, null));
        } else if (b == 5) {
            eoaVar.setTitle(nd6.M0(2131754095, null));
        } else {
            eoaVar.setTitle(nd6.M0(2131754094, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 2));
        this.b = new gt(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g44 g44Var = new g44(context, null);
        this.c = g44Var;
        if (b == 0) {
            g44Var.setText(nd6.M0(2131754086, null));
        } else {
            g44Var.setText(nd6.M0(2131754091, null));
        }
        boolean z = this.J;
        g44 g44Var2 = this.c;
        if (z) {
            g44Var2.b();
        } else {
            g44Var2.c();
        }
        u99 u99Var = new u99(context, null);
        this.e = u99Var;
        u99Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        u99 u99Var2 = this.e;
        v66 v66Var = new v66(1, false);
        this.d = v66Var;
        u99Var2.setLayoutManager(v66Var);
        this.e.t1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, dve.c(-1.0f, -1));
        frameLayout.addView(this.c, dve.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new u(this, (byte) 5));
        this.e.setOnScrollListener(new y(this, (byte) 3));
        return this.fragmentView;
    }

    public final void d0() {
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
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        u99 u99Var;
        et etVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i == op7.Y0) {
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
                d0();
                gt gtVar = this.b;
                if (gtVar != null) {
                    gtVar.p(this.y, arrayList2.size());
                }
            }
        } else if (i == op7.x0 && (u99Var = this.e) != null) {
            int childCount = u99Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof et) && (stickersSet = (etVar = (et) childAt).getStickersSet()) != null) {
                    boolean D0 = iu6.d0(this.currentAccount).D0(stickersSet.set.id, true);
                    if (D0) {
                        this.a.l(stickersSet.set.id);
                        jy8 jy8Var = etVar.f;
                        if (jy8Var != null) {
                            jy8Var.a(false, true);
                        }
                    }
                    etVar.a(D0, true, false);
                }
            }
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
        g44 g44Var = this.c;
        int i = brb.h6;
        arrayList.add(new csb(g44Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.e, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.e, 196608, new Class[]{et.class}, new String[]{"addButton"}, (Drawable[]) null, (bsb) null, brb.Hi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        b0();
        d0();
        op7.f(this.currentAccount).b(this, op7.Y0);
        op7.f(this.currentAccount).b(this, op7.x0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.Y0);
        op7.f(this.currentAccount).n(this, op7.x0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        gt gtVar = this.b;
        if (gtVar != null) {
            gtVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            g44 g44Var = this.c;
            if (g44Var != null) {
                g44Var.setProgressBarColor(brb.w0(null, brb.h6, false));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        bg2 bg2Var = this.w;
        if (bg2Var != null) {
            bg2Var.run();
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
