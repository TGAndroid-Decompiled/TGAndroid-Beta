package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class nqa implements uv7 {
    public boolean H;
    public final fha I;
    public boolean f;
    public boolean h;
    public final kqa[] n;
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

    public nqa(e eVar) {
        int i;
        vub P0;
        this.x = eVar;
        if (eVar instanceof o02) {
            o02 o02Var = (o02) eVar;
            long a = o02Var.a();
            this.r = a;
            this.w = o02Var.S();
            this.s = o02Var.b();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().J1().f(a, new d8f(this) {
                    public final nqa b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        nqa nqaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = nqaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                nqaVar.f = booleanValue;
                                nqaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((oqa) arrayList.get(i2)).X();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = nqaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                nqaVar.f = booleanValue2;
                                nqaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((oqa) arrayList2.get(i2)).X();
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
                vub vubVar = profileActivity.y2;
                if (vubVar != null) {
                    c(vubVar);
                }
                if (a2 != eVar.getUserConfig().e()) {
                    eVar.getMessagesController().J1().f(a2, new d8f(this) {
                        public final nqa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            nqa nqaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = nqaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    nqaVar.f = booleanValue;
                                    nqaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((oqa) arrayList.get(i2)).X();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = nqaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    nqaVar.f = booleanValue2;
                                    nqaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((oqa) arrayList2.get(i2)).X();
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
        } else if (eVar instanceof zs6) {
            this.r = ((zs6) eVar).e;
        } else if (eVar instanceof zm3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && fj3.y(this.r) && (P0 = eVar.getMessagesController().P0(-this.r)) != null) {
            long j = P0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new kqa[9];
        int i2 = 0;
        while (true) {
            kqa[] kqaVarArr = this.n;
            if (i2 >= kqaVarArr.length) {
                break;
            }
            kqaVarArr[i2] = new kqa();
            kqa kqaVar = this.n[i2];
            if (fj3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            kqaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.I = null;
            return;
        }
        yv7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        fha fhaVar = new fha(notificationCenter, this);
        fhaVar.b(yv7.Z);
        fhaVar.b(yv7.Y);
        fhaVar.b(1);
        fhaVar.b(yv7.J);
        fhaVar.b(yv7.X);
        fhaVar.b(yv7.v);
        fhaVar.b(yv7.o0);
        fhaVar.b(yv7.V);
        fhaVar.b(yv7.a2);
        fhaVar.b(yv7.G5);
        fhaVar.b(yv7.m3);
        this.I = fhaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            sy6 mediaDataController = eVar.getMediaDataController();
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
            fha fhaVar = this.I;
            if (fhaVar != null) {
                fhaVar.a();
            }
        }
    }

    public final void c(vub vubVar) {
        e eVar = this.x;
        if (eVar != null && vubVar != null) {
            long j = vubVar.migrated_from_chat_id;
            if (j != 0 && this.w == 0) {
                this.w = -j;
                eVar.getMediaDataController().h0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nqa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
