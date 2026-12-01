package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class dv3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public dv3(qrb qrbVar) {
        this.a = (byte) 1;
        this.c = qrbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        ve6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((qrb) this.c).k0 != null && ((String) this.b) != null && !zi9.b0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        a87 a87Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((gv3) obj).H(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                qrb qrbVar = (qrb) obj;
                ubb ubbVar = qrbVar.m0;
                if (qrbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (qrbVar.w() && qrbVar.a()) {
                            if (!qrbVar.B()) {
                                CharSequence q = qrbVar.q();
                                if (q != null) {
                                    gl.g(q);
                                }
                            }
                            qrbVar.t();
                            qrbVar.e(true);
                            v5f v5fVar = qrbVar.D;
                            if (v5fVar != null) {
                                v5fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!qrbVar.I() && (r = qrbVar.r(qrbVar.W, false)) != null) {
                            qrbVar.u = 0;
                            qrbVar.v = r.length();
                            qrbVar.t();
                            qrbVar.v();
                            gl.r(ubbVar);
                            gl.d3(ubbVar);
                        }
                    } else if (itemId == 3) {
                        if (qrbVar.k0 != null) {
                            String language = ve6.D0().y.getLanguage();
                            vs vsVar = qrbVar.k0;
                            CharSequence q2 = qrbVar.q();
                            ubb ubbVar2 = new ubb(this, (byte) 21);
                            o oVar = vsVar.a;
                            u8c.L0(oVar.M, oVar.N, (String) this.b, language, q2, null, ubbVar2);
                        }
                        qrbVar.t();
                    } else if (itemId == 2131296504) {
                        if (qrbVar.w()) {
                            lrb lrbVar = qrbVar.W;
                            if (lrbVar instanceof yc2) {
                                a87Var = ((yc2) lrbVar).getMessageObject();
                            } else {
                                a87Var = null;
                            }
                            if (a87Var != null && qrbVar.q() != null) {
                                qrbVar.H(qrbVar.u, qrbVar.v, a87Var);
                                qrbVar.e(true);
                            }
                        }
                        qrbVar.t();
                    } else if (itemId == 16908320) {
                        qrbVar.C();
                        qrbVar.t();
                    } else if (itemId == 16908322) {
                        qrbVar.G();
                        qrbVar.t();
                    } else {
                        qrbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((gv3) this.c).F();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, ve6.M0(2131746159, null));
                menu.add(0, 3, 2, ve6.M0(2131743603, null));
                menu.add(0, 16908320, 3, 17039363);
                menu.add(0, 16908322, 4, 17039371);
                menu.add(0, 16908319, 5, 17039373);
                return true;
        }
    }

    @Override
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((gv3) this.c).E();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        qrb qrbVar;
        lrb lrbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((qrb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((qrb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (lrbVar = (qrbVar = (qrb) this.c).W) != null) {
                    CharSequence r = qrbVar.r(lrbVar, false);
                    if (!((qrb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((qrb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        qrb qrbVar2 = (qrb) this.c;
                        if (!qrbVar2.Z && (qrbVar2.u > 0 || qrbVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((qrb) this.c) instanceof vm9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    qrb qrbVar3 = (qrb) this.c;
                    if (qrbVar3 instanceof vm9) {
                        try {
                            prb prbVar = qrbVar3.C;
                            if (prbVar != null) {
                                context = prbVar.getContext();
                            } else {
                                context = a.b;
                            }
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                qrb qrbVar4 = (qrb) this.c;
                if (qrbVar4.k0 != null && qrbVar4.q() != null) {
                    lxe.b(((qrb) this.c).q().toString(), new crb(this, menu), new crb(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public dv3(gv3 gv3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = gv3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
