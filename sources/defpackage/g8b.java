package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class g8b extends l8b {
    public final String C;
    public final String D;
    public final r9c E;
    public final ArrayList F;
    public boolean G;
    public String H;
    public int I;
    public int J;

    public g8b(int i, String str, String str2) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = str2;
        this.D = str;
        this.E = null;
    }

    @Override
    public final z77 f(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return (z77) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final int g() {
        return this.J;
    }

    @Override
    public final ArrayList h() {
        return this.F;
    }

    @Override
    public final int i() {
        return this.i.size();
    }

    @Override
    public final boolean k() {
        return this.G;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean q(int i, List list, boolean z) {
        if (this.G || this.H == null) {
            return false;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.offset = this.H;
        tLMethod.limit = i;
        String str = this.C;
        if (str != null) {
            tLMethod.hashtag = str;
        }
        r9c r9cVar = this.E;
        if (r9cVar != null) {
            tLMethod.area = r9cVar;
        }
        this.G = true;
        String str2 = this.D;
        boolean isEmpty = TextUtils.isEmpty(str2);
        TLObject tLObject = null;
        int i2 = this.c;
        if (!isEmpty) {
            TLObject g2 = gg7.w1(i2).g2(str2);
            if (g2 == null) {
                gg7.w1(i2).e2().A(str2, null, new k32(this, z, i, list));
                return true;
            }
            tLObject = g2;
        }
        if (tLObject != null) {
            tLMethod.peer = gg7.r1(tLObject);
        }
        this.I = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new oka(this, (byte) 8));
        return true;
    }

    @Override
    public final boolean r(int i) {
        return false;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void x() {
    }

    public g8b(int i, r9c r9cVar) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = null;
        this.D = null;
        this.E = r9cVar;
    }
}
