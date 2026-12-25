package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class s0b implements r28 {
    public boolean H;
    public final qqa I;
    public boolean f;
    public boolean h;
    public final p0b[] n;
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

    public s0b(e eVar) {
        int i;
        TLRPC.ChatFull P0;
        this.x = eVar;
        if (eVar instanceof o22) {
            o22 o22Var = (o22) eVar;
            long a = o22Var.a();
            this.r = a;
            this.w = o22Var.R();
            this.s = o22Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().J1().f(a, new cxc(this) {
                    public final s0b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        s0b s0bVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = s0bVar.y;
                                boolean booleanValue = bool.booleanValue();
                                s0bVar.f = booleanValue;
                                s0bVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((t0b) arrayList.get(i2)).W();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = s0bVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                s0bVar.f = booleanValue2;
                                s0bVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((t0b) arrayList2.get(i2)).W();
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
                    eVar.getMessagesController().J1().f(a2, new cxc(this) {
                        public final s0b b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            s0b s0bVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = s0bVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    s0bVar.f = booleanValue;
                                    s0bVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((t0b) arrayList.get(i2)).W();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = s0bVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    s0bVar.f = booleanValue2;
                                    s0bVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((t0b) arrayList2.get(i2)).W();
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
        } else if (eVar instanceof qz6) {
            this.r = ((qz6) eVar).e;
        } else if (eVar instanceof eq3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && im3.y(this.r) && (P0 = eVar.getMessagesController().P0(-this.r)) != null) {
            long j = P0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new p0b[9];
        int i2 = 0;
        while (true) {
            p0b[] p0bVarArr = this.n;
            if (i2 >= p0bVarArr.length) {
                break;
            }
            p0bVarArr[i2] = new p0b();
            p0b p0bVar = this.n[i2];
            if (im3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            p0bVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.I = null;
            return;
        }
        v28 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        qqa qqaVar = new qqa(notificationCenter, this);
        qqaVar.b(v28.Z);
        qqaVar.b(v28.Y);
        qqaVar.b(1);
        qqaVar.b(v28.J);
        qqaVar.b(v28.X);
        qqaVar.b(v28.v);
        qqaVar.b(v28.o0);
        qqaVar.b(v28.V);
        qqaVar.b(v28.a2);
        qqaVar.b(v28.G5);
        qqaVar.b(v28.m3);
        this.I = qqaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            i57 mediaDataController = eVar.getMediaDataController();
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
            qqa qqaVar = this.I;
            if (qqaVar != null) {
                qqaVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s0b.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
