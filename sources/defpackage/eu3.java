package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class eu3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public eu3(cpb cpbVar) {
        this.a = (byte) 1;
        this.c = cpbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        sc6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((cpb) this.c).k0 != null && ((String) this.b) != null && !og9.a0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        y57 y57Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((hu3) obj).H(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                cpb cpbVar = (cpb) obj;
                ibb ibbVar = cpbVar.m0;
                if (cpbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (cpbVar.w() && cpbVar.a()) {
                            if (!cpbVar.B()) {
                                CharSequence q = cpbVar.q();
                                if (q != null) {
                                    gl.g(q);
                                }
                            }
                            cpbVar.t();
                            cpbVar.e(true);
                            z2f z2fVar = cpbVar.D;
                            if (z2fVar != null) {
                                z2fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!cpbVar.I() && (r = cpbVar.r(cpbVar.W, false)) != null) {
                            cpbVar.u = 0;
                            cpbVar.v = r.length();
                            cpbVar.t();
                            cpbVar.v();
                            gl.r(ibbVar);
                            gl.d3(ibbVar);
                        }
                    } else if (itemId == 3) {
                        if (cpbVar.k0 != null) {
                            String language = sc6.D0().y.getLanguage();
                            ws wsVar = cpbVar.k0;
                            CharSequence q2 = cpbVar.q();
                            ibb ibbVar2 = new ibb(this, (byte) 18);
                            o oVar = wsVar.a;
                            i6c.R0(oVar.M, oVar.N, (String) this.b, language, q2, null, ibbVar2);
                        }
                        cpbVar.t();
                    } else if (itemId == 2131296504) {
                        if (cpbVar.w()) {
                            xob xobVar = cpbVar.W;
                            if (xobVar instanceof ec2) {
                                y57Var = ((ec2) xobVar).getMessageObject();
                            } else {
                                y57Var = null;
                            }
                            if (y57Var != null && cpbVar.q() != null) {
                                cpbVar.H(cpbVar.u, cpbVar.v, y57Var);
                                cpbVar.e(true);
                            }
                        }
                        cpbVar.t();
                    } else if (itemId == 16908320) {
                        cpbVar.C();
                        cpbVar.t();
                    } else if (itemId == 16908322) {
                        cpbVar.G();
                        cpbVar.t();
                    } else {
                        cpbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((hu3) this.c).F();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, sc6.M0(2131746159, null));
                menu.add(0, 3, 2, sc6.M0(2131743603, null));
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
                ((hu3) this.c).E();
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
        cpb cpbVar;
        xob xobVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((cpb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((cpb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (xobVar = (cpbVar = (cpb) this.c).W) != null) {
                    CharSequence r = cpbVar.r(xobVar, false);
                    if (!((cpb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((cpb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        cpb cpbVar2 = (cpb) this.c;
                        if (!cpbVar2.Z && (cpbVar2.u > 0 || cpbVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((cpb) this.c) instanceof lk9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    cpb cpbVar3 = (cpb) this.c;
                    if (cpbVar3 instanceof lk9) {
                        try {
                            bpb bpbVar = cpbVar3.C;
                            if (bpbVar != null) {
                                context = bpbVar.getContext();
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
                cpb cpbVar4 = (cpb) this.c;
                if (cpbVar4.k0 != null && cpbVar4.q() != null) {
                    ute.b(((cpb) this.c).q().toString(), new oob(this, menu), new oob(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public eu3(hu3 hu3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = hu3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
