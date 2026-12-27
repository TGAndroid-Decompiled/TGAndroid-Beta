package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class k1b implements a38 {
    public boolean H;
    public final t5f I;
    public boolean f;
    public boolean h;
    public final h1b[] n;
    public final long r;
    public final long s;
    public long w;
    public final e x;
    public int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public int[] b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final ArrayList y = new ArrayList();

    public k1b(e eVar) {
        int i;
        TLRPC.ChatFull P0;
        this.x = eVar;
        if (eVar instanceof j22) {
            j22 j22Var = (j22) eVar;
            long a = j22Var.a();
            this.r = a;
            this.w = j22Var.R();
            this.s = j22Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().J1().f(a, new qhe(this) {
                    public final k1b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        k1b k1bVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = k1bVar.y;
                                boolean booleanValue = bool.booleanValue();
                                k1bVar.f = booleanValue;
                                k1bVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((l1b) arrayList.get(i2)).W();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = k1bVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                k1bVar.f = booleanValue2;
                                k1bVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((l1b) arrayList2.get(i2)).W();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
        } else if (eVar instanceof ProfileActivity) {
            ProfileActivity profileActivity = (ProfileActivity) eVar;
            if (profileActivity.k1) {
                this.r = profileActivity.getUserConfig().e();
                this.s = profileActivity.a();
            } else {
                long a2 = profileActivity.a();
                this.r = a2;
                this.s = profileActivity.j1;
                TLRPC.ChatFull chatFull = profileActivity.y2;
                if (chatFull != null) {
                    c(chatFull);
                }
                if (a2 != eVar.getUserConfig().e()) {
                    eVar.getMessagesController().J1().f(a2, new qhe(this) {
                        public final k1b b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            k1b k1bVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = k1bVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    k1bVar.f = booleanValue;
                                    k1bVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((l1b) arrayList.get(i2)).W();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = k1bVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    k1bVar.f = booleanValue2;
                                    k1bVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((l1b) arrayList2.get(i2)).W();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                }
            }
        } else if (eVar instanceof xz6) {
            this.r = ((xz6) eVar).e;
        } else if (eVar instanceof zp3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && dm3.y(this.r) && (P0 = eVar.getMessagesController().P0(-this.r)) != null) {
            long j = P0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new h1b[9];
        int i2 = 0;
        while (true) {
            h1b[] h1bVarArr = this.n;
            if (i2 >= h1bVarArr.length) {
                break;
            }
            h1bVarArr[i2] = new h1b();
            h1b h1bVar = this.n[i2];
            if (dm3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            h1bVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.I = null;
            return;
        }
        e38 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        t5f t5fVar = new t5f(notificationCenter, this);
        t5fVar.b(e38.Z);
        t5fVar.b(e38.Y);
        t5fVar.b(1);
        t5fVar.b(e38.J);
        t5fVar.b(e38.X);
        t5fVar.b(e38.v);
        t5fVar.b(e38.o0);
        t5fVar.b(e38.V);
        t5fVar.b(e38.a2);
        t5fVar.b(e38.G5);
        t5fVar.b(e38.m3);
        this.I = t5fVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            q57 mediaDataController = eVar.getMediaDataController();
            long j = this.s;
            mediaDataController.h0(this.r, eVar.getClassGuid(), j);
            if (this.w != 0) {
                eVar.getMediaDataController().h0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    public final void b(e eVar) {
        if (eVar == this.x) {
            this.y.clear();
            t5f t5fVar = this.I;
            if (t5fVar != null) {
                t5fVar.a();
            }
        }
    }

    public final void c(TLRPC.ChatFull chatFull) {
        e eVar = this.x;
        if (eVar != null && chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.w == 0) {
                this.w = -j;
                eVar.getMediaDataController().h0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k1b.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
