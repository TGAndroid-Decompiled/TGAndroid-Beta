package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class jfb extends pfb {
    public boolean C;
    public boolean D;
    public final String E;
    public int F;
    public final ArrayList G;
    public final ArrayList H;
    public int I;

    public jfb(int i, long j, String str, cfb cfbVar) {
        super(i, j, 4, -1, cfbVar);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = 0;
        this.E = str;
    }

    @Override
    public final void C(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ?? tLMethod = new TLMethod();
        tLMethod.order = new ArrayList<>();
        int i = this.c;
        tLMethod.bot = mk7.w1(i).s1(this.d);
        tLMethod.lang_code = this.E;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            dc7 f = f(num.intValue());
            if (f != null) {
                tLMethod.order.add(mk7.s5(f.l.media));
                arrayList2.add(f);
                arrayList3.add(num);
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
        ArrayList arrayList4 = this.H;
        if (arrayList4.isEmpty()) {
            arrayList4.add(new ArrayList());
        }
        ((ArrayList) arrayList4.get(0)).clear();
        ((ArrayList) arrayList4.get(0)).addAll(arrayList3);
        ArrayList arrayList5 = this.i;
        arrayList5.clear();
        arrayList5.addAll(arrayList2);
    }

    public final void F(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i >= arrayList2.size()) {
                break;
            }
            dc7 dc7Var = (dc7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                } else if (mk7.t0(dc7Var.l.media, (TLRPC.MessageMedia) arrayList.get(i2))) {
                    arrayList2.remove(i);
                    ArrayList arrayList3 = this.H;
                    if (!arrayList3.isEmpty() && dc7Var.j1() < ((ArrayList) arrayList3.get(0)).size()) {
                        ((ArrayList) arrayList3.get(0)).remove(dc7Var.j1());
                    }
                    i--;
                } else {
                    i2++;
                }
            }
            i++;
        }
        dsd dsdVar = new dsd();
        int i3 = this.c;
        dsdVar.bot = mk7.w1(i3).s1(this.d);
        dsdVar.lang_code = "";
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            dsdVar.media.add(mk7.s5((TLRPC.MessageMedia) arrayList.get(i4)));
        }
        ConnectionsManager.getInstance(i3).sendRequest(dsdVar, null);
        mfb mfbVar = this.q;
        nm.r(mfbVar);
        nm.h3(mfbVar);
    }

    public final void G(TLRPC.InputMedia inputMedia, utb utbVar) {
        ArrayList arrayList;
        dc7 dc7Var;
        int j1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        int i = 0;
        while (true) {
            arrayList = this.i;
            if (i < arrayList.size()) {
                dc7Var = (dc7) arrayList.get(i);
                if (inputMedia != null && (storyItem = dc7Var.l) != null && (messageMedia = storyItem.media) != null) {
                    if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                        TLRPC.Photo photo = messageMedia.photo;
                        if (photo != null && photo.id == ((TLRPC.TL_inputMediaPhoto) inputMedia).id.id) {
                            break;
                        }
                    } else if ((inputMedia instanceof TLRPC.TL_inputMediaDocument) && (document = messageMedia.document) != null && document.id == ((TLRPC.TL_inputMediaDocument) inputMedia).id.id) {
                        break;
                    }
                }
                i++;
            } else {
                dc7Var = null;
                i = 0;
                break;
            }
        }
        ArrayList arrayList2 = this.H;
        if (dc7Var != null) {
            arrayList.remove(dc7Var);
            if (arrayList2.isEmpty()) {
                arrayList2.add(new ArrayList());
            }
            if (i > 0 && i < ((ArrayList) arrayList2.get(0)).size()) {
                ((ArrayList) arrayList2.get(0)).remove(i);
            }
        }
        dc7 dc7Var2 = new dc7(this.c, new ifb(this, this.d, utbVar));
        TLRPC.Message message = dc7Var2.k;
        if (dc7Var == null) {
            j1 = this.I;
            this.I = j1 + 1;
        } else {
            j1 = dc7Var.j1();
        }
        message.id = j1;
        dc7Var2.l.id = j1;
        dc7Var2.j = this;
        dc7Var2.s0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ArrayList());
        }
        ((ArrayList) arrayList2.get(0)).add(i, Integer.valueOf(dc7Var2.j1()));
        arrayList.add(i, dc7Var2);
        mfb mfbVar = this.q;
        nm.r(mfbVar);
        nm.h3(mfbVar);
    }

    public final boolean H(Runnable runnable) {
        TLMethod<?> tLMethod;
        if (!this.C && !this.D) {
            long j = this.d;
            String str = this.E;
            int i = this.c;
            if (str != null) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = mk7.w1(i).s1(j);
                tLMethod2.lang_code = str;
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.bot = mk7.w1(i).s1(j);
                tLMethod = tLMethod3;
            }
            this.C = true;
            this.F = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sua(this, runnable, (byte) 13));
            return true;
        }
        return false;
    }

    public final void I(utb utbVar) {
        dc7 dc7Var = new dc7(this.c, new ifb(this, this.d, utbVar));
        TLRPC.Message message = dc7Var.k;
        int i = this.I;
        this.I = i + 1;
        message.id = i;
        dc7Var.l.id = i;
        dc7Var.j = this;
        dc7Var.s0(false);
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            arrayList.add(new ArrayList());
        }
        ((ArrayList) arrayList.get(0)).add(0, Integer.valueOf(dc7Var.j1()));
        this.i.add(0, dc7Var);
        mfb mfbVar = this.q;
        nm.r(mfbVar);
        nm.h3(mfbVar);
    }

    @Override
    public final dc7 f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 < arrayList.size()) {
                if (((dc7) arrayList.get(i2)).j1() == i) {
                    return (dc7) arrayList.get(i2);
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    @Override
    public final int g() {
        return this.i.size();
    }

    @Override
    public final ArrayList h() {
        return this.H;
    }

    @Override
    public final int i() {
        return this.i.size();
    }

    @Override
    public final boolean k() {
        return this.C;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean q(int i, List list, boolean z) {
        return H(null);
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
}
