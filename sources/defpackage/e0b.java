package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class e0b implements r18 {
    public boolean H;
    public final zpa I;
    public boolean f;
    public boolean h;
    public final b0b[] n;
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

    public e0b(e eVar) {
        int i;
        TLRPC.ChatFull N0;
        this.x = eVar;
        if (eVar instanceof t12) {
            t12 t12Var = (t12) eVar;
            long a = t12Var.a();
            this.r = a;
            this.w = t12Var.R();
            this.s = t12Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().F1().f(a, new yvc(this) {
                    public final e0b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        e0b e0bVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = e0bVar.y;
                                boolean booleanValue = bool.booleanValue();
                                e0bVar.f = booleanValue;
                                e0bVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((f0b) arrayList.get(i2)).W();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = e0bVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                e0bVar.f = booleanValue2;
                                e0bVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((f0b) arrayList2.get(i2)).W();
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
                    eVar.getMessagesController().F1().f(a2, new yvc(this) {
                        public final e0b b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            e0b e0bVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = e0bVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    e0bVar.f = booleanValue;
                                    e0bVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((f0b) arrayList.get(i2)).W();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = e0bVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    e0bVar.f = booleanValue2;
                                    e0bVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((f0b) arrayList2.get(i2)).W();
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
        } else if (eVar instanceof uy6) {
            this.r = ((uy6) eVar).e;
        } else if (eVar instanceof bp3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && gl3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new b0b[9];
        int i2 = 0;
        while (true) {
            b0b[] b0bVarArr = this.n;
            if (i2 >= b0bVarArr.length) {
                break;
            }
            b0bVarArr[i2] = new b0b();
            b0b b0bVar = this.n[i2];
            if (gl3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            b0bVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.I = null;
            return;
        }
        v18 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        zpa zpaVar = new zpa(notificationCenter, this);
        zpaVar.c(v18.Z);
        zpaVar.c(v18.Y);
        zpaVar.c(1);
        zpaVar.c(v18.J);
        zpaVar.c(v18.X);
        zpaVar.c(v18.v);
        zpaVar.c(v18.o0);
        zpaVar.c(v18.V);
        zpaVar.c(v18.a2);
        zpaVar.c(v18.C5);
        zpaVar.c(v18.j3);
        this.I = zpaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            l47 mediaDataController = eVar.getMediaDataController();
            long j = this.s;
            mediaDataController.g0(this.r, eVar.getClassGuid(), j);
            if (this.w != 0) {
                eVar.getMediaDataController().g0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    public final void b(e eVar) {
        if (eVar == this.x) {
            this.y.clear();
            zpa zpaVar = this.I;
            if (zpaVar != null) {
                zpaVar.a();
            }
        }
    }

    public final void c(TLRPC.ChatFull chatFull) {
        e eVar = this.x;
        if (eVar != null && chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.w == 0) {
                this.w = -j;
                eVar.getMediaDataController().g0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0b.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
