package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_bots_deletePreviewMedia;
import org.telegram.tlgen.TLMethod_bots_getPreviewInfo;
import org.telegram.tlgen.TLMethod_bots_getPreviewMedias;
import org.telegram.tlgen.TLMethod_bots_reorderPreviewMedias;
public final class lhb extends rhb {
    public boolean C;
    public boolean D;
    public final String E;
    public int F;
    public final ArrayList G;
    public final ArrayList H;
    public int I;

    public lhb(int i, long j, String str, dhb dhbVar) {
        super(i, j, 4, -1, dhbVar);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = 0;
        this.E = str;
    }

    @Override
    public final void C(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLMethod_bots_reorderPreviewMedias tLMethod_bots_reorderPreviewMedias = new TLMethod_bots_reorderPreviewMedias();
        int i = this.c;
        tLMethod_bots_reorderPreviewMedias.bot = pk7.u1(i).q1(this.d);
        tLMethod_bots_reorderPreviewMedias.lang_code = this.E;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            fc7 f = f(num.intValue());
            if (f != null) {
                tLMethod_bots_reorderPreviewMedias.order.add(pk7.q5(f.l.media));
                arrayList2.add(f);
                arrayList3.add(num);
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_bots_reorderPreviewMedias, null);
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
            fc7 fc7Var = (fc7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                } else if (pk7.s0(fc7Var.l.media, (TLRPC.MessageMedia) arrayList.get(i2))) {
                    arrayList2.remove(i);
                    ArrayList arrayList3 = this.H;
                    if (!arrayList3.isEmpty() && fc7Var.i1() < ((ArrayList) arrayList3.get(0)).size()) {
                        ((ArrayList) arrayList3.get(0)).remove(fc7Var.i1());
                    }
                    i--;
                } else {
                    i2++;
                }
            }
            i++;
        }
        TLMethod_bots_deletePreviewMedia tLMethod_bots_deletePreviewMedia = new TLMethod_bots_deletePreviewMedia();
        int i3 = this.c;
        tLMethod_bots_deletePreviewMedia.bot = pk7.u1(i3).q1(this.d);
        tLMethod_bots_deletePreviewMedia.lang_code = "";
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            tLMethod_bots_deletePreviewMedia.media.add(pk7.q5((TLRPC.MessageMedia) arrayList.get(i4)));
        }
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_bots_deletePreviewMedia, null);
        ohb ohbVar = this.q;
        bm.r(ohbVar);
        bm.g3(ohbVar);
    }

    public final void G(TLRPC.InputMedia inputMedia, TL_bots.botPreviewMedia botpreviewmedia) {
        ArrayList arrayList;
        fc7 fc7Var;
        int i1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        int i = 0;
        while (true) {
            arrayList = this.i;
            if (i < arrayList.size()) {
                fc7Var = (fc7) arrayList.get(i);
                if (inputMedia != null && (storyItem = fc7Var.l) != null && (messageMedia = storyItem.media) != null) {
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
                fc7Var = null;
                i = 0;
                break;
            }
        }
        ArrayList arrayList2 = this.H;
        if (fc7Var != null) {
            arrayList.remove(fc7Var);
            if (arrayList2.isEmpty()) {
                arrayList2.add(new ArrayList());
            }
            if (i > 0 && i < ((ArrayList) arrayList2.get(0)).size()) {
                ((ArrayList) arrayList2.get(0)).remove(i);
            }
        }
        fc7 fc7Var2 = new fc7(this.c, new khb(this, this.d, botpreviewmedia));
        TLRPC.Message message = fc7Var2.k;
        if (fc7Var == null) {
            i1 = this.I;
            this.I = i1 + 1;
        } else {
            i1 = fc7Var.i1();
        }
        message.id = i1;
        fc7Var2.l.id = i1;
        fc7Var2.j = this;
        fc7Var2.s0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ArrayList());
        }
        ((ArrayList) arrayList2.get(0)).add(i, Integer.valueOf(fc7Var2.i1()));
        arrayList.add(i, fc7Var2);
        ohb ohbVar = this.q;
        bm.r(ohbVar);
        bm.g3(ohbVar);
    }

    public final boolean H(Runnable runnable) {
        TLMethod_bots_getPreviewMedias tLMethod_bots_getPreviewMedias;
        if (!this.C && !this.D) {
            long j = this.d;
            String str = this.E;
            int i = this.c;
            if (str != null) {
                TLMethod_bots_getPreviewInfo tLMethod_bots_getPreviewInfo = new TLMethod_bots_getPreviewInfo();
                tLMethod_bots_getPreviewInfo.bot = pk7.u1(i).q1(j);
                tLMethod_bots_getPreviewInfo.lang_code = str;
                tLMethod_bots_getPreviewMedias = tLMethod_bots_getPreviewInfo;
            } else {
                TLMethod_bots_getPreviewMedias tLMethod_bots_getPreviewMedias2 = new TLMethod_bots_getPreviewMedias();
                tLMethod_bots_getPreviewMedias2.bot = pk7.u1(i).q1(j);
                tLMethod_bots_getPreviewMedias = tLMethod_bots_getPreviewMedias2;
            }
            this.C = true;
            this.F = ConnectionsManager.getInstance(i).sendRequest(tLMethod_bots_getPreviewMedias, new nwa(this, runnable, (byte) 13));
            return true;
        }
        return false;
    }

    public final void I(TL_bots.botPreviewMedia botpreviewmedia) {
        fc7 fc7Var = new fc7(this.c, new khb(this, this.d, botpreviewmedia));
        TLRPC.Message message = fc7Var.k;
        int i = this.I;
        this.I = i + 1;
        message.id = i;
        fc7Var.l.id = i;
        fc7Var.j = this;
        fc7Var.s0(false);
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            arrayList.add(new ArrayList());
        }
        ((ArrayList) arrayList.get(0)).add(0, Integer.valueOf(fc7Var.i1()));
        this.i.add(0, fc7Var);
        ohb ohbVar = this.q;
        bm.r(ohbVar);
        bm.g3(ohbVar);
    }

    @Override
    public final fc7 f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 < arrayList.size()) {
                if (((fc7) arrayList.get(i2)).i1() == i) {
                    return (fc7) arrayList.get(i2);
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
