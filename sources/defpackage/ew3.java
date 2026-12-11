package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class ew3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public ew3(xub xubVar) {
        this.a = (byte) 1;
        this.c = xubVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        jh6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((xub) this.c).k0 != null && ((String) this.b) != null && !sl9.d0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        ca7 ca7Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((hw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                xub xubVar = (xub) obj;
                hub hubVar = xubVar.m0;
                if (xubVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (xubVar.w() && xubVar.a()) {
                            if (!xubVar.B()) {
                                CharSequence q = xubVar.q();
                                if (q != null) {
                                    am.g(q);
                                }
                            }
                            xubVar.t();
                            xubVar.e(true);
                            h9f h9fVar = xubVar.D;
                            if (h9fVar != null) {
                                h9fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!xubVar.I() && (r = xubVar.r(xubVar.W, false)) != null) {
                            xubVar.u = 0;
                            xubVar.v = r.length();
                            xubVar.t();
                            xubVar.v();
                            am.r(hubVar);
                            am.f3(hubVar);
                        }
                    } else if (itemId == 3) {
                        if (xubVar.k0 != null) {
                            String language = jh6.D0().y.getLanguage();
                            vt vtVar = xubVar.k0;
                            CharSequence q2 = xubVar.q();
                            hub hubVar2 = new hub(this, (byte) 1);
                            o oVar = vtVar.a;
                            xbc.M0(oVar.M, oVar.N, (String) this.b, language, q2, null, hubVar2);
                        }
                        xubVar.t();
                    } else if (itemId == 2131296504) {
                        if (xubVar.w()) {
                            sub subVar = xubVar.W;
                            if (subVar instanceof td2) {
                                ca7Var = ((td2) subVar).getMessageObject();
                            } else {
                                ca7Var = null;
                            }
                            if (ca7Var != null && xubVar.q() != null) {
                                xubVar.H(xubVar.u, xubVar.v, ca7Var);
                                xubVar.e(true);
                            }
                        }
                        xubVar.t();
                    } else if (itemId == 16908320) {
                        xubVar.C();
                        xubVar.t();
                    } else if (itemId == 16908322) {
                        xubVar.G();
                        xubVar.t();
                    } else {
                        xubVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((hw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, jh6.M0(2131746098, null));
                menu.add(0, 3, 2, jh6.M0(2131743530, null));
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
                ((hw3) this.c).F();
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
        xub xubVar;
        sub subVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((xub) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((xub) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (subVar = (xubVar = (xub) this.c).W) != null) {
                    CharSequence r = xubVar.r(subVar, false);
                    if (!((xub) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((xub) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        xub xubVar2 = (xub) this.c;
                        if (!xubVar2.Z && (xubVar2.u > 0 || xubVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((xub) this.c) instanceof qp9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    xub xubVar3 = (xub) this.c;
                    if (xubVar3 instanceof qp9) {
                        try {
                            wub wubVar = xubVar3.C;
                            if (wubVar != null) {
                                context = wubVar.getContext();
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
                xub xubVar4 = (xub) this.c;
                if (xubVar4.k0 != null && xubVar4.q() != null) {
                    q0f.b(((xub) this.c).q().toString(), new jub(this, menu), new jub(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public ew3(hw3 hw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = hw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
