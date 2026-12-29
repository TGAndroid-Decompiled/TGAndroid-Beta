package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class tj5 extends e implements ax7 {
    public n82 a;
    public ch9 b;
    public h64 c;
    public long d;
    public boolean e;
    public o2c f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(fj6.M0(2131748791, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 26));
        this.a = new n82(this, context, (byte) 8);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        h64 h64Var = new h64(context, null);
        this.c = h64Var;
        h64Var.b();
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new xb6(1, false));
        this.b.setEmptyView(this.c);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.b, euh.e(-1, -1, 51));
        frameLayout.addView(this.c, euh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new el4(this, (byte) 5));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        long j = this.d;
        if (i == ex7.V) {
            int intValue = ((Integer) objArr[1]).intValue();
            if (((dxb) objArr[0]).id == j && intValue == this.classGuid) {
                o2c o2cVar = (o2c) getMessagesController().r.f(j);
                this.f = o2cVar;
                if (o2cVar == null) {
                    h0(false);
                    return;
                }
                this.e = false;
                n82 n82Var = this.a;
                if (n82Var != null) {
                    n82Var.f();
                }
            }
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        return arrayList;
    }

    public final void h0(boolean z) {
        this.e = true;
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(-this.d);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new la1(this, z, (byte) 5)), this.classGuid);
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ex7.f(this.currentAccount).b(this, ex7.V);
        getMessagesController().h3(this.classGuid, this.d, true);
        this.e = true;
        this.h = true;
        this.n = 2;
        this.r = 3;
        this.s = 4;
        this.x = 6;
        this.w = 5;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            h64 h64Var = this.c;
            if (h64Var != null) {
                h64Var.setProgressBarColor(yle.v0(null, yle.b6, false));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
