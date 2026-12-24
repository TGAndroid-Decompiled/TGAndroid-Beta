package defpackage;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import java.util.ArrayList;
import java.util.List;
public final class j8g implements Parcelable.Creator {
    public final byte a;

    public j8g(byte b) {
        this.a = b;
    }

    @Override
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        String str = null;
        PendingIntent pendingIntent = null;
        ArrayList arrayList = null;
        String str2 = null;
        String str3 = null;
        switch (this.a) {
            case 0:
                int z3 = tmf.z(parcel);
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                while (parcel.dataPosition() < z3) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                if (c != 4) {
                                    if (c != 5) {
                                        tmf.y(parcel, readInt);
                                    } else {
                                        z8 = tmf.n(parcel, readInt);
                                    }
                                } else {
                                    z7 = tmf.n(parcel, readInt);
                                }
                            } else {
                                z6 = tmf.n(parcel, readInt);
                            }
                        } else {
                            z5 = tmf.n(parcel, readInt);
                        }
                    } else {
                        z4 = tmf.n(parcel, readInt);
                    }
                }
                tmf.m(parcel, z3);
                return new h8g(z4, z5, z6, z7, z8);
            case 1:
                int z9 = tmf.z(parcel);
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 != 2) {
                        if (c2 != 3) {
                            if (c2 != 4) {
                                if (c2 != 5) {
                                    if (c2 != 6) {
                                        tmf.y(parcel, readInt2);
                                    } else {
                                        i6 = tmf.u(parcel, readInt2);
                                    }
                                } else {
                                    j = tmf.w(parcel, readInt2);
                                }
                            } else {
                                i5 = tmf.u(parcel, readInt2);
                            }
                        } else {
                            i4 = tmf.u(parcel, readInt2);
                        }
                    } else {
                        i = tmf.u(parcel, readInt2);
                    }
                }
                tmf.m(parcel, z9);
                ?? obj = new Object();
                obj.a = i;
                obj.b = i4;
                obj.c = i5;
                obj.d = j;
                obj.e = i6;
                return obj;
            case 2:
                int z10 = tmf.z(parcel);
                long j2 = Long.MAX_VALUE;
                int i7 = 0;
                boolean z11 = false;
                String str4 = null;
                tfe tfeVar = null;
                while (parcel.dataPosition() < z10) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 != 1) {
                        if (c3 != 2) {
                            if (c3 != 3) {
                                if (c3 != 4) {
                                    if (c3 != 5) {
                                        tmf.y(parcel, readInt3);
                                    } else {
                                        tfeVar = (tfe) tmf.g(parcel, readInt3, tfe.CREATOR);
                                    }
                                } else {
                                    str4 = tmf.h(parcel, readInt3);
                                }
                            } else {
                                z11 = tmf.n(parcel, readInt3);
                            }
                        } else {
                            i7 = tmf.u(parcel, readInt3);
                        }
                    } else {
                        j2 = tmf.w(parcel, readInt3);
                    }
                }
                tmf.m(parcel, z10);
                return new sc6(j2, i7, z11, str4, tfeVar);
            case 3:
                int z12 = tmf.z(parcel);
                String str5 = null;
                CommonWalletObject commonWalletObject = null;
                while (parcel.dataPosition() < z12) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 != 1) {
                        if (c4 != 2) {
                            if (c4 != 3) {
                                if (c4 != 4) {
                                    tmf.y(parcel, readInt4);
                                } else {
                                    commonWalletObject = (CommonWalletObject) tmf.g(parcel, readInt4, CommonWalletObject.CREATOR);
                                }
                            } else {
                                str5 = tmf.h(parcel, readInt4);
                            }
                        } else {
                            str = tmf.h(parcel, readInt4);
                        }
                    } else {
                        i3 = tmf.u(parcel, readInt4);
                    }
                }
                tmf.m(parcel, z12);
                return new h78(i3, str, str5, commonWalletObject);
            case 4:
                int z13 = tmf.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        tmf.y(parcel, readInt5);
                    } else {
                        tmf.n(parcel, readInt5);
                    }
                }
                tmf.m(parcel, z13);
                return new Object();
            case 5:
                int z14 = tmf.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        tmf.y(parcel, readInt6);
                    } else {
                        z2 = tmf.n(parcel, readInt6);
                    }
                }
                tmf.m(parcel, z14);
                return new u7g(z2);
            case 6:
                int z15 = tmf.z(parcel);
                int i8 = 1000;
                long j3 = 0;
                int i9 = 1;
                int i10 = 1;
                tyd[] tydVarArr = null;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 1:
                            i9 = tmf.u(parcel, readInt7);
                            break;
                        case 2:
                            i10 = tmf.u(parcel, readInt7);
                            break;
                        case 3:
                            j3 = tmf.w(parcel, readInt7);
                            break;
                        case 4:
                            i8 = tmf.u(parcel, readInt7);
                            break;
                        case 5:
                            tydVarArr = (tyd[]) tmf.k(parcel, readInt7, tyd.CREATOR);
                            break;
                        case 6:
                            tmf.n(parcel, readInt7);
                            break;
                        default:
                            tmf.y(parcel, readInt7);
                            break;
                    }
                }
                tmf.m(parcel, z15);
                return new LocationAvailability(i8, i9, i10, j3, tydVarArr);
            case 7:
                try {
                    return sb4.a(parcel.readInt());
                } catch (rb4 e) {
                    throw new IllegalArgumentException(e);
                }
            case 8:
                int z16 = tmf.z(parcel);
                long j4 = Long.MAX_VALUE;
                long j5 = Long.MAX_VALUE;
                WorkSource workSource = new WorkSource();
                long j6 = 0;
                int i11 = 102;
                long j7 = 3600000;
                int i12 = Integer.MAX_VALUE;
                boolean z17 = false;
                int i13 = 0;
                int i14 = 0;
                boolean z18 = false;
                String str6 = null;
                tfe tfeVar2 = null;
                long j8 = 600000;
                float f = 0.0f;
                long j9 = -1;
                while (parcel.dataPosition() < z16) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            i11 = tmf.u(parcel, readInt8);
                            break;
                        case 2:
                            j7 = tmf.w(parcel, readInt8);
                            break;
                        case 3:
                            j8 = tmf.w(parcel, readInt8);
                            break;
                        case 4:
                        default:
                            tmf.y(parcel, readInt8);
                            break;
                        case 5:
                            j4 = tmf.w(parcel, readInt8);
                            break;
                        case 6:
                            i12 = tmf.u(parcel, readInt8);
                            break;
                        case 7:
                            f = tmf.r(parcel, readInt8);
                            break;
                        case '\b':
                            j6 = tmf.w(parcel, readInt8);
                            break;
                        case '\t':
                            z17 = tmf.n(parcel, readInt8);
                            break;
                        case '\n':
                            j5 = tmf.w(parcel, readInt8);
                            break;
                        case 11:
                            j9 = tmf.w(parcel, readInt8);
                            break;
                        case '\f':
                            i13 = tmf.u(parcel, readInt8);
                            break;
                        case '\r':
                            i14 = tmf.u(parcel, readInt8);
                            break;
                        case 14:
                            str6 = tmf.h(parcel, readInt8);
                            break;
                        case 15:
                            z18 = tmf.n(parcel, readInt8);
                            break;
                        case 16:
                            workSource = (WorkSource) tmf.g(parcel, readInt8, WorkSource.CREATOR);
                            break;
                        case 17:
                            tfeVar2 = (tfe) tmf.g(parcel, readInt8, tfe.CREATOR);
                            break;
                    }
                }
                tmf.m(parcel, z16);
                return new LocationRequest(i11, j7, j8, j6, j4, j5, i12, f, z17, j9, i13, i14, str6, z18, workSource, tfeVar2);
            case 9:
                int z19 = tmf.z(parcel);
                String str7 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 != 2) {
                        if (c5 != 3) {
                            if (c5 != 4) {
                                tmf.y(parcel, readInt9);
                            } else {
                                str7 = tmf.h(parcel, readInt9);
                            }
                        } else {
                            i2 = tmf.u(parcel, readInt9);
                        }
                    } else {
                        str3 = tmf.h(parcel, readInt9);
                    }
                }
                tmf.m(parcel, z19);
                return new u28(str3, i2, str7);
            case 10:
                int z20 = tmf.z(parcel);
                int i15 = 0;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            str8 = tmf.h(parcel, readInt10);
                            break;
                        case 2:
                            str9 = tmf.h(parcel, readInt10);
                            break;
                        case 3:
                            str10 = tmf.h(parcel, readInt10);
                            break;
                        case 4:
                            str11 = tmf.h(parcel, readInt10);
                            break;
                        case 5:
                            str12 = tmf.h(parcel, readInt10);
                            break;
                        case 6:
                            i15 = tmf.u(parcel, readInt10);
                            break;
                        case 7:
                            str13 = tmf.h(parcel, readInt10);
                            break;
                        default:
                            tmf.y(parcel, readInt10);
                            break;
                    }
                }
                tmf.m(parcel, z20);
                return new nq9(str8, str9, str10, str11, str12, i15, str13);
            case 11:
                int z21 = tmf.z(parcel);
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        tmf.y(parcel, readInt11);
                    } else {
                        str2 = tmf.h(parcel, readInt11);
                    }
                }
                tmf.m(parcel, z21);
                return new ij4(str2);
            case 12:
                int z22 = tmf.z(parcel);
                List list = LocationResult.b;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        tmf.y(parcel, readInt12);
                    } else {
                        list = tmf.l(parcel, readInt12, Location.CREATOR);
                    }
                }
                tmf.m(parcel, z22);
                return new LocationResult(list);
            case 13:
                int z23 = tmf.z(parcel);
                int i16 = 0;
                boolean z24 = false;
                boolean z25 = false;
                String str14 = null;
                String str15 = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    switch ((char) readInt13) {
                        case 1:
                            i16 = tmf.u(parcel, readInt13);
                            break;
                        case 2:
                            z24 = tmf.n(parcel, readInt13);
                            break;
                        case 3:
                            str14 = tmf.h(parcel, readInt13);
                            break;
                        case 4:
                            str15 = tmf.h(parcel, readInt13);
                            break;
                        case 5:
                            bArr = tmf.b(parcel, readInt13);
                            break;
                        case 6:
                            z25 = tmf.n(parcel, readInt13);
                            break;
                        default:
                            tmf.y(parcel, readInt13);
                            break;
                    }
                }
                tmf.m(parcel, z23);
                return new e4e(i16, z24, str14, str15, bArr, z25);
            case 14:
                int z26 = tmf.z(parcel);
                int i17 = -1;
                long j10 = 0;
                int i18 = 0;
                boolean z27 = false;
                int i19 = 0;
                jaf jafVar = null;
                String str16 = null;
                lye lyeVar = null;
                String str17 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 1:
                            jafVar = (jaf) tmf.g(parcel, readInt14, jaf.CREATOR);
                            break;
                        case 2:
                            j10 = tmf.w(parcel, readInt14);
                            break;
                        case 3:
                            i18 = tmf.u(parcel, readInt14);
                            break;
                        case 4:
                            str16 = tmf.h(parcel, readInt14);
                            break;
                        case 5:
                            lyeVar = (lye) tmf.g(parcel, readInt14, lye.CREATOR);
                            break;
                        case 6:
                            z27 = tmf.n(parcel, readInt14);
                            break;
                        case 7:
                            i17 = tmf.u(parcel, readInt14);
                            break;
                        case '\b':
                            i19 = tmf.u(parcel, readInt14);
                            break;
                        case '\t':
                            str17 = tmf.h(parcel, readInt14);
                            break;
                        default:
                            tmf.y(parcel, readInt14);
                            break;
                    }
                }
                tmf.m(parcel, z26);
                return new z9g(jafVar, j10, i18, str16, lyeVar, z27, i17, i19, str17);
            case 15:
                int z28 = tmf.z(parcel);
                boolean z29 = false;
                while (parcel.dataPosition() < z28) {
                    int readInt15 = parcel.readInt();
                    char c6 = (char) readInt15;
                    if (c6 != 1) {
                        if (c6 != 2) {
                            if (c6 != 3) {
                                tmf.y(parcel, readInt15);
                            } else {
                                z29 = tmf.n(parcel, readInt15);
                            }
                        } else {
                            z = tmf.n(parcel, readInt15);
                        }
                    } else {
                        arrayList = tmf.l(parcel, readInt15, LocationRequest.CREATOR);
                    }
                }
                tmf.m(parcel, z28);
                return new xq6(arrayList, z, z29);
            default:
                int z30 = tmf.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        tmf.y(parcel, readInt16);
                    } else {
                        pendingIntent = (PendingIntent) tmf.g(parcel, readInt16, PendingIntent.CREATOR);
                    }
                }
                tmf.m(parcel, z30);
                ?? obj2 = new Object();
                obj2.a = pendingIntent;
                return obj2;
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new h8g[i];
            case 1:
                return new h5g[i];
            case 2:
                return new sc6[i];
            case 3:
                return new h78[i];
            case 4:
                return new t7g[i];
            case 5:
                return new u7g[i];
            case 6:
                return new LocationAvailability[i];
            case 7:
                return new sb4[i];
            case 8:
                return new LocationRequest[i];
            case 9:
                return new u28[i];
            case 10:
                return new nq9[i];
            case 11:
                return new ij4[i];
            case 12:
                return new LocationResult[i];
            case 13:
                return new e4e[i];
            case 14:
                return new z9g[i];
            case 15:
                return new xq6[i];
            default:
                return new pi8[i];
        }
    }
}
