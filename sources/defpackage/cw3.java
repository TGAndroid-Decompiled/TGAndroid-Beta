package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class cw3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public cw3(fub fubVar) {
        this.a = (byte) 1;
        this.c = fubVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        fg6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((fub) this.c).k0 != null && ((String) this.b) != null && !gl9.c0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        k97 k97Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((fw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                fub fubVar = (fub) obj;
                rcb rcbVar = fubVar.m0;
                if (fubVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (fubVar.w() && fubVar.a()) {
                            if (!fubVar.B()) {
                                CharSequence q = fubVar.q();
                                if (q != null) {
                                    ul.g(q);
                                }
                            }
                            fubVar.t();
                            fubVar.e(true);
                            t8f t8fVar = fubVar.D;
                            if (t8fVar != null) {
                                t8fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!fubVar.I() && (r = fubVar.r(fubVar.W, false)) != null) {
                            fubVar.u = 0;
                            fubVar.v = r.length();
                            fubVar.t();
                            fubVar.v();
                            ul.r(rcbVar);
                            ul.e3(rcbVar);
                        }
                    } else if (itemId == 3) {
                        if (fubVar.k0 != null) {
                            String language = fg6.D0().y.getLanguage();
                            pt ptVar = fubVar.k0;
                            CharSequence q2 = fubVar.q();
                            rcb rcbVar2 = new rcb(this, (byte) 27);
                            o oVar = ptVar.a;
                            jbc.M0(oVar.M, oVar.N, (String) this.b, language, q2, null, rcbVar2);
                        }
                        fubVar.t();
                    } else if (itemId == 2131296504) {
                        if (fubVar.w()) {
                            aub aubVar = fubVar.W;
                            if (aubVar instanceof qd2) {
                                k97Var = ((qd2) aubVar).getMessageObject();
                            } else {
                                k97Var = null;
                            }
                            if (k97Var != null && fubVar.q() != null) {
                                fubVar.H(fubVar.u, fubVar.v, k97Var);
                                fubVar.e(true);
                            }
                        }
                        fubVar.t();
                    } else if (itemId == 16908320) {
                        fubVar.C();
                        fubVar.t();
                    } else if (itemId == 16908322) {
                        fubVar.G();
                        fubVar.t();
                    } else {
                        fubVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((fw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, fg6.M0(2131746115, null));
                menu.add(0, 3, 2, fg6.M0(2131743553, null));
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
                ((fw3) this.c).F();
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
        fub fubVar;
        aub aubVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((fub) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((fub) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (aubVar = (fubVar = (fub) this.c).W) != null) {
                    CharSequence r = fubVar.r(aubVar, false);
                    if (!((fub) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((fub) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        fub fubVar2 = (fub) this.c;
                        if (!fubVar2.Z && (fubVar2.u > 0 || fubVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((fub) this.c) instanceof cp9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    fub fubVar3 = (fub) this.c;
                    if (fubVar3 instanceof cp9) {
                        try {
                            eub eubVar = fubVar3.C;
                            if (eubVar != null) {
                                context = eubVar.getContext();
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
                fub fubVar4 = (fub) this.c;
                if (fubVar4.k0 != null && fubVar4.q() != null) {
                    e0f.b(((fub) this.c).q().toString(), new rtb(this, menu), new rtb(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public cw3(fw3 fw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = fw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
